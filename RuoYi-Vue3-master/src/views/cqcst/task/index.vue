<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="任务名称" prop="taskName">
        <el-input
          v-model="queryParams.taskName"
          placeholder="请输入任务名称"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="任务状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择任务状态" clearable>
          <el-option label="未开始" value="PENDING" />
          <el-option label="进行中" value="IN_PROGRESS" />
          <el-option label="已完成" value="COMPLETED" />
          <el-option label="已逾期" value="OVERDUE" />
          <el-option label="已取消" value="CANCELLED" />
        </el-select>
      </el-form-item>
      <el-form-item label="开始时间" prop="startTime">
        <el-date-picker
          v-model="queryParams.startTime"
          type="date"
          placeholder="选择开始时间"
          value-format="YYYY-MM-DD"
        />
      </el-form-item>
      <el-form-item label="结束时间" prop="endTime">
        <el-date-picker
          v-model="queryParams.endTime"
          type="date"
          placeholder="选择结束时间"
          value-format="YYYY-MM-DD"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['cqcst:task:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['cqcst:task:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['cqcst:task:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['cqcst:task:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" />
    </el-row>

    <el-table v-loading="loading" :data="taskList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="任务ID" prop="taskId" width="100" />
      <el-table-column label="任务名称" prop="taskName">
        <template #default="scope">
          <el-link type="primary" @click="handleDetail(scope.row)">{{ scope.row.taskName }}</el-link>
        </template>
      </el-table-column>
      <el-table-column label="开始时间" prop="startTime" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.startTime, '{y}-{m}-{d} {h}:{i}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="结束时间" prop="endTime" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.endTime, '{y}-{m}-{d} {h}:{i}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" prop="status" width="100">
        <template #default="scope">
          <el-tag :type="getStatusType(scope.row.status)">{{ getStatusLabel(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建人" prop="createBy" width="100" />
      <el-table-column label="创建时间" prop="createTime" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150" align="center">
        <template #default="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleDetail(scope.row)"
            v-hasPermi="['cqcst:task:query']"
          >查看</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['cqcst:task:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['cqcst:task:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改任务对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="1200px" append-to-body>
      <task-form ref="taskForm" @success="handleSuccess" />
    </el-dialog>

    <!-- 任务详情对话框 -->
    <el-dialog :title="'任务详情'" :visible.sync="detailOpen" width="1200px" append-to-body>
      <task-detail :taskId="detailTaskId" />
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getTaskList, deleteTask, exportTask } from '@/api/cqcst/task'
import TaskForm from './form.vue'
import TaskDetail from './detail.vue'
import Pagination from '@/components/Pagination'
import RightToolbar from '@/components/RightToolbar'
const loading = ref(false)
const open = ref(false)
const detailOpen = ref(false)
const title = ref('')
const single = ref(true)
const multiple = ref(true)
const showSearch = ref(true)
const taskList = ref([])
const total = ref(0)
const detailTaskId = ref(0)
const queryParams = ref({
  pageNum: 1,
  pageSize: 10,
  taskName: '',
  status: '',
  startTime: '',
  endTime: ''
})
const selectionList = ref([])

const handleSelectionChange = (val) => {
  selectionList.value = val
  single.value = val.length !== 1
  multiple.value = val.length === 0
}

const getList = async () => {
  loading.value = true
  try {
    const res = await getTaskList(queryParams.value)
    taskList.value = res.rows
    total.value = res.total
  } catch (error) {
    ElMessage.error('获取任务列表失败')
  } finally {
    loading.value = false
  }
}

const handleQuery = () => {
  queryParams.value.pageNum = 1
  getList()
}

const resetQuery = () => {
  queryParams.value = {
    pageNum: 1,
    pageSize: 10,
    taskName: '',
    status: '',
    startTime: '',
    endTime: ''
  }
  handleQuery()
}

const handleAdd = () => {
  open.value = true
  title.value = '新增任务'
}

const handleUpdate = (row) => {
  open.value = true
  title.value = '修改任务'
  // 传递任务ID给表单组件
  const taskForm = document.querySelector('.task-form')
  if (taskForm) {
    taskForm.__vueParentComponent.proxy.setTaskId(row.taskId)
  }
}

const handleDelete = async (row) => {
  const taskIds = row.taskId ? [row.taskId] : selectionList.value.map(item => item.taskId)
  try {
    await deleteTask(taskIds)
    ElMessage.success('删除成功')
    getList()
  } catch (error) {
    ElMessage.error('删除失败')
  }
}

const handleExport = async () => {
  try {
    await exportTask(queryParams.value)
  } catch (error) {
    ElMessage.error('导出失败')
  }
}

const handleDetail = (row) => {
  detailTaskId.value = row.taskId
  detailOpen.value = true
}

const handleSuccess = () => {
  open.value = false
  getList()
}

const getStatusType = (status) => {
  switch (status) {
    case 'PENDING': return 'info'
    case 'IN_PROGRESS': return 'warning'
    case 'COMPLETED': return 'success'
    case 'OVERDUE': return 'danger'
    case 'CANCELLED': return 'default'
    default: return 'info'
  }
}

const getStatusLabel = (status) => {
  switch (status) {
    case 'PENDING': return '未开始'
    case 'IN_PROGRESS': return '进行中'
    case 'COMPLETED': return '已完成'
    case 'OVERDUE': return '已逾期'
    case 'CANCELLED': return '已取消'
    default: return status
  }
}

onMounted(() => {
  getList()
})
</script>

<style scoped>
.mb8 {
  margin-bottom: 8px;
}
</style>
