<template>
  <div v-if="task" class="task-detail">
    <el-descriptions :column="1" border>
      <el-descriptions-item label="任务名称">{{ task.taskName }}</el-descriptions-item>
      <el-descriptions-item label="任务描述">{{ task.taskDesc }}</el-descriptions-item>
      <el-descriptions-item label="开始时间">{{ parseTime(task.startTime, '{y}-{m}-{d} {h}:{i}') }}</el-descriptions-item>
      <el-descriptions-item label="结束时间">{{ parseTime(task.endTime, '{y}-{m}-{d} {h}:{i}') }}</el-descriptions-item>
      <el-descriptions-item label="状态">
        <el-tag :type="getStatusType(task.status)">{{ getStatusLabel(task.status) }}</el-tag>
      </el-descriptions-item>
      <el-descriptions-item label="需要提交表单">{{ task.needForm ? '是' : '否' }}</el-descriptions-item>
      <el-descriptions-item label="需要上传文件">{{ task.needFile ? '是' : '否' }}</el-descriptions-item>
      <el-descriptions-item v-if="task.needFile" label="文件类型">{{ task.fileTypes }}</el-descriptions-item>
      <el-descriptions-item v-if="task.needFile" label="文件大小限制">{{ task.fileSizeLimit }}MB</el-descriptions-item>
      <el-descriptions-item label="预警天数">{{ task.warningDays }}天</el-descriptions-item>
      <el-descriptions-item label="创建人">{{ task.createBy }}</el-descriptions-item>
      <el-descriptions-item label="创建时间">{{ parseTime(task.createTime, '{y}-{m}-{d} {h}:{i}') }}</el-descriptions-item>
    </el-descriptions>

    <el-divider>接收对象</el-divider>
    <el-row>
      <el-col :span="12">
        <h4>接收部门</h4>
        <el-tag v-for="dept in deptList" :key="dept.deptId" class="mb2">{{ dept.deptName }}</el-tag>
      </el-col>
      <el-col :span="12">
        <h4>接收用户</h4>
        <el-tag v-for="user in userList" :key="user.userId" class="mb2">{{ user.nickName }}</el-tag>
      </el-col>
    </el-row>

    <el-divider>状态历史</el-divider>
    <el-table :data="statusHistory" style="width: 100%">
      <el-table-column label="操作时间" prop="operateTime" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.operateTime, '{y}-{m}-{d} {h}:{i}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作人" prop="operatorId" width="100" />
      <el-table-column label="旧状态" prop="oldStatus">
        <template #default="scope">
          <span>{{ getStatusLabel(scope.row.oldStatus) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="新状态" prop="newStatus">
        <template #default="scope">
          <span>{{ getStatusLabel(scope.row.newStatus) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" prop="remark" />
    </el-table>

    <el-divider>任务提交</el-divider>
    <div v-if="submission">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="提交时间">{{ parseTime(submission.submitTime, '{y}-{m}-{d} {h}:{i}') }}</el-descriptions-item>
        <el-descriptions-item label="提交状态">{{ getSubmissionStatusLabel(submission.status) }}</el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">{{ submission.remark }}</el-descriptions-item>
      </el-descriptions>
      
      <div v-if="submission.formData" class="mt20">
        <h4>表单数据</h4>
        <pre>{{ submission.formData }}</pre>
      </div>
      
      <div v-if="attachments && attachments.length > 0" class="mt20">
        <h4>附件</h4>
        <el-list>
          <el-list-item v-for="attachment in attachments" :key="attachment.attachmentId">
            <el-link type="primary" @click="downloadAttachment(attachment)">{{ attachment.fileName }}</el-link>
            <span class="ml20">{{ formatFileSize(attachment.fileSize) }}</span>
          </el-list-item>
        </el-list>
      </div>
    </div>
    <div v-else class="text-center text-gray">
      暂未提交
    </div>
  </div>
  <div v-else class="text-center text-gray">
    加载中...
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { getTask, getTaskStatusHistory, getTaskSubmission, downloadAttachment } from '@/api/cqcst/task'

const props = defineProps({
  taskId: {
    type: Number,
    required: true
  }
})

const task = ref(null)
const deptList = ref([])
const userList = ref([])
const statusHistory = ref([])
const submission = ref(null)
const attachments = ref([])

const loadTaskData = async () => {
  try {
    const res = await getTask(props.taskId)
    task.value = res.task
    
    // 处理接收对象
    const recipients = res.recipients || []
    // 这里需要根据recipientIdValue获取部门和用户信息
    // 实际项目中应该调用接口获取
    deptList.value = recipients.filter(r => r.recipientType === 'DEPT').map(r => ({
      deptId: r.recipientIdValue,
      deptName: `部门${r.recipientIdValue}`
    }))
    userList.value = recipients.filter(r => r.recipientType === 'USER').map(r => ({
      userId: r.recipientIdValue,
      nickName: `用户${r.recipientIdValue}`
    }))
  } catch (error) {
    ElMessage.error('获取任务信息失败')
  }
}

const loadStatusHistory = async () => {
  try {
    const res = await getTaskStatusHistory(props.taskId)
    statusHistory.value = res
  } catch (error) {
    ElMessage.error('获取状态历史失败')
  }
}

const loadSubmission = async () => {
  try {
    const res = await getTaskSubmission(props.taskId)
    submission.value = res.submission
    attachments.value = res.attachments || []
  } catch (error) {
    // 暂未提交时可能会报错，忽略
  }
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
    default: return status || '无'
  }
}

const getSubmissionStatusLabel = (status) => {
  switch (status) {
    case 'SUBMITTED': return '已提交'
    case 'APPROVED': return '已审批'
    case 'REJECTED': return '已拒绝'
    default: return status
  }
}

const formatFileSize = (size) => {
  if (size < 1024) {
    return size + ' B'
  } else if (size < 1024 * 1024) {
    return (size / 1024).toFixed(2) + ' KB'
  } else {
    return (size / (1024 * 1024)).toFixed(2) + ' MB'
  }
}

const handleDownloadAttachment = async (attachment) => {
  try {
    await downloadAttachment(attachment.attachmentId)
  } catch (error) {
    ElMessage.error('下载失败')
  }
}

watch(() => props.taskId, (newVal) => {
  if (newVal) {
    loadTaskData()
    loadStatusHistory()
    loadSubmission()
  }
}, { immediate: true })

onMounted(() => {
  if (props.taskId) {
    loadTaskData()
    loadStatusHistory()
    loadSubmission()
  }
})
</script>

<style scoped>
.task-detail {
  padding: 20px;
}

.mb2 {
  margin-bottom: 2px;
  margin-right: 10px;
}

.mt20 {
  margin-top: 20px;
}

.text-gray {
  color: #909399;
}
</style>
