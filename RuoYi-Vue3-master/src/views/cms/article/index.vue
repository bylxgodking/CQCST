<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="分类名称" prop="categoryName">
        <el-input v-model="queryParams.categoryName" placeholder="请输入分类名称" clearable @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="文章标题" prop="title">
        <el-input v-model="queryParams.title" placeholder="请输入文章标题" clearable @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="创建时间" prop="startCreateTime">
        <el-date-picker v-model="queryParams.params.startCreateTime" type="date" value-format="YYYY-MM-DD"
          placeholder="开始日期" clearable @keyup.enter="handleQuery" />
        －
        <el-date-picker v-model="queryParams.params.endCreateTime" type="date" value-format="YYYY-MM-DD"
          placeholder="结束日期" clearable @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="articleList">
      <el-table-column label="创建时间" prop="createTime" width="150">
        <template #default="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="创建者" prop="createBy" width="150" />
      <el-table-column label="分类" prop="categoryName" width="200" />
      <el-table-column label="标题" prop="title">
        <template #default="scope">
          <el-link type="primary" @click="handleDetail(scope.row)">{{ scope.row.title }}</el-link>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize" @pagination="getList" />

    <el-dialog title="文章详情" v-model="detailVisible" width="900px" append-to-body>
      <div class="article-detail">
        <h1 class="article-title">{{ detailForm.title }}</h1>
        <div class="article-meta">
          <span class="meta-item">
            <el-icon><User /></el-icon>
            {{ detailForm.author }}
          </span>
          <span class="meta-item" v-if="detailForm.source">
            <el-icon><Link /></el-icon>
            {{ detailForm.source }}
          </span>
          <span class="meta-item">
            <el-icon><Clock /></el-icon>
            {{ parseTime(detailForm.createTime) }}
          </span>
          <span class="meta-item">
            <el-tag size="small" type="info">{{ detailForm.categoryName }}</el-tag>
          </span>
        </div>
        <div class="article-attachments" v-if="detailForm.coverImg">
          <span class="attachment-label">附件：</span>
          <el-link v-for="(file, index) in detailForm.coverImg.split(',')" :key="index" type="primary"
            @click="downloadFile(file.trim())" style="margin-bottom: 4px;">
            <el-icon><Download /></el-icon>
            {{ getFileName(file.trim()) }}
          </el-link>
        </div>
        <el-divider />
        <div class="article-content" v-html="detailForm.content"></div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup name="ArticleShow">
import { ref, reactive, toRefs } from 'vue'
import { listArticle, getArticle } from "@/api/cms/article"
import { User, Link, Clock, Download } from '@element-plus/icons-vue'

const { proxy } = getCurrentInstance()

const articleList = ref([])
const loading = ref(true)
const showSearch = ref(true)
const total = ref(0)
const detailVisible = ref(false)
const detailForm = ref({})

const data = reactive({
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    title: null,
    categoryName: null,
    params: {}
  },
})

const { queryParams } = toRefs(data)

function getList() {
  loading.value = true
  listArticle(queryParams.value).then(response => {
    articleList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

function resetQuery() {
  proxy.resetForm("queryRef")
  queryParams.value.params.startCreateTime = null
  queryParams.value.params.endCreateTime = null
  handleQuery()
}

function handleDetail(row) {
  getArticle(row.articleId).then(response => {
    detailForm.value = response.data
    detailVisible.value = true
  })
}

function downloadFile(filePath) {
  const fullPath = filePath.startsWith('http') ? filePath : import.meta.env.VITE_APP_BASE_API + filePath
  window.open(fullPath, '_blank')
}

function getFileName(filePath) {
  return filePath.split('/').pop()
}

getList()
</script>

<style scoped>
.article-content {
  max-height: 500px;
  overflow-y: auto;
  line-height: 1.8;
}

.article-detail {
  font-family: 'Microsoft YaHei', Arial, sans-serif;
}

.article-title {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
  margin: 0 0 16px 0;
  text-align: center;
  line-height: 1.4;
}

.article-meta {
  display: flex;
  justify-content: center;
  align-items: center;
  flex-wrap: wrap;
  gap: 20px;
  margin-bottom: 16px;
  color: #606266;
  font-size: 14px;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 4px;
}

.article-attachments {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  gap: 8px;
  padding: 12px 16px;
  background: #f5f7fa;
  border-radius: 4px;
  margin-bottom: 16px;
}

.attachment-label {
  font-weight: 500;
  color: #303133;
}
</style>
