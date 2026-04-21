<template>
  <el-dialog :title="title" v-model="open" width="400px" append-to-body>
    <el-upload
      ref="uploadRef"
      :limit="1"
      accept=".xlsx, .xls"
      :headers="headers"
      :action="action"
      :disabled="isUploading"
      :on-progress="handleFileUploadProgress"
      :on-success="handleFileSuccess"
      :on-change="handleFileChange"
      :on-remove="handleFileRemove"
      :auto-upload="false"
      drag
    >
      <el-icon class="el-icon--upload"><upload-filled /></el-icon>
      <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>

      <template #tip>
        <div class="el-upload__tip text-center">
          <div class="el-upload__tip">
            <el-checkbox v-model="updateSupport" /> 是否更新已经存在的数据
          </div>
          <span>仅允许导入xls、xlsx格式文件。</span>
          <el-link type="primary" underline="never" style="font-size:12px" @click="handleDownloadTemplate">
            下载模板
          </el-link>
        </div>
      </template>
    </el-upload>

    <template #footer>
      <div class="dialog-footer">
        <el-button type="primary" @click="submitFileForm">确 定</el-button>
        <el-button @click="close">取 消</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup>
import { getToken } from '@/utils/auth'
import { ref, reactive, computed, getCurrentInstance } from 'vue'
const { proxy } = getCurrentInstance()

const props = defineProps({
  title: { type: String, default: '数据导入' },
  url: { type: String, required: true },
  templateUrl: { type: String, required: true },
  // 刷新列表方法（页面传入）
  refresh: {
    type: Function,
    required: true
  }
})

const emit = defineEmits(['success'])

const open = ref(false)
const isUploading = ref(false)
const updateSupport = ref(0)
const uploadRef = ref(null)
const selectedFile = ref(null)

const headers = reactive({ Authorization: 'Bearer ' + getToken() })

const action = computed(() => {
  return import.meta.env.VITE_APP_BASE_API + props.url + '?updateSupport=' + updateSupport.value
})

// 打开弹窗
function openDialog() {
  open.value = true
  selectedFile.value = null
  isUploading.value = false
}

// 关闭弹窗
function close() {
  open.value = false
  selectedFile.value = null
}

// 下载模板
function handleDownloadTemplate() {
  proxy.download(
    props.templateUrl,
    {},
    `${props.title}模版_${new Date().getTime()}.xlsx`
  )
}

// 文件选择
function handleFileChange(file) {
  selectedFile.value = file
}

// 文件移除
function handleFileRemove() {
  selectedFile.value = null
}

// 上传中
function handleFileUploadProgress() {
  isUploading.value = true
}

/** 文件上传成功处理 */
const handleFileSuccess = (response, file, fileList) => {
  open.value = false
  isUploading.value = false
  proxy.$refs["uploadRef"].handleRemove(file)

  if (response.msg == '导入成功') {
    proxy.$alert("<div style='overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;'>" + response.msg + "</div>", "导入结果", { dangerouslyUseHTMLString: true })
  } else {
    proxy.$modal.msgError("部分数据导入失败，已下载失败文件")
    proxy.download(
      `common/download?filename=${response.msg}&delete=true`,
      { fileName: response.msg, delete: true },
      `${props.title}失败_${new Date().getTime()}.xlsx`)
  }

  // 自动刷新列表
  props.refresh()
  emit('success', response)
}

// 提交上传
function submitFileForm() {
  const file = selectedFile.value
  if (!file) {
    proxy.$modal.msgError('请选择上传文件')
    return
  }
  const name = file.name.toLowerCase()
  if (!name.endsWith('.xls') && !name.endsWith('.xlsx')) {
    proxy.$modal.msgError('请选择 xls/xlsx 文件')
    return
  }
  uploadRef.value.submit()
}

defineExpose({ openDialog })
</script>