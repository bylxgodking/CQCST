<template>
  <div class="app-container">
    <div style="margin-bottom: 20px;border-bottom: 2px solid #eee;" v-show="showSearch">
      <DepartmentSelector :handleQuery="handleQuery" ref="departmentSelector"></DepartmentSelector>
      <el-form :model="queryParams" ref="queryRef" :inline="true" label-width="68px">
        <el-form-item label="获奖类型" prop="leixing">
          <el-select v-model="queryParams.leixing" placeholder="请选择获奖类型" clearable>
            <el-option v-for="dict in huojiangleixing" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="获奖级别" prop="jibie">
          <el-select v-model="queryParams.jibie" placeholder="请选择获奖级别" clearable>
            <el-option v-for="dict in jibie" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="奖项名称" prop="mingcheng">
          <el-input v-model="queryParams.mingcheng" placeholder="请输入奖项名称" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="颁奖单位" prop="chubanshe">
          <el-input v-model="queryParams.chubanshe" placeholder="请输入颁奖单位" clearable @keyup.enter="handleQuery" />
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
        <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['cqcst:rongyu:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
          v-hasPermi="['cqcst:rongyu:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['cqcst:rongyu:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Check" :disabled="multiple" @click="handleCheck(1)"
          v-hasPermi="['cqcst:rongyu:check']">审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Close" :disabled="multiple" @click="handleCheck(0)"
          v-hasPermi="['cqcst:rongyu:check']">取消审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="info" plain icon="Upload" @click="importRef.openDialog()" v-hasPermi="['cqcst:rongyu:import']">
          导入
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Download" @click="handleExport"
          v-hasPermi="['cqcst:rongyu:export']">导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="rongyuList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" prop="id" width="80" />
      <el-table-column label="获奖类型" prop="leixing" width="80">
        <template #default="scope">
          <dict-tag :options="huojiangleixing" :value="scope.row.leixing" />
        </template>
      </el-table-column>
      <el-table-column label="获奖级别" prop="jibie" width="80">
        <template #default="scope">
          <dict-tag :options="jibie" :value="scope.row.jibie" />
        </template>
      </el-table-column>
      <el-table-column label="奖项名称" prop="mingcheng" width="400" :show-overflow-tooltip="true" />
      <el-table-column label="颁奖单位" :show-overflow-tooltip="true" prop="chubanshe" width="250" />
      <el-table-column label="获奖日期" prop="riqi" width="150">
        <template #default="scope">
          <span>{{ parseTime(scope.row.riqi, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="附件" align="center" prop="fujian" width="100">
        <template #default="scope">
          <image-preview :src="scope.row.fujian" :width="50" :height="50" />
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" width="150">
        <template #default="scope">
          <el-tag :type="scope.row.checkFlag == 1 ? 'success' : 'danger'">
            {{ scope.row.checkFlag == 1 ? '已审核' : '待审核' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="成果归属" align="left" prop="college" width="400">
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
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right" width="150">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['cqcst:rongyu:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
            v-hasPermi="['cqcst:rongyu:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize" @pagination="getList" />

    <!-- 添加或修改师生荣誉对话框 -->
    <el-dialog :title="title" v-model="open" width="900px" append-to-body style="max-height: 800px;">
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane label="基本信息" name="first">
          <el-form ref="rongyuRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="获奖类型" prop="leixing">
              <el-select v-model="form.leixing" placeholder="请选择获奖类型">
                <el-option v-for="dict in huojiangleixing" :key="dict.value" :label="dict.label"
                  :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="获奖级别" prop="jibie">
              <el-select v-model="form.jibie" placeholder="请选择获奖级别">
                <el-option v-for="dict in jibie" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="奖项名称" prop="mingcheng">
              <el-input v-model="form.mingcheng" placeholder="请输入奖项名称" />
            </el-form-item>
            <el-form-item label="颁奖单位" prop="chubanshe">
              <el-input v-model="form.chubanshe" placeholder="请输入颁奖单位" />
            </el-form-item>
            <el-form-item label="获奖日期" prop="riqi">
              <el-date-picker clearable v-model="form.riqi" type="date" value-format="YYYY-MM-DD" placeholder="请选择获奖日期">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="备注" prop="beizhu">
              <el-input v-model="form.beizhu" placeholder="请输入备注" />
            </el-form-item>
            <el-form-item label="附件" prop="fujian">
              <image-upload v-model="form.fujian" />
            </el-form-item>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="成果归属" name="second">
          <UserSelector :belongStr="form.belongs" ref="userSelector"></UserSelector>
          {{ form.belongList }}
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
    <ImportExcel ref="importRef" title="师生荣誉信息导入" url="cqcst/rongyu/importData"
      template-url="cqcst/rongyu/importTemplate" :refresh="getList" />
  </div>
</template>

<script setup name="Rongyu">
import DepartmentSelector from '@/components/DepartmentSelector/index.vue';
import UserSelector from '@/components/UserSelector/index.vue';
import ImportExcel from '@/components/ImportExcel/index.vue'
const importRef = ref(null)
const departmentSelector = ref(null)
const userSelector = ref(null)

import { listRongyu, getRongyu, delRongyu, addRongyu, updateRongyu, checkRongyuBatch } from "@/api/cqcst/rongyu"

const activeName = ref("first")
const { proxy } = getCurrentInstance()
const { huojiangleixing, jibie } = proxy.useDict('huojiangleixing', 'jibie')
const rongyuList = ref([])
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
    mingcheng: null,
    chubanshe: null,
    riqi: null,
    fujian: null,
    belongs: null
  },
  rules: {
    leixing: [
      { required: true, message: "获奖类型不能为空", trigger: "change" }
    ],
    jibie: [
      { required: true, message: "获奖级别不能为空", trigger: "change" }
    ],
    mingcheng: [
      { required: true, message: "奖项名称不能为空", trigger: "blur" }
    ],
    chubanshe: [
      { required: true, message: "颁奖单位不能为空", trigger: "blur" }
    ],
    riqi: [
      { required: true, message: "获奖日期不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询师生荣誉列表 */
function getList() {
  loading.value = true
  listRongyu(queryParams.value).then(response => {
    // 将response.rows中的belongs属性转为对象
    response.rows.forEach(item => {
      item.belongs = JSON.parse(item.belongs)
    });
    rongyuList.value = response.rows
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
    mingcheng: null,
    chubanshe: null,
    riqi: null,
    beizhu: null,
    fujian: null,
    createBy: null,
    createTime: null,
    updateBy: null,
    updateTime: null,
    belongs: null
  }
  if (userSelector.value) {
    userSelector.value.reset()
  }
  activeName.value = "first"
  proxy.resetForm("rongyuRef")
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  queryParams.value.params = {}
  if (null != daterangeRiqi.value && '' != daterangeRiqi.value) {
    queryParams.value.params["beginRiqi"] = daterangeRiqi.value[0]
    queryParams.value.params["endRiqi"] = daterangeRiqi.value[1]
  }
  queryParams.value.params = { ...queryParams.value.params, ...departmentSelector.value.getData() }
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  daterangeRiqi.value = []
  departmentSelector.value.reset()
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
  title.value = "添加师生荣誉"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getRongyu(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改师生荣誉"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["rongyuRef"].validate(valid => {
    if (valid) {
      form.value.belongList = userSelector.value.getData()
      // flag
      if (form.value.belongList.length == 0) {
        proxy.$modal.msgError("请添加成果归属信息")
        activeName.value = "second"
        return
      }

      if (form.value.id != null) {
        updateRongyu(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addRongyu(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除师生荣誉编号为"' + _ids + '"的数据项？').then(function () {
    return delRongyu(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => { })
}

/** 审核按钮操作 */
function handleCheck(checkFlag) {
  const _ids = ids.value
  const msg = checkFlag == 1 ? '审核' : '取消审核'
  proxy.$modal.confirm('是否确认' + msg + '师生荣誉编号为"' + _ids + '"的数据项？').then(function () {
    return checkRongyuBatch(checkFlag, _ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess(msg + "成功")
  }).catch(() => { })
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('cqcst/rongyu/export', {
    ...queryParams.value
  }, `rongyu_${new Date().getTime()}.xlsx`)
}

// flag
onMounted(() => {
  getList()
})  
</script>
