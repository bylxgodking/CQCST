<template>
  <div class="app-container">
    <div style="margin-bottom: 20px;border-bottom: 2px solid #eee;" v-show="showSearch">
      <!-- flag -->
      <DepartmentSelector :handleQuery="handleQuery" ref="departmentSelector"></DepartmentSelector>
      <el-form :model="queryParams" ref="queryRef" :inline="true" label-width="68px">
        <el-form-item label="论文方向" prop="fangxiang">
          <el-select v-model="queryParams.fangxiang" placeholder="请选择方向" clearable>
            <el-option v-for="dict in lwfx" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="论文等级" prop="dengji">
          <el-select v-model="queryParams.dengji" placeholder="请选择等级" clearable>
            <el-option v-for="dict in lwlx" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="论文名称" prop="mingcheng">
          <el-input v-model="queryParams.mingcheng" placeholder="请输入名称" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="发表期刊" prop="qikan">
          <el-input v-model="queryParams.qikan" placeholder="请输入期刊" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="发表日期" style="width: 308px">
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
        <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['cqcst:lunwen:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
          v-hasPermi="['cqcst:lunwen:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['cqcst:lunwen:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Check" :disabled="multiple" @click="handleCheck(1)"
          v-hasPermi="['cqcst:lunwen:check']">审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Close" :disabled="multiple" @click="handleCheck(0)"
          v-hasPermi="['cqcst:lunwen:check']">取消审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="info" plain icon="Upload" @click="importRef.openDialog()" v-hasPermi="['cqcst:lunwen:import']">
          导入
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Download" @click="handleExport"
          v-hasPermi="['cqcst:lunwen:export']">导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="lunwenList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" align="center" prop="id" width="80" />
      <el-table-column label="类型" align="center" prop="leixing" width="100" />
      <el-table-column label="方向" align="center" prop="fangxiang" width="100">
        <template #default="scope">
          <dict-tag :options="lwfx" :value="scope.row.fangxiang" />
        </template>
      </el-table-column>
      <el-table-column label="等级" align="center" prop="dengji" width="100">
        <template #default="scope">
          <dict-tag :options="lwlx" :value="scope.row.dengji" />
        </template>
      </el-table-column>
      <el-table-column label="名称" align="center" prop="mingcheng" width="300" />
      <el-table-column label="期刊" align="center" prop="qikan" width="300" />
      <el-table-column label="日期" align="center" prop="riqi" width="100">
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
            v-hasPermi="['cqcst:lunwen:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
            v-hasPermi="['cqcst:lunwen:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize" @pagination="getList" />

    <!-- 添加或修改论文对话框 -->
    <el-dialog :title="title" v-model="open" width="900px" append-to-body>
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane label="基本信息" name="first">
          <el-form ref="lunwenRef" :model="form" :rules="rules" label-width="80px">
            <!-- 第一行：论文类型 + 论文方向 -->
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="论文类型" prop="leixing">
                  <el-select v-model="form.leixing" placeholder="请选择论文类型" style="width: 100%;">
                    <el-option v-for="dict in jsxs" :key="dict.value" :label="dict.label"
                      :value="dict.value"></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="论文方向" prop="fangxiang">
                  <el-select v-model="form.fangxiang" placeholder="请选择论文方向" style="width: 100%;">
                    <el-option v-for="dict in lwfx" :key="dict.value" :label="dict.label"
                      :value="dict.value"></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>

            <!-- 第二行：论文等级 + 论文名称 -->
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="论文等级" prop="dengji">
                  <el-select v-model="form.dengji" placeholder="请选择论文等级" style="width: 100%;">
                    <el-option v-for="dict in lwlx" :key="dict.value" :label="dict.label"
                      :value="dict.value"></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="论文名称" prop="mingcheng">
                  <el-input v-model="form.mingcheng" placeholder="请输入论文名称" />
                </el-form-item>
              </el-col>
            </el-row>

            <!-- 第三行：发表期刊 + 期数 -->
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="发表期刊" prop="qikan">
                  <el-input v-model="form.qikan" placeholder="请输入发表期刊" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="期数" prop="qishu">
                  <el-input v-model="form.qishu" placeholder="请输入期数" />
                </el-form-item>
              </el-col>
            </el-row>

            <!-- 第四行：刊号 + 检索号 -->
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="刊号" prop="kanhao">
                  <el-input v-model="form.kanhao" placeholder="请输入刊号" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="检索号" prop="jiansuohao">
                  <el-input v-model="form.jiansuohao" placeholder="请输入检索号" />
                </el-form-item>
              </el-col>
            </el-row>

            <!-- 第五行：发表日期（单独一行但占满宽度，保持布局统一） -->
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="发表日期" prop="riqi">
                  <el-date-picker clearable v-model="form.riqi" type="date" value-format="YYYY-MM-DD"
                    placeholder="请选择日期" style="width: 100%;">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <!-- 空列占位，保持每行两列的视觉一致性 -->
              <el-col :span="12"></el-col>
            </el-row>
            <el-form-item label="备注" prop="beizhu">
              <el-input v-model="form.beizhu" placeholder="请输入备注" type="textarea" />
            </el-form-item>
            <el-form-item label="附件" prop="fujian">
              <image-upload v-model="form.fujian" />
            </el-form-item>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="成果归属" name="second">
          <!-- flag -->
          <UserSelector :belongStr="form.belongs" ref="userSelector"></UserSelector>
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
    <ImportExcel ref="importRef" title="论文信息导入" url="cqcst/lunwen/importData" template-url="cqcst/lunwen/importTemplate"
      :refresh="getList" />
  </div>
</template>

<script setup name="Lunwen">
// flag
import DepartmentSelector from '@/components/DepartmentSelector/index.vue';
import UserSelector from '@/components/UserSelector/index.vue';
import ImportExcel from '@/components/ImportExcel/index.vue'
const importRef = ref(null)
const departmentSelector = ref(null)
const userSelector = ref(null)

import { listLunwen, getLunwen, delLunwen, addLunwen, updateLunwen, checkLunwenBatch } from "@/api/cqcst/lunwen"

const activeName = ref("first")
const { proxy } = getCurrentInstance()
const { lwfx, lwlx, jsxs } = proxy.useDict('lwfx', 'lwlx', 'jsxs')
const lunwenList = ref([])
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
    fangxiang: null,
    dengji: null,
    mingcheng: null,
    qikan: null,
    riqi: null,
  },
  rules: {
    leixing: [
      { required: true, message: "类型不能为空", trigger: "change" }
    ],
    fangxiang: [
      { required: true, message: "方向不能为空", trigger: "change" }
    ],
    dengji: [
      { required: true, message: "等级不能为空", trigger: "change" }
    ],
    mingcheng: [
      { required: true, message: "名称不能为空", trigger: "blur" }
    ],
    qikan: [
      { required: true, message: "期刊不能为空", trigger: "blur" }
    ],
    qishu: [
      { required: true, message: "期数不能为空", trigger: "blur" }
    ],
    kanhao: [
      { required: true, message: "刊号不能为空", trigger: "blur" }
    ],
    riqi: [
      { required: true, message: "日期不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询论文列表 */
function getList() {
  loading.value = true
  listLunwen(queryParams.value).then(response => {
    // 将response.rows中的belongs属性转为对象
    response.rows.forEach(item => {
      item.belongs = JSON.parse(item.belongs)
    });
    lunwenList.value = response.rows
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
    fangxiang: null,
    dengji: null,
    mingcheng: null,
    qikan: null,
    qishu: null,
    kanhao: null,
    jiansuohao: null,
    riqi: null,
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
  proxy.resetForm("lunwenRef")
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
  title.value = "添加论文"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getLunwen(_id).then(response => {
    // flag
    form.value = response.data
    open.value = true
    title.value = "修改论文"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["lunwenRef"].validate(valid => {
    if (valid) {
      form.value.belongList = userSelector.value.getData()
      // flag
      if (form.value.belongList.length == 0) {
        proxy.$modal.msgError("请添加成果归属信息")
        activeName.value = "second"
        return
      }

      if (form.value.id != null) {
        updateLunwen(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addLunwen(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除论文编号为"' + _ids + '"的数据项？').then(function () {
    return delLunwen(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => { })
}

/** 审核按钮操作 */
function handleCheck(checkFlag) {
  const _ids = ids.value
  const msg = checkFlag == 1 ? '审核' : '取消审核'
  proxy.$modal.confirm('是否确认' + msg + '论文编号为"' + _ids + '"的数据项？').then(function () {
    return checkLunwenBatch(checkFlag, _ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess(msg + "成功")
  }).catch(() => { })
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('cqcst/lunwen/export', {
    ...queryParams.value
  }, `lunwen_${new Date().getTime()}.xlsx`)
}

// flag
onMounted(() => {
  getList()
})  
</script>
