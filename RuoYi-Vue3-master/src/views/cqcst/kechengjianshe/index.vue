<template>
  <div class="app-container">
    <div style="margin-bottom: 20px;border-bottom: 2px solid #eee;" v-show="showSearch">
      <DepartmentSelector :handleQuery="handleQuery" ref="departmentSelector"></DepartmentSelector>
      <el-form :model="queryParams" ref="queryRef" :inline="true" label-width="68px">
        <el-form-item label="项目级别" prop="jibie">
          <el-select v-model="queryParams.jibie" placeholder="请选择项目级别" clearable>
            <el-option v-for="dict in jibie" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="建设类型" prop="leixing">
          <el-select v-model="queryParams.leixing" placeholder="请选择建设类型" clearable>
            <el-option v-for="dict in kcjslx" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="项目名称" prop="mingcheng">
          <el-input v-model="queryParams.mingcheng" placeholder="请输入项目名称" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <!-- <el-form-item label="负责人" prop="fuzeren">
          <el-input v-model="queryParams.fuzeren" placeholder="请输入负责人" clearable @keyup.enter="handleQuery" />
        </el-form-item> -->
        <el-form-item label="立项时间" style="width: 308px">
          <el-date-picker v-model="daterangeLixiangshij" value-format="YYYY-MM-DD" type="daterange" range-separator="-"
            start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
        </el-form-item>
        <el-form-item label="结题时间" style="width: 308px">
          <el-date-picker v-model="daterangeJietishijian" value-format="YYYY-MM-DD" type="daterange" range-separator="-"
            start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
        </el-form-item>
        <el-form-item label="当前状态" prop="zhuangtai">
          <el-select v-model="queryParams.zhuangtai" placeholder="请选择当前状态" clearable>
            <el-option v-for="dict in xmzt" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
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
          v-hasPermi="['cqcst:kechengjianshe:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
          v-hasPermi="['cqcst:kechengjianshe:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['cqcst:kechengjianshe:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Check" :disabled="multiple" @click="handleCheck(1)"
          v-hasPermi="['cqcst:kechengjianshe:check']">审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Close" :disabled="multiple" @click="handleCheck(0)"
          v-hasPermi="['cqcst:kechengjianshe:check']">取消审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="info" plain icon="Upload" @click="importRef.openDialog()" v-hasPermi="['cqcst:lunwen:import']">
          导入
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Download" @click="handleExport"
          v-hasPermi="['cqcst:kechengjianshe:export']">导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="kechengjiansheList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" align="center" prop="id" width="80" />
      <el-table-column label="项目级别" align="center" prop="jibie" width="150">
        <template #default="scope">
          <dict-tag :options="jibie" :value="scope.row.jibie" />
        </template>
      </el-table-column>
      <el-table-column label="建设类型" align="center" prop="leixing" width="150">
        <template #default="scope">
          <dict-tag :options="kcjslx" :value="scope.row.leixing" />
        </template>
      </el-table-column>
      <el-table-column label="项目名称" align="center" prop="mingcheng" width="150" />
      <el-table-column label="负责人" align="center" prop="fuzeren" width="150" />
      <el-table-column label="立项时间" align="center" prop="lixiangshij" width="150">
        <template #default="scope">
          <span>{{ parseTime(scope.row.lixiangshij, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="结题时间" align="center" prop="jietishijian" width="150">
        <template #default="scope">
          <span>{{ parseTime(scope.row.jietishijian, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="当前状态" align="center" prop="zhuangtai" width="150">
        <template #default="scope">
          <dict-tag :options="xmzt" :value="scope.row.zhuangtai" />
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
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['cqcst:kechengjianshe:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
            v-hasPermi="['cqcst:kechengjianshe:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize" @pagination="getList" />

    <!-- 添加或修改课程建设对话框 -->
    <el-dialog :title="title" v-model="open" width="900px" append-to-body>
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane label="基本信息" name="first">
          <el-form ref="kechengjiansheRef" :model="form" :rules="rules" label-width="80px">
            <el-row :gutter="20">
              <!-- 项目级别 -->
              <el-col :span="12">
                <el-form-item label="项目级别" prop="jibie">
                  <el-select v-model="form.jibie" placeholder="请选择项目级别">
                    <el-option v-for="dict in jibie" :key="dict.value" :label="dict.label"
                      :value="dict.value"></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <!-- 建设类型 -->
              <el-col :span="12">
                <el-form-item label="建设类型" prop="leixing">
                  <el-select v-model="form.leixing" placeholder="请选择建设类型">
                    <el-option v-for="dict in kcjslx" :key="dict.value" :label="dict.label"
                      :value="dict.value"></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>

            <el-row :gutter="20">
              <!-- 项目名称 -->
              <el-col :span="12">
                <el-form-item label="项目名称" prop="mingcheng">
                  <el-input v-model="form.mingcheng" placeholder="请输入项目名称" />
                </el-form-item>
              </el-col>
              <!-- 负责人 -->
              <el-col :span="12">
                <el-form-item label="负责人" prop="fuzeren">
                  <el-input v-model="form.fuzeren" placeholder="请输入负责人" />
                </el-form-item>
              </el-col>
            </el-row>

            <el-row :gutter="20">
              <!-- 立项时间 -->
              <el-col :span="12">
                <el-form-item label="立项时间" prop="lixiangshij">
                  <el-date-picker clearable v-model="form.lixiangshij" type="date" value-format="YYYY-MM-DD"
                    placeholder="请选择立项时间" style="width: 100%;">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <!-- 立项编号 -->
              <el-col :span="12">
                <el-form-item label="立项编号" prop="lixiangbianhao">
                  <el-input v-model="form.lixiangbianhao" placeholder="请输入立项编号" />
                </el-form-item>
              </el-col>
            </el-row>

            <el-row :gutter="20">
              <!-- 结题时间 -->
              <el-col :span="12">
                <el-form-item label="结题时间" prop="jietishijian">
                  <el-date-picker clearable v-model="form.jietishijian" type="date" value-format="YYYY-MM-DD"
                    placeholder="请选择结题时间" style="width: 100%;">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <!-- 结题编号 -->
              <el-col :span="12">
                <el-form-item label="结题编号" prop="jietibianhao">
                  <el-input v-model="form.jietibianhao" placeholder="请输入结题编号" />
                </el-form-item>
              </el-col>
            </el-row>

            <el-row :gutter="20">
              <!-- 当前状态（单独一行，占满12列，保持布局对称） -->
              <el-col :span="12">
                <el-form-item label="当前状态" prop="zhuangtai">
                  <el-select v-model="form.zhuangtai" placeholder="请选择当前状态">
                    <el-option v-for="dict in xmzt" :key="dict.value" :label="dict.label"
                      :value="dict.value"></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <!-- 空列占位，保持布局对称 -->
              <el-col :span="12"></el-col>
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
    <ImportExcel ref="importRef" title="课程建设信息导入" url="cqcst/kechengjianshe/importData"
      template-url="cqcst/kechengjianshe/importTemplate" :refresh="getList" />
  </div>
</template>

<script setup name="Kechengjianshe">
import DepartmentSelector from '@/components/DepartmentSelector/index.vue';
import UserSelector from '@/components/UserSelector/index.vue';
import ImportExcel from '@/components/ImportExcel/index.vue'
const importRef = ref(null)
const departmentSelector = ref(null)
const userSelector = ref(null)

import { listKechengjianshe, getKechengjianshe, delKechengjianshe, addKechengjianshe, updateKechengjianshe, checkKechengjiansheBatch } from "@/api/cqcst/kechengjianshe"

const activeName = ref("first")
const { proxy } = getCurrentInstance()
const { jibie, kcjslx, xmzt } = proxy.useDict('jibie', 'kcjslx', 'xmzt')

const kechengjiansheList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")
const daterangeLixiangshij = ref([])
const daterangeJietishijian = ref([])

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    jibie: null,
    leixing: null,
    mingcheng: null,
    fuzeren: null,
    lixiangshij: null,
    jietishijian: null,
    zhuangtai: null,
  },
  rules: {
    jibie: [
      { required: true, message: "项目级别不能为空", trigger: "change" }
    ],
    leixing: [
      { required: true, message: "建设类型不能为空", trigger: "change" }
    ],
    mingcheng: [
      { required: true, message: "项目名称不能为空", trigger: "blur" }
    ],
    fuzeren: [
      { required: true, message: "负责人不能为空", trigger: "blur" }
    ],
    lixiangshij: [
      { required: true, message: "立项时间不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询课程建设列表 */
function getList() {
  loading.value = true
  queryParams.value.params = {}
  if (null != daterangeLixiangshij.value && '' != daterangeLixiangshij.value) {
    queryParams.value.params["beginLixiangshij"] = daterangeLixiangshij.value[0]
    queryParams.value.params["endLixiangshij"] = daterangeLixiangshij.value[1]
  }
  if (null != daterangeJietishijian.value && '' != daterangeJietishijian.value) {
    queryParams.value.params["beginJietishijian"] = daterangeJietishijian.value[0]
    queryParams.value.params["endJietishijian"] = daterangeJietishijian.value[1]
  }
  queryParams.value.params = { ...queryParams.value.params, ...departmentSelector.value.getData() }
  listKechengjianshe(queryParams.value).then(response => {
    // 将response.rows中的belongs属性转为对象
    response.rows.forEach(item => {
      item.belongs = JSON.parse(item.belongs)
    });
    kechengjiansheList.value = response.rows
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
    jibie: null,
    leixing: null,
    mingcheng: null,
    fuzeren: null,
    lixiangshij: null,
    lixiangbianhao: null,
    jietishijian: null,
    jietibianhao: null,
    zhuangtai: null,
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
  proxy.resetForm("kechengjiansheRef")
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  daterangeLixiangshij.value = []
  daterangeJietishijian.value = []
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
  title.value = "添加课程建设"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getKechengjianshe(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改课程建设"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["kechengjiansheRef"].validate(valid => {
    if (valid) {
      form.value.belongList = userSelector.value.getData()
      // flag
      if (form.value.belongList.length == 0) {
        proxy.$modal.msgError("请添加成果归属信息")
        activeName.value = "second"
        return
      }

      if (form.value.id != null) {
        updateKechengjianshe(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addKechengjianshe(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除课程建设编号为"' + _ids + '"的数据项？').then(function () {
    return delKechengjianshe(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => { })
}

/** 审核按钮操作 */
function handleCheck(checkFlag) {
  const _ids = ids.value
  const msg = checkFlag == 1 ? '审核' : '取消审核'
  proxy.$modal.confirm('是否确认' + msg + '课程建设编号为"' + _ids + '"的数据项？').then(function () {
    return checkKechengjiansheBatch(checkFlag, _ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess(msg + "成功")
  }).catch(() => { })
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('cqcst/kechengjianshe/export', {
    ...queryParams.value
  }, `kechengjianshe_${new Date().getTime()}.xlsx`)
}

// flag
onMounted(() => {
  getList()
})  
</script>
