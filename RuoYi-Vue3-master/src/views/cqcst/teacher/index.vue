<template>
  <div class="app-container">
    <div style="margin-bottom: 20px;border-bottom: 2px solid #eee;" v-show="showSearch">
      <el-form :model="queryParams" ref="queryRef" :inline="true">
        <DepartmentSelector :handleQuery="handleQuery" v-model="queryParams.deptIds" ref="departmentSelector">
        </DepartmentSelector>
        <el-form-item label="生日" style="width: 300px">
          <el-date-picker v-model="daterangeBirthday" value-format="YYYY-MM-DD" type="daterange" range-separator="-"
            start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
        </el-form-item>
        <el-form-item label="入职时间" style="width: 300px">
          <el-date-picker v-model="daterangeEntrytime" value-format="YYYY-MM-DD" type="daterange" range-separator="-"
            start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
        </el-form-item>
        <el-form-item label="最高学历" prop="degree">
          <el-select v-model="queryParams.degree" placeholder="请选择" clearable style="width: 130px;">
            <el-option v-for="dict in cqcst_user_degree" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="职称" prop="title">
          <el-select v-model="queryParams.title" placeholder="请选择" clearable style="width: 130px;">
            <el-option v-for="dict in cqcst_user_title" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="工程师" prop="isEngineer">
          <el-select v-model="queryParams.isEngineer" placeholder="请选择" clearable style="width: 130px;">
            <el-option label="是" value="1" />
            <el-option label="否" value="0" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </div>
    <el-row :gutter="10" class="mb8">
      <el-button type="info" plain icon="Upload" @click="importRef.openDialog()" v-hasPermi="['cqcst:teacher:import']">
        导入
      </el-button>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Download" @click="handleExport"
          v-hasPermi="['cqcst:teacher:export']">导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="teacherList">
      <el-table-column label="ID" align="left" prop="id" width="55" />
      <!-- 同时显示学院和部门 -->
      <el-table-column label="所属部门" align="left">
        <template #default="scope">
          {{ scope.row.deptNames.replace('重庆城市科技学院,','').split(',').join(' / ') }}
        </template>
      </el-table-column>
      <el-table-column label="用户名" align="left" prop="userName" width="100" />
      <el-table-column label="姓名" align="left" prop="nickName" width="100" />
      <el-table-column label="生日" align="left" width="100">
        <template #default="scope">
          <span>{{ parseTime(scope.row.birthday, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="手机" align="center" prop="phoneNumber" width="130" />
      <el-table-column label="入职时间" align="center" prop="entrytime" width="100">
        <template #default="scope">
          <span>{{ parseTime(scope.row.entrytime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="最高学历" align="center" prop="degree" width="100">
        <template #default="scope">
          <dict-tag :options="cqcst_user_degree" :value="scope.row.degree" />
        </template>
      </el-table-column>
      <el-table-column label="职称" align="center" prop="title" width="180">
        <template #default="scope">
          <dict-tag :options="cqcst_user_title" :value="scope.row.title" />
        </template>
      </el-table-column>
      <el-table-column label="工程师" align="center" prop="isEngineer" width="100">
        <template #default="scope">
          {{ scope.row.isEngineer ? '是' : '否' }}
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize" @pagination="getList" />

    <ImportExcel ref="importRef" title="教师信息导入" url="cqcst/teacher/importData"
      template-url="cqcst/teacher/importTemplate" :refresh="getList" />
  </div>
</template>

<script setup name="Teacher">
import DepartmentSelector from '@/components/DepartmentSelectorForCollege/index.vue';
import ImportExcel from '@/components/ImportExcel/index.vue'
import { listTeacher } from "@/api/cqcst/teacher"
const { proxy } = getCurrentInstance()
const { cqcst_user_degree, cqcst_user_title } = proxy.useDict('cqcst_user_degree', 'cqcst_user_title')
const importRef = ref(null)

const teacherList = ref([])
const loading = ref(true)
const showSearch = ref(true)
const total = ref(0)
const daterangeBirthday = ref([])
const daterangeEntrytime = ref([])


const data = reactive({
  form: {},
  queryParams: {
    deptIds: [],
    deptId: null,
    pageNum: 1,
    pageSize: 15,
    birthday: null,
    entrytime: null,
    degree: null,
    title: null,
    isEngineer: null,
  }
})

const { queryParams } = toRefs(data)

/** 查询教师信息列表 */
function getList() {
  loading.value = true
  queryParams.value.params = {}
  if (null != daterangeBirthday.value && '' != daterangeBirthday.value) {
    queryParams.value.params["beginBirthday"] = daterangeBirthday.value[0]
    queryParams.value.params["endBirthday"] = daterangeBirthday.value[1]
  }
  if (null != daterangeEntrytime.value && '' != daterangeEntrytime.value) {
    queryParams.value.params["beginEntrytime"] = daterangeEntrytime.value[0]
    queryParams.value.params["endEntrytime"] = daterangeEntrytime.value[1]
  }
  listTeacher(queryParams.value).then(response => {
    teacherList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}
getList()


/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  queryParams.value.deptId = queryParams.value.deptIds.length ? queryParams.value.deptIds[queryParams.value.deptIds.length - 1] : null
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  daterangeBirthday.value = []
  daterangeEntrytime.value = []
  queryParams.value.deptIds = []
  proxy.resetForm("queryRef")
  handleQuery()
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('/cqcst/teacher/export', {
    ...queryParams.value
  }, `teacher_${new Date().getTime()}.xlsx`)
}
</script>
