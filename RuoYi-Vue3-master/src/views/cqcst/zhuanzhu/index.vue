<template>
  <div class="app-container">
    <div style="margin-bottom: 20px;border-bottom: 2px solid #eee;" v-show="showSearch">
      <DepartmentSelector :handleQuery="handleQuery" ref="departmentSelector"></DepartmentSelector>
      <el-form :model="queryParams" ref="queryRef" :inline="true" label-width="68px">
        <el-form-item label="专著名称" prop="mingcheng">
          <el-input v-model="queryParams.mingcheng" placeholder="请输入专著名称" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="出版社" prop="chubanshe">
          <el-input v-model="queryParams.chubanshe" placeholder="请输入出版社" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="日期" style="width: 308px">
          <el-date-picker v-model="daterangeRiqi" value-format="YYYY-MM-DD" type="daterange" range-separator="-"
            start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
        </el-form-item>
        <el-form-item label="主编" prop="zhubian">
          <el-input v-model="queryParams.zhubian" placeholder="请输入主编" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="副主编" prop="fuzhubian">
          <el-input v-model="queryParams.fuzhubian" placeholder="请输入副主编" clearable @keyup.enter="handleQuery" />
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
          v-hasPermi="['cqcst:zhuanzhu:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
          v-hasPermi="['cqcst:zhuanzhu:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['cqcst:zhuanzhu:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Check" :disabled="multiple" @click="handleCheck(1)"
          v-hasPermi="['cqcst:zhuanzhu:check']">审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Close" :disabled="multiple" @click="handleCheck(0)"
          v-hasPermi="['cqcst:zhuanzhu:check']">取消审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="info" plain icon="Upload" @click="importRef.openDialog()"
          v-hasPermi="['cqcst:zhuanzhu:import']">
          导入
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Download" @click="handleExport"
          v-hasPermi="['cqcst:zhuanzhu:export']">导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="zhuanzhuList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" align="center" prop="id" width="80" />
      <el-table-column label="专著名称" align="center" prop="mingcheng" />
      <el-table-column label="出版社" align="center" prop="chubanshe" width="150" />
      <!-- <el-table-column label="ISBN" align="center" prop="isbn" width="150" /> -->
      <el-table-column label="日期" align="center" prop="riqi" width="100">
        <template #default="scope">
          <span>{{ parseTime(scope.row.riqi, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="主编" align="center" prop="zhubian" width="150" />
      <el-table-column label="副主编" align="center" prop="fuzhubian" width="150" />
      <el-table-column label="状态" align="center" width="150">
        <template #default="scope">
          <el-tag :type="scope.row.checkFlag == 1 ? 'success' : 'danger'">
            {{ scope.row.checkFlag == 1 ? '已审核' : '待审核' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="成果归属" align="left" prop="college" fixed="right">
        <template #default="scope">
          <div v-for="item in scope.row.belongs">
            <!-- 有item.clazz则为红色  -->
            <span :style="{ color: item.clazz ? 'red' : '' }">
              {{ item.sort }}、
              <template v-if="item.college">{{ item.college }}</template>
              <template v-if="item.department">{{ ' / ' + item.department }}</template>
              <template v-if="item.major">{{ ' / ' + item.major }}</template>
              <template v-if="item.clazz">{{ ' / ' + item.clazz }}</template>
              <template v-if="item.name">{{ ' / ' + item.name }}</template>
              <template v-if="item.clazz">【学生】</template>
            </span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['cqcst:zhuanzhu:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
            v-hasPermi="['cqcst:zhuanzhu:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize" @pagination="getList" />

    <!-- 添加或修改专著对话框 -->
    <el-dialog :title="title" v-model="open" width="900px" append-to-body>
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane label="基本信息" name="first">
          <el-form ref="zhuanzhuRef" :model="form" :rules="rules" label-width="80px">
            <el-row :gutter="20"> <!-- gutter 设置列之间的间距，单位px -->
              <el-col :span="12">
                <el-form-item label="专著名称" prop="mingcheng">
                  <el-input v-model="form.mingcheng" placeholder="请输入专著名称" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="出版社" prop="chubanshe">
                  <el-input v-model="form.chubanshe" placeholder="请输入出版社" />
                </el-form-item>
              </el-col>
            </el-row>

            <!-- 第二行：ISBN + 日期 -->
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="ISBN" prop="isbn">
                  <el-input v-model="form.isbn" placeholder="请输入ISBN" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="日期" prop="riqi">
                  <el-date-picker clearable v-model="form.riqi" type="date" value-format="YYYY-MM-DD"
                    placeholder="请选择日期" style="width: 100%;" <!-- 让日期选择器占满列宽 -->
                    >
                  </el-date-picker>
                </el-form-item>
              </el-col>
            </el-row>

            <!-- 第三行：主编 + 副主编 -->
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="主编" prop="zhubian">
                  <el-input v-model="form.zhubian" placeholder="请输入主编" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="副主编" prop="fuzhubian">
                  <el-input v-model="form.fuzhubian" placeholder="请输入副主编" />
                </el-form-item>
              </el-col>
            </el-row>
            <el-form-item label="备注" prop="beizhu">
              <el-input v-model="form.beizhu" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="附件" prop="fujian">
              <image-upload v-model="form.fujian" />
            </el-form-item>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="成果归属" name="second">
          <UserSelector :belongStr="form.belongs" techerOrStudent="教师" ref="userSelector"></UserSelector>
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
    <ImportExcel ref="importRef" title="专著信息导入" url="cqcst/zhuanzhu/importData"
      template-url="cqcst/zhuanzhu/importTemplate" :refresh="getList" />
  </div>
</template>

<script setup name="Zhuanzhu">
import DepartmentSelector from '@/components/DepartmentSelector/index.vue';
import UserSelector from '@/components/UserSelector/index.vue';
import ImportExcel from '@/components/ImportExcel/index.vue'
const importRef = ref(null)
const departmentSelector = ref(null)
const userSelector = ref(null)

import { listZhuanzhu, getZhuanzhu, delZhuanzhu, addZhuanzhu, updateZhuanzhu, checkZhuanzhuBatch } from "@/api/cqcst/zhuanzhu"

const activeName = ref("first")
const { proxy } = getCurrentInstance()
const zhuanzhuList = ref([])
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
    mingcheng: null,
    chubanshe: null,
    riqi: null,
    zhubian: null,
    fuzhubian: null,
  },
  rules: {
    mingcheng: [
      { required: true, message: "教材名称不能为空", trigger: "blur" }
    ],
    chubanshe: [
      { required: true, message: "出版社不能为空", trigger: "blur" }
    ],
    isbn: [
      { required: true, message: "编号不能为空", trigger: "blur" }
    ],
    riqi: [
      { required: true, message: "日期不能为空", trigger: "blur" }
    ],
    zhubian: [
      { required: true, message: "主编不能为空", trigger: "blur" }
    ],
    fuzhubian: [
      { required: true, message: "副主编不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询专著列表 */
function getList() {
  loading.value = true
  queryParams.value.params = {}
  if (null != daterangeRiqi.value && '' != daterangeRiqi.value) {
    queryParams.value.params["beginRiqi"] = daterangeRiqi.value[0]
    queryParams.value.params["endRiqi"] = daterangeRiqi.value[1]
  }
  queryParams.value.params = { ...queryParams.value.params, ...departmentSelector.value.getData() }
  listZhuanzhu(queryParams.value).then(response => {
    // 将response.rows中的belongs属性转为对象
    response.rows.forEach(item => {
      item.belongs = JSON.parse(item.belongs)
    });
    zhuanzhuList.value = response.rows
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
    mingcheng: null,
    chubanshe: null,
    isbn: null,
    riqi: null,
    zhubian: null,
    fuzhubian: null,
    beizhu: null,
    fujian: null,
    createBy: null,
    createTime: null,
    updateBy: null,
    updateTime: null,
    belongs: null
  }
  // flag
  if (userSelector.value) {
    userSelector.value.reset()
  }
  activeName.value = "first"
  proxy.resetForm("zhuanzhuRef")
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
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
  title.value = "添加专著"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getZhuanzhu(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改专著"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["zhuanzhuRef"].validate(valid => {
    if (valid) {
      form.value.belongList = userSelector.value.getData()
      // flag
      if (form.value.belongList.length == 0) {
        proxy.$modal.msgError("请添加成果归属信息")
        activeName.value = "second"
        return
      }

      if (form.value.id != null) {
        updateZhuanzhu(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addZhuanzhu(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除专著编号为"' + _ids + '"的数据项？').then(function () {
    return delZhuanzhu(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => { })
}

/** 审核按钮操作 */
function handleCheck(checkFlag) {
  const _ids = ids.value
  const msg = checkFlag == 1 ? '审核' : '取消审核'
  proxy.$modal.confirm('是否确认' + msg + '专著编号为"' + _ids + '"的数据项？').then(function () {
    return checkZhuanzhuBatch(checkFlag, _ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess(msg + "成功")
  }).catch(() => { })
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('cqcst/zhuanzhu/export', {
    ...queryParams.value
  }, `zhuanzhu_${new Date().getTime()}.xlsx`)
}

// flag
onMounted(() => {
  getList()
}) 
</script>
