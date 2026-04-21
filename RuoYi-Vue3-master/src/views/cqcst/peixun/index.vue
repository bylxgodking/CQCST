<template>
  <div class="app-container">
    <div style="margin-bottom: 20px;border-bottom: 2px solid #eee;" v-show="showSearch">
      <!-- flag -->
      <DepartmentSelector :handleQuery="handleQuery" ref="departmentSelector"></DepartmentSelector>
      <el-form :model="queryParams" ref="queryRef" :inline="true" label-width="68px">
        <el-form-item label="培训类型" prop="leixing">
          <el-select v-model="queryParams.leixing" placeholder="请选择培训类型" clearable>
            <el-option v-for="dict in jsxs" :key="dict.value" :label="dict.label" :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="培训项目" prop="xiangmu">
          <el-input v-model="queryParams.xiangmu" placeholder="请输入培训项目" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="培训日期" style="width: 308px">
          <el-date-picker v-model="daterangeRiqi" value-format="YYYY-MM-DD" type="daterange" range-separator="-"
            start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
        </el-form-item>
        <el-form-item label="培训单位" prop="danwei">
          <el-input v-model="queryParams.danwei" placeholder="请输入培训单位" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </div>


    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['cqcst:peixun:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
          v-hasPermi="['cqcst:peixun:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['cqcst:peixun:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Check" :disabled="multiple" @click="handleCheck(1)"
          v-hasPermi="['cqcst:peixun:check']">审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Close" :disabled="multiple" @click="handleCheck(0)"
          v-hasPermi="['cqcst:peixun:check']">取消审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="info" plain icon="Upload" @click="importRef.openDialog()" v-hasPermi="['cqcst:lunwen:import']">
          导入
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Download" @click="handleExport"
          v-hasPermi="['cqcst:peixun:export']">导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="peixunList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" align="center" prop="id" width="55" />
      <el-table-column label="培训类型" align="center" prop="leixing" width="80">
        <template #default="scope">
          <dict-tag :options="jsxs" :value="scope.row.leixing" />
        </template>
      </el-table-column>
      <el-table-column label="培训项目" prop="xiangmu" width="500" />
      <el-table-column label="培训日期" align="center" prop="riqi" width="100">
        <template #default="scope">
          <span>{{ parseTime(scope.row.riqi, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="培训单位" prop="danwei" width="300" />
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
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['cqcst:peixun:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
            v-hasPermi="['cqcst:peixun:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize" @pagination="getList" />

    <!-- 添加或修改培训情况对话框 -->
    <el-dialog :title="title" v-model="open" width="900px" append-to-body>
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane label="基本信息" name="first">
          <el-form ref="peixunRef" :model="form" :rules="rules" label-width="80px">
            <!-- 一行两列表单 -->
            <el-row :gutter="20">
              <!-- 培训类型 -->
              <el-col :span="12">
                <el-form-item label="培训类型" prop="leixing">
                  <el-select v-model="form.leixing" placeholder="请选择培训类型">
                    <el-option v-for="dict in jsxs" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
              </el-col>

              <!-- 培训项目 -->
              <el-col :span="12">
                <el-form-item label="培训项目" prop="xiangmu">
                  <el-input v-model="form.xiangmu" placeholder="请输入培训项目" />
                </el-form-item>
              </el-col>

              <!-- 证书编号 -->
              <el-col :span="12">
                <el-form-item label="证书编号" prop="zhengshu">
                  <el-input v-model="form.zhengshu" placeholder="请输入证书编号" />
                </el-form-item>
              </el-col>

              <!-- 培训日期 -->
              <el-col :span="12">
                <el-form-item label="培训日期" prop="riqi">
                  <el-date-picker clearable v-model="form.riqi" type="date" value-format="YYYY-MM-DD"
                    placeholder="请选择培训日期" style="width: 100%" />
                </el-form-item>
              </el-col>

              <!-- 培训单位 单独占一行 -->
              <el-col :span="12">
                <el-form-item label="培训单位" prop="danwei">
                  <el-input v-model="form.danwei" placeholder="请输入培训单位" />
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
          <!-- flag -->
          <UserSelector :belongStr="form.belongs" :multi="false" ref="userSelector"></UserSelector>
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
    <ImportExcel ref="importRef" title="培训信息导入" url="cqcst/peixun/importData" template-url="cqcst/peixun/importTemplate"
      :refresh="getList" />
  </div>
</template>

<script setup name="Peixun">
import DepartmentSelector from '@/components/DepartmentSelector/index.vue';
import UserSelector from '@/components/UserSelector/index.vue';
import { listPeixun, getPeixun, delPeixun, addPeixun, updatePeixun, checkPeixunBatch } from "@/api/cqcst/peixun"
import ImportExcel from '@/components/ImportExcel/index.vue'
const importRef = ref(null)
const departmentSelector = ref(null)
const userSelector = ref(null)
const activeName = ref("first")
const { proxy } = getCurrentInstance()
const { jsxs } = proxy.useDict('jsxs')

const peixunList = ref([])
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
    xiangmu: null,
    riqi: null,
    danwei: null,
  },
  rules: {
    leixing: [
      { required: true, message: "培训类型不能为空", trigger: "change" }
    ],
    xiangmu: [
      { required: true, message: "培训项目不能为空", trigger: "blur" }
    ],
    zhengshu: [
      { required: true, message: "证书编号不能为空", trigger: "blur" }
    ],
    riqi: [
      { required: true, message: "培训日期不能为空", trigger: "blur" }
    ],
    danwei: [
      { required: true, message: "培训单位不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询培训情况列表 */
function getList() {
  loading.value = true
  queryParams.value.params = {}
  if (null != daterangeRiqi.value && '' != daterangeRiqi.value) {
    queryParams.value.params["beginRiqi"] = daterangeRiqi.value[0]
    queryParams.value.params["endRiqi"] = daterangeRiqi.value[1]
  }
  queryParams.value.params = { ...queryParams.value.params, ...departmentSelector.value.getData() }
  listPeixun(queryParams.value).then(response => {
    // 将response.rows中的belongs属性转为对象
    response.rows.forEach(item => {
      item.belongs = JSON.parse(item.belongs)
    });
    peixunList.value = response.rows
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
    xiangmu: null,
    zhengshu: null,
    riqi: null,
    danwei: null,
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
  proxy.resetForm("peixunRef")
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
  title.value = "添加培训情况"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getPeixun(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改培训情况"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["peixunRef"].validate(valid => {
    if (valid) {
      form.value.belongs = userSelector.value.getData()
      // flag
      if (form.value.belongs.length == 2) {
        proxy.$modal.msgError("请添加成果归属信息")
        activeName.value = "second"
        return
      }

      if (form.value.id != null) {
        updatePeixun(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addPeixun(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除培训情况编号为"' + _ids + '"的数据项？').then(function () {
    return delPeixun(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => { })
}

/** 审核按钮操作 */
function handleCheck(checkFlag) {
  const _ids = ids.value
  const msg = checkFlag == 1 ? '审核' : '取消审核'
  proxy.$modal.confirm('是否确认' + msg + '培训情况编号为"' + _ids + '"的数据项？').then(function () {
    return checkPeixunBatch(checkFlag, _ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess(msg + "成功")
  }).catch(() => { })
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('cqcst/peixun/export', {
    ...queryParams.value
  }, `peixun_${new Date().getTime()}.xlsx`)
}

// flag
onMounted(() => {
  getList()
})  
</script>
