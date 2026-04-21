<template>
  <el-form ref="formRef" :model="form" label-width="120px">
    <el-tabs v-model="activeTab">
      <el-tab-pane label="基本信息" name="basic">
        <el-form-item label="任务名称" prop="taskName" required>
          <el-input v-model="form.taskName" placeholder="请输入任务名称" />
        </el-form-item>
        <el-form-item label="任务描述" prop="taskDesc">
          <el-input v-model="form.taskDesc" type="textarea" rows="4" placeholder="请输入任务描述" />
        </el-form-item>
        <el-form-item label="开始时间" prop="startTime" required>
          <el-date-picker
            v-model="form.startTime"
            type="datetime"
            placeholder="选择开始时间"
            value-format="YYYY-MM-DD HH:mm:ss"
          />
        </el-form-item>
        <el-form-item label="结束时间" prop="endTime" required>
          <el-date-picker
            v-model="form.endTime"
            type="datetime"
            placeholder="选择结束时间"
            value-format="YYYY-MM-DD HH:mm:ss"
          />
        </el-form-item>
        <el-form-item label="预警天数" prop="warningDays">
          <el-input-number v-model="form.warningDays" :min="1" :max="30" placeholder="请输入预警天数" />
        </el-form-item>
      </el-tab-pane>

      <el-tab-pane label="接收对象" name="recipients">
        <el-form-item label="接收部门">
          <el-tree-select
            v-model="deptIds"
            :data="deptOptions"
            :props="deptProps"
            multiple
            placeholder="请选择接收部门"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="接收用户">
          <el-select
            v-model="userIds"
            multiple
            filterable
            remote
            reserve-keyword
            placeholder="请输入用户姓名搜索"
            :remote-method="remoteMethod"
            :loading="loading"
            style="width: 100%"
          >
            <el-option
              v-for="user in userOptions"
              :key="user.userId"
              :label="user.nickName"
              :value="user.userId"
            />
          </el-select>
        </el-form-item>
      </el-tab-pane>

      <el-tab-pane label="任务配置" name="config">
        <el-form-item label="需要提交表单" prop="needForm">
          <el-switch v-model="form.needForm" />
        </el-form-item>
        <el-form-item v-if="form.needForm" label="表单配置">
          <div class="form-create-container">
            <!-- 这里将集成FormCreate组件 -->
            <el-input v-model="formConfig" type="textarea" rows="10" placeholder="请输入表单配置JSON" />
          </div>
        </el-form-item>
        <el-form-item label="需要上传文件" prop="needFile">
          <el-switch v-model="form.needFile" />
        </el-form-item>
        <el-form-item v-if="form.needFile" label="文件类型">
          <el-input v-model="form.fileTypes" placeholder="请输入允许的文件类型，多个用逗号分隔" />
        </el-form-item>
        <el-form-item v-if="form.needFile" label="文件大小限制(MB)">
          <el-input-number v-model="form.fileSizeLimit" :min="1" :max="100" placeholder="请输入文件大小限制" />
        </el-form-item>
      </el-tab-pane>
    </el-tabs>

    <div class="dialog-footer">
      <el-button @click="cancel">取消</el-button>
      <el-button type="primary" @click="submitForm">确定</el-button>
    </div>
  </el-form>
</template>

<script setup>

import { getTask, addTask, updateTask, getDeptTree, getUsers } from '@/api/cqcst/task'

const emit = defineEmits(['success'])
const formRef = ref(null)
const activeTab = ref('basic')
const loading = ref(false)
const taskId = ref(0)
const deptIds = ref([])
const userIds = ref([])
const deptOptions = ref([])
const userOptions = ref([])
const formConfig = ref('')

const form = reactive({
  taskId: 0,
  taskName: '',
  taskDesc: '',
  startTime: '',
  endTime: '',
  status: 'PENDING',
  needForm: 0,
  needFile: 0,
  fileTypes: '',
  fileSizeLimit: 10,
  warningDays: 1
})

const deptProps = {
  value: 'deptId',
  label: 'deptName',
  children: 'children'
}

const setTaskId = (id) => {
  taskId.value = id
  if (id) {
    loadTaskData(id)
  } else {
    resetForm()
  }
}

const loadTaskData = async (id) => {
  try {
    const res = await getTask(id)
    const task = res.task
    Object.assign(form, task)
    
    // 处理接收对象
    const recipients = res.recipients || []
    deptIds.value = recipients.filter(r => r.recipientType === 'DEPT').map(r => r.recipientIdValue)
    userIds.value = recipients.filter(r => r.recipientType === 'USER').map(r => r.recipientIdValue)
    
    // 处理表单配置
    if (res.formConfig) {
      formConfig.value = res.formConfig.formConfig
    }
  } catch (error) {
    ElMessage.error('获取任务信息失败')
  }
}

const resetForm = () => {
  form.taskId = 0
  form.taskName = ''
  form.taskDesc = ''
  form.startTime = ''
  form.endTime = ''
  form.status = 'PENDING'
  form.needForm = 0
  form.needFile = 0
  form.fileTypes = ''
  form.fileSizeLimit = 10
  form.warningDays = 1
  deptIds.value = []
  userIds.value = []
  formConfig.value = ''
}

const loadDeptTree = async () => {
  try {
    const res = await getDeptTree()
    deptOptions.value = res
  } catch (error) {
    ElMessage.error('获取部门树失败')
  }
}

const remoteMethod = async (query) => {
  if (query) {
    loading.value = true
    try {
      const res = await getUsers(query)
      userOptions.value = res
    } catch (error) {
      ElMessage.error('获取用户列表失败')
    } finally {
      loading.value = false
    }
  } else {
    userOptions.value = []
  }
}

const submitForm = async () => {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    
    // 构建接收对象列表
    const recipients = []
    
    // 添加部门
    deptIds.value.forEach(deptId => {
      recipients.push({
        recipientType: 'DEPT',
        recipientIdValue: deptId
      })
    })
    
    // 添加用户
    userIds.value.forEach(userId => {
      recipients.push({
        recipientType: 'USER',
        recipientIdValue: userId
      })
    })
    
    // 构建表单配置
    let formConfigObj = null
    if (form.needForm && formConfig.value) {
      formConfigObj = {
        taskId: form.taskId,
        formConfig: formConfig.value
      }
    }
    
    const requestData = {
      task: form,
      recipients: recipients,
      formConfig: formConfigObj
    }
    
    if (form.taskId) {
      await updateTask(requestData)
      ElMessage.success('修改成功')
    } else {
      await addTask(requestData)
      ElMessage.success('新增成功')
    }
    
    emit('success')
  } catch (error) {
    ElMessage.error('提交失败')
  }
}

const cancel = () => {
  emit('success')
}

onMounted(() => {
  loadDeptTree()
})

// 暴露setTaskId方法
defineExpose({
  setTaskId
})
</script>

<style scoped>
.dialog-footer {
  text-align: right;
  margin-top: 20px;
}

.form-create-container {
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  padding: 10px;
}
</style>
