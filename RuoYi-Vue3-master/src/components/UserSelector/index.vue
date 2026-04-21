<template>
  <el-form-item label="归属人" style="margin-top: 15px;">
    <el-row :gutter="10">
      <el-col :span="1.5" v-if="techerOrStudent == 'both'">
        <el-select v-model="flag" placeholder="请选择归属人类别" style="width: 192px;">
          <el-option label="教师" value="教师"></el-option>
          <el-option label="学生" value="学生"></el-option>
        </el-select>
      </el-col>
      <el-col :span="1.5">
        <el-input v-model="nameOrUsername" :placeholder="techerOrStudent == '教师' ? '姓名 / 工号' : '姓名 / 学号'"
          @keyup.enter="handleSearchBelongInfo" />
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" icon="search" @click="handleSearchBelongInfo">查找</el-button>
      </el-col>
    </el-row>
  </el-form-item>

  <el-table :data="belongList" highlight-current-row v-if="belongList.length > 1">
    <el-table-column label="部门">
      <template #default="scope">
        <span>{{ scope.row.college }} / {{ scope.row.department }}</span>
        <span v-if="scope.row.clazz">{{ ' / ' + scope.row.clazz }}</span>
      </template>
    </el-table-column>
    <el-table-column label="账号" prop="username" width="150" />
    <el-table-column label="姓名" prop="name" width="150" />
    <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="100">
      <template #default="scope">
        <el-button link type="primary" @click="handleUseBelongInfo(scope.row)">引用数据</el-button>
      </template>
    </el-table-column>
  </el-table>
  <div class="draggable-list">
    <!-- 1. 修复：v-for 循环的 item 渲染 -->
    <div v-for="(item, index) in belongs" :key="item.username" class="item" :class="{ 'student': item.clazz }">
      <!-- 修复：“位次”替换为实际的 sort 值 -->
      <span>{{ item.name }}（{{ item.sort }}）</span>
      <el-input-number v-model="item.sort" :min="1" controls-position="right" style="width: 100px;" size="small" />
      <!-- 修复：删除按钮传参为 index -->
      <el-button link type="danger" icon="Delete" @click="handleDeleteBelongInfo(index)" />
    </div>
  </div>
</template>

<script setup>
import { getTeacherByUsername } from "@/api/cqcst/teacher"
import { getStudentByUsername } from "@/api/cqcst/student"

const { proxy } = getCurrentInstance()
const belongs = ref([])
const nameOrUsername = ref("")
const belongList = ref([])
// 标题/已有归属信息
const props = defineProps({
  techerOrStudent: { type: String, default: "both" },
  belongStr: { type: String, default: "[]" },
  multi: { type: Boolean, default: true }
})
const flag = ref(props.techerOrStudent == 'both' ? "教师" : props.techerOrStudent)


watch(() => props.belongStr, () => {
  if (props.belongStr) {
    belongs.value = JSON.parse(props.belongStr).sort(function (a, b) { return a.sort - b.sort })
  }
}, { immediate: true })

function handleSearchBelongInfo() {
  if (!nameOrUsername.value) return
  if (flag.value == '教师')
    getTeacherByUsername(nameOrUsername.value).then(response => {
      searchRstProcess(response)
    })
  else
    getStudentByUsername(nameOrUsername.value).then(response => {
      searchRstProcess(response)
    })
}

// 提取上面的重复逻辑
function searchRstProcess(response) {
  if (null == response.data || response.data.length == 0) {
    return proxy.$modal.msgError("无此用户")
  }
  response.data.forEach(item => {
    const datas = item.deptNames.split(',')
    item.college = datas[1]  // 学院
    item.department = datas[2] // 系
    item.major = datas.length > 3 ? datas[3] : null  // 专业
    delete item.deptNames
  })

  if (response.data.length > 1) {
    belongList.value = response.data
    return
  }
  handleUseBelongInfo(response.data[0])
}

function handleUseBelongInfo(row) {
  // 避免重复添加
  if (belongs.value.some(item => item.username == row.username)) return

  // 修复：用 reactive 包装 row，确保新增的 sort 属性具备响应式
  const newRow = reactive({ ...row })

  // 计算最大排序值
  let maxSort = 0
  belongs.value.forEach(item => {
    if (item.sort > maxSort) maxSort = item.sort
  })
  newRow.sort = maxSort + 1

  // 是否多选
  if (props.multi)
    belongs.value.push(newRow)
  else
    belongs.value = [newRow]
}

// 修复：删除方法接收 index 参数，正确删除数组项
function handleDeleteBelongInfo(index) {
  belongs.value.splice(index, 1)
}

// 关键：必须暴露方法给父组件
defineExpose({
  getData: () => {
    // return JSON.stringify(belongs.value)
    return belongs.value
  },
  reset: () => {
    flag.value = props.techerOrStudent == 'both' ? '教师' : props.techerOrStudent
    nameOrUsername.value = ''
    belongList.value = []
    belongs.value = []
  }
})
</script>

<style scoped>
.draggable-list {
  width: 100%;
  margin-top: 30px;
  padding: 0;
  display: flex;
  justify-content: left;
  align-items: center;
  flex-wrap: wrap;
}

.draggable-list>div {
  margin: 10px;
}

.draggable-list .item {
  border: 1px solid rgb(198, 226, 255);
  border-top: 5px solid #409EFF;
  border-bottom: 5px solid #cbf6fe;
  border-radius: 5px;
  cursor: move;
  height: 120px;
  width: 120px;
  display: flex;
  flex-direction: column;
  justify-content: space-around;
  align-items: center;
  font-size: 17px;
  /* 补充单位，原代码漏了 px */
  font-weight: bold;
}

.draggable-list .item.student {
  border: 1px solid rgb(239, 241, 137);
  border-top: 5px solid #fc8813;
  border-bottom: 5px solid hwb(71 80% 0%);
}
</style>