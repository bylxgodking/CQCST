<template>
  <div class="app-container">
    <div style="margin-bottom: 20px;border-bottom: 2px solid #eee;" v-show="showSearch">

      <el-form :model="queryParams" ref="queryRef" :inline="true">
        <DepartmentSelector :handleQuery="handleQuery" v-model="queryParams.deptIds" ref="departmentSelector">
        </DepartmentSelector>
        <el-form-item label="班级" prop="clazz">
          <el-input v-model="queryParams.clazz" placeholder="请输入班级" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="学号" prop="userName">
          <el-input v-model="queryParams.userName" placeholder="请输入学号" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="姓名" prop="nickName">
          <el-input v-model="queryParams.nickName" placeholder="请输入姓名" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="性别" prop="sex">
          <el-select v-model="queryParams.sex" placeholder="请选择性别" clearable>
            <el-option v-for="dict in sys_user_sex" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </div>
    <el-row :gutter="10" class="mb8">
      <!-- <el-col :span="1.5">
        <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['cqcst:student:add']">新增</el-button>
      </el-col> -->
      <!-- <el-col :span="1.5">
        <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
          v-hasPermi="['cqcst:student:edit']">修改</el-button>
      </el-col> -->
      <!-- <el-col :span="1.5">
        <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['cqcst:student:remove']">删除</el-button>
      </el-col> -->
      <el-button type="info" plain icon="Upload" @click="importRef.openDialog()" v-hasPermi="['cqcst:student:import']">
        导入
      </el-button>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Download" @click="handleExport"
          v-hasPermi="['cqcst:student:export']">导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="studentList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="30" align="center" />
      <el-table-column label="ID" align="center" prop="id" width="80" />
      <el-table-column label="所属部门" align="left">
        <template #default="scope">
          {{ deptNamesProcess(scope.row.deptNames) }}
        </template>
      </el-table-column>
      <el-table-column label="班级" align="left" prop="clazz" width="300" />
      <el-table-column label="学号" align="center" prop="userName" width="110" />
      <el-table-column label="姓名" align="center" prop="nickName" width="100" />
      <el-table-column label="性别" align="center" prop="sex" width="70">
        <template #default="scope">
          <el-tag v-if="scope.row.sex === 1" size="medium">男</el-tag>
          <el-tag v-else-if="scope.row.sex === 2" size="medium">女</el-tag>
          <el-tag v-else size="medium">未知</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="身份证" align="center" prop="idCard" width="180" />
      <el-table-column label="QQ" align="center" prop="qq" width="120" />
      <el-table-column label="手机" align="center" prop="phonenumber" width="120" />
      <!-- <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['cqcst:student:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
            v-hasPermi="['cqcst:student:remove']">删除</el-button>
        </template>
      </el-table-column> -->
    </el-table>

    <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize" @pagination="getList" />

    <!-- 添加或修改学生对话框 -->
    <el-dialog :title="title" v-model="open" width="900px" append-to-body>
      <el-form ref="studentRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="学院" prop="deptValue">
          <el-cascader v-model="form.deptValue" :options="deptOptions" :props="{ value: 'label' }" value-key="deptId"
            placeholder="选择所属部门" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="班级" prop="clazz">
          <el-input v-model="form.clazz" placeholder="请输入班级" />
        </el-form-item>
        <el-form-item label="学号" prop="userName">
          <el-input v-model="form.userName" placeholder="请输入学号" />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-select v-model="form.gender" placeholder="请选择性别">
            <el-option v-for="dict in sys_user_sex" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="身份证" prop="idCard">
          <el-input v-model="form.idCard" placeholder="请输入身份证" />
        </el-form-item>
        <el-form-item label="QQ" prop="qq">
          <el-input v-model="form.qq" placeholder="请输入QQ" />
        </el-form-item>
        <el-form-item label="手机" prop="mobile">
          <el-input v-model="form.mobile" placeholder="请输入手机" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 用户导入对话框 -->
    <ImportExcel ref="importRef" title="学生信息导入" url="cqcst/student/importData"
      template-url="cqcst/student/importTemplate" :refresh="getList" />
  </div>
</template>

<script setup name="Student">
import DepartmentSelector from '@/components/DepartmentSelectorForMajor/index.vue';
import ImportExcel from '@/components/ImportExcel/index.vue'
import { listStudent, getStudent, delStudent, addStudent, updateStudent } from "@/api/cqcst/student"
import { listDeptTree } from "@/api/system/dept"
import { onMounted } from 'vue';

const importRef = ref(null)
const { proxy } = getCurrentInstance()
const { sys_user_sex } = proxy.useDict('sys_user_sex')

const studentList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")
const deptOptions = ref([])

const data = reactive({
  form: {},
  queryParams: {
    deptIds: [],
    deptId: null,
    clazz: null,
    userName: null,
    name: null,
    gender: null,
    pageNum: 1,
    pageSize: 15,
  },
  rules: {
    clazz: [
      { required: true, message: "班级不能为空", trigger: "blur" }
    ],
    userName: [
      { required: true, message: "学号不能为空", trigger: "blur" }
    ],
    name: [
      { required: true, message: "姓名不能为空", trigger: "blur" }
    ],
    gender: [
      { required: true, message: "性别不能为空", trigger: "change" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)


onMounted(() => {
  // 初始化部门树
  listDeptTree().then(response => {
    deptOptions.value = response.data[0].children
  })
  listDeptTree()
  getList()
})

function deptNamesProcess(deptNames) {
  let rst = ""
  if (deptNames) {
    const items = deptNames.split(',')
    rst = items[1] + " / " + items[3]
  }
  return rst
}

/** 查询学生列表 */
function getList() {
  loading.value = true
  listStudent(queryParams.value).then(response => {
    studentList.value = response.rows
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
    college: null,
    department: null,
    major: null,
    clazz: null,
    userName: null,
    name: null,
    gender: null,
    idCard: null,
    qq: null,
    mobile: null,
    createBy: null,
    createTime: null,
    updateBy: null,
    updateTime: null
  }
  proxy.resetForm("studentRef")
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  queryParams.value.deptId = queryParams.value.deptIds.length ? queryParams.value.deptIds[queryParams.value.deptIds.length - 1] : null
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  queryParams.value.deptIds = []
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
  title.value = "添加学生"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getStudent(_id).then(response => {
    // 修改时，回显部门
    response.data.deptValue = [response.data.college, response.data.department, response.data.major]
    form.value = response.data
    open.value = true
    title.value = "修改学生"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["studentRef"].validate(valid => {
    if (valid) {
      form.value.college = form.value.deptValue[0]
      form.value.department = form.value.deptValue[1]
      form.value.major = form.value.deptValue[2]
      if (form.value.id != null) {
        updateStudent(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addStudent(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除学生编号为"' + _ids + '"的数据项？').then(function () {
    return delStudent(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => { })
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('cqcst/student/export', {
    ...queryParams.value
  }, `student_${new Date().getTime()}.xlsx`)
}




</script>
