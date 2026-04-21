<template>
  <div class="app-container">
    <div style="margin-bottom: 20px;border-bottom: 2px solid #eee;" v-show="showSearch">
      <DepartmentSelector :hasClazz="true" :handleQuery="handleQuery" ref="departmentSelector"></DepartmentSelector>
      <el-form :model="queryParams" ref="queryRef" :inline="true" label-width="68px">
        <el-form-item label="获奖类型" prop="leixing">
          <el-select v-model="queryParams.leixing" placeholder="请选择获奖类型" clearable>
            <el-option v-for="dict in xkjslx" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="获奖级别" prop="jibie">
          <el-select v-model="queryParams.jibie" placeholder="请选择获奖级别" clearable>
            <el-option v-for="dict in jibie" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="竞赛名称" prop="jingsaimingcheng">
          <el-input v-model="queryParams.jingsaimingcheng" placeholder="请输入竞赛名称" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="奖项名称" prop="jiangxiangmingcheng">
          <el-select v-model="queryParams.jiangxiangmingcheng" placeholder="请选择奖项名称" clearable>
            <el-option v-for="dict in jxmc" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="颁奖单位" prop="banjiangdanwei">
          <el-input v-model="queryParams.banjiangdanwei" placeholder="请输入颁奖单位" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="获奖日期" style="width: 308px">
          <el-date-picker v-model="daterangeRiqi" value-format="YYYY-MM-DD" type="daterange" range-separator="-"
            start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </div>


    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="Plus" @click="handleAdd"
          v-hasPermi="['cqcst:xuekejingsai:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
          v-hasPermi="['cqcst:xuekejingsai:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['cqcst:xuekejingsai:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Check" :disabled="multiple" @click="handleCheck(1)"
          v-hasPermi="['cqcst:xuekejingsai:check']">审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Close" :disabled="multiple" @click="handleCheck(0)"
          v-hasPermi="['cqcst:xuekejingsai:check']">取消审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="info" plain icon="Upload" @click="importRef.openDialog()" v-hasPermi="['cqcst:lunwen:import']">
          导入
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Download" @click="handleExport"
          v-hasPermi="['cqcst:xuekejingsai:export']">导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="xuekejingsaiList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" align="center" prop="id" width="80" />
      <el-table-column label="获奖类型" align="center" prop="leixing" width="80">
        <template #default="scope">
          <dict-tag :options="xkjslx" :value="scope.row.leixing" />
        </template>
      </el-table-column>
      <el-table-column label="获奖级别" align="center" prop="jibie" width="80">
        <template #default="scope">
          <dict-tag :options="jibie" :value="scope.row.jibie" />
        </template>
      </el-table-column>
      <el-table-column label="竞赛名称" align="center" prop="jingsaimingcheng" width="500" />
      <el-table-column label="奖项名称" align="center" prop="jiangxiangmingcheng" width="80">
        <template #default="scope">
          <dict-tag :options="jxmc" :value="scope.row.jiangxiangmingcheng" />
        </template>
      </el-table-column>
      <el-table-column label="颁奖单位" align="center" prop="banjiangdanwei" width="300" />
      <el-table-column label="获奖日期" align="center" prop="riqi" width="150">
        <template #default="scope">
          <span>{{ parseTime(scope.row.riqi, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" width="150">
        <template #default="scope">
          <el-tag :type="scope.row.checkFlag == 1 ? 'success' : 'danger'">
            {{ scope.row.checkFlag == 1 ? '已审核' : '待审核' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="参赛学生" align="left" fixed="right" width="300">
        <template #default="scope">
          <div v-for="item in scope.row.belongsStu">
            <!-- 有item.clazz则为红色  -->
            <span>
              {{ item.sort }}、
              <template v-if="item.clazz">{{ item.clazz }}</template>
              <template v-if="item.name">{{ ' / ' + item.name }}</template>
            </span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="指导教师" align="left" fixed="right" width="100">
        <template #default="scope">
          <div v-for="item in scope.row.belongsTech">
            <span>
              {{ item.sort }}、<template v-if="item.name">{{ item.name }}</template>
            </span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['cqcst:xuekejingsai:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
            v-hasPermi="['cqcst:xuekejingsai:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize" @pagination="getList" />

    <!-- 添加或修改学科竞赛对话框 -->
    <el-dialog :title="title" v-model="open" width="900px" append-to-body>
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane label="基本信息" name="first">
          <el-form ref="xuekejingsaiRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="获奖类型" prop="leixing">
              <el-select v-model="form.leixing" placeholder="请选择获奖类型">
                <el-option v-for="dict in xkjslx" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="获奖级别" prop="jibie">
              <el-select v-model="form.jibie" placeholder="请选择获奖级别">
                <el-option v-for="dict in jibie" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="竞赛名称" prop="jingsaimingcheng">
              <el-input v-model="form.jingsaimingcheng" placeholder="请输入竞赛名称" />
            </el-form-item>
            <el-form-item label="奖项名称" prop="jiangxiangmingcheng">
              <el-select v-model="form.jiangxiangmingcheng" placeholder="请选择奖项名称">
                <el-option v-for="dict in jxmc" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="颁奖单位" prop="banjiangdanwei">
              <el-input v-model="form.banjiangdanwei" placeholder="请输入颁奖单位" />
            </el-form-item>
            <el-form-item label="获奖日期" prop="riqi">
              <el-date-picker clearable v-model="form.riqi" type="date" value-format="YYYY-MM-DD" placeholder="请选择获奖日期">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="备注" prop="beizhu">
              <el-input v-model="form.beizhu" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="附件" prop="fujian">
              <image-upload v-model="form.fujian" />
            </el-form-item>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="成果归属" name="second">
          <StudentSelector :belongStr="form.belongsStu" title="参赛学生" ref="studentSelector"></StudentSelector>
          <TeacherSelector :belongStr="form.belongsTech" title="指导教师" ref="teacherSelector"></TeacherSelector>
        </el-tab-pane>
      </el-tabs>

      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
    <!-- 用户导入对话框 -->
    <ImportExcel ref="importRef" title="学科竞赛信息导入" url="cqcst/xuekejingsai/importData"
      template-url="cqcst/xuekejingsai/importTemplate" :refresh="getList" />
  </div>
</template>

<script setup name="Xuekejingsai">
import TeacherSelector from '@/components/TeacherSelector/index.vue';
import StudentSelector from '@/components/StudentSelector/index.vue';
import DepartmentSelector from '@/components/DepartmentSelector/index.vue';
import ImportExcel from '@/components/ImportExcel/index.vue'
const importRef = ref(null)
const teacherSelector = ref(null)
const studentSelector = ref(null)
const departmentSelector = ref(null)


import { listXuekejingsai, getXuekejingsai, delXuekejingsai, addXuekejingsai, updateXuekejingsai, checkXuekejingsaiBatch } from "@/api/cqcst/xuekejingsai"


const activeName = ref("first")
const { proxy } = getCurrentInstance()
const { xkjslx, jibie, jxmc } = proxy.useDict('xkjslx', 'jibie', 'jxmc')

const xuekejingsaiList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")
const daterangeRiqi = ref([])

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    leixing: null,
    jibie: null,
    jingsaimingcheng: null,
    jiangxiangmingcheng: null,
    banjiangdanwei: null,
    // flag
    params: {}
  },
  rules: {
    leixing: [
      { required: true, message: "获奖类型不能为空", trigger: "change" }
    ],
    jibie: [
      { required: true, message: "获奖级别不能为空", trigger: "change" }
    ],
    jingsaimingcheng: [
      { required: true, message: "竞赛名称不能为空", trigger: "blur" }
    ],
    jiangxiangmingcheng: [
      { required: true, message: "奖项名称不能为空", trigger: "change" }
    ],
    banjiangdanwei: [
      { required: true, message: "颁奖单位不能为空", trigger: "blur" }
    ],
    riqi: [
      { required: true, message: "获奖日期不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询学科竞赛列表 */
function getList() {
  loading.value = true
  if (null != daterangeRiqi.value && '' != daterangeRiqi.value) {
    queryParams.value.params["beginRiqi"] = daterangeRiqi.value[0]
    queryParams.value.params["endRiqi"] = daterangeRiqi.value[1]
  }

  // flag
  queryParams.value.params = { ...queryParams.value.params, ...departmentSelector.value.getData() }

  listXuekejingsai(queryParams.value).then(response => {
    response.rows.forEach(item => {
      item.belongsTech = JSON.parse(item.belongsTech)
      item.belongsStu = JSON.parse(item.belongsStu)
    });
    xuekejingsaiList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

// 取消按钮
function cancel() {
  open.value = false
  reset()
}

// 表单重置
function reset() {
  form.value = {
    id: null,
    leixing: null,
    jibie: null,
    jingsaimingcheng: null,
    jiangxiangmingcheng: null,
    banjiangdanwei: null,
    riqi: null,
    beizhu: null,
    fujian: null,
    createBy: null,
    createTime: null,
    updateBy: null,
    updateTime: null
  }
  // flag
  if (teacherSelector.value) {
    teacherSelector.value.reset()
  }
  if (studentSelector.value) {
    studentSelector.value.reset()
  }
  activeName.value = "first"
  proxy.resetForm("xuekejingsaiRef")
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  // flag
  departmentSelector.value.reset()
  daterangeRiqi.value = []
  proxy.resetForm("queryRef")
  handleQuery()
}

// 多选框选中数据
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.id)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

/** 新增按钮操作 */
function handleAdd() {
  reset()
  open.value = true
  title.value = "添加学科竞赛"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getXuekejingsai(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改学科竞赛"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["xuekejingsaiRef"].validate(valid => {
    if (valid) {
      form.value.belongListStu = studentSelector.value.getData()
      form.value.belongListTech = teacherSelector.value.getData()
      // flag
      if (form.value.belongListStu.length == 0) {
        proxy.$modal.msgError("请添加参赛学生信息")
        activeName.value = "second"
        return
      }
      if (form.value.id != null) {
        updateXuekejingsai(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addXuekejingsai(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList()
        })
      }
    }
  })
}

/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value
  proxy.$modal.confirm('是否确认删除学科竞赛编号为"' + _ids + '"的数据项？').then(function () {
    return delXuekejingsai(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => { })
}

/** 审核按钮操作 */
function handleCheck(checkFlag) {
  const _ids = ids.value
  const msg = checkFlag == 1 ? '审核' : '取消审核'
  proxy.$modal.confirm('是否确认' + msg + '学科竞赛编号为"' + _ids + '"的数据项？').then(function () {
    return checkXuekejingsaiBatch(checkFlag, _ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess(msg + "成功")
  }).catch(() => { })
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('cqcst/xuekejingsai/export', {
    ...queryParams.value
  }, `xuekejingsai_${new Date().getTime()}.xlsx`)
}
// flag
onMounted(() => {
  getList()
})  
</script>
