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

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['cms:article:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
          v-hasPermi="['cms:article:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['cms:article:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="Download" @click="handleExport"
          v-hasPermi="['cms:article:export']">导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="articleList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" align="center" prop="articleId" width="100" />
      <el-table-column label="分类" prop="categoryName" width="200" />
      <el-table-column label="标题" prop="title" />
      <el-table-column label="创建者" prop="createBy" width="100" />
      <el-table-column label="创建时间" prop="createTime" width="100">
        <template #default="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="可见范围" prop="visibleScope" width="120">
        <template #default="scope">
          <template v-if="!scope.row.deptCount && !scope.row.userCount">
            <el-tag type="success">无限定</el-tag>
          </template>
          <el-popover v-else placement="right" :width="260" trigger="click" @show="handleScopeShow(scope.row)"
            @hide="handleScopeHide">
            <template #reference>
              <el-tag :type="getScopeTagType(scope.row)" disable-transitions style="cursor: pointer;">
                {{ getScopeText(scope.row) }}
              </el-tag>
            </template>
            <div v-if="scopeLoading" class="scope-loading">加载中...</div>
            <div v-else>
              <div v-if="scopeRow.deptNames && scopeRow.userNames">
                <div class="scope-item">
                  <span class="scope-title">部门：</span>
                  <span>{{ scopeRow.deptNames }}</span>
                </div>
                <div class="scope-item">
                  <span class="scope-title">用户：</span>
                  <span>{{ scopeRow.userNames }}</span>
                </div>
              </div>
            </div>
          </el-popover>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="right" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['cms:article:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
            v-hasPermi="['cms:article:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="1200px" append-to-body>
      <el-form ref="articleRef" :model="form" :rules="rules" label-width="80px">
        <el-tabs v-model="activeTab">
          <el-tab-pane label="基本信息" name="basic">
            <el-form-item label="文章分类" prop="categoryId">
              <el-tree-select v-model="form.categoryId" :data="categoryOptions"
                :props="{ value: 'categoryId', label: 'categoryName', children: 'children' }" value-key="categoryId"
                placeholder="请选择文章分类" check-strictly default-expand-all @node-click="categoryChangeHandel" />
            </el-form-item>
            <el-form-item label="文章标题" prop="title">
              <el-input v-model="form.title" placeholder="请输入文章标题" />
            </el-form-item>
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="文章作者" prop="author">
                  <el-input v-model="form.author" placeholder="请输入文章作者" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="文章来源" prop="source">
                  <el-input v-model="form.source" placeholder="请输入文章来源" />
                </el-form-item>
              </el-col>
            </el-row>
            <el-form-item label="文章内容">
              <div style="width: 100%;">
                <editor v-model="form.content" :min-height="192" />
              </div>
            </el-form-item>
            <el-form-item label="文章摘要" prop="summary">
              <el-input v-model="form.summary" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="附件文件" prop="coverImg">
              <file-upload v-model="form.coverImg" :limit="5" :size="20" />
            </el-form-item>
          </el-tab-pane>
          <el-tab-pane label="可见范围" name="permission">
            <el-alert title="提示：部门和用户同时设置时，满足任一条件即可查看；两者均不设置时，所有人可见" type="warning" :closable="false" show-icon
              style="margin-bottom: 20px; padding: 12px 16px; font-weight: 500;" />
            <el-form-item label="可见部门" prop="deptIds">
              <el-tree-select v-model="form.deptIds" :data="deptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' }" value-key="id"
                placeholder="请选择可见部门（不选则所有人可见）" multiple check-strictly clearable default-expand-all
                style="width: 100%" />
            </el-form-item>
            <el-form-item label="可见用户" prop="userIds">
              <div class="user-search-container">
                <el-input v-model="userSearchKeyword" placeholder="输入姓名搜索用户" clearable @input="handleUserSearch"
                  style="width: 200px; margin-right: 10px;">
                  <template #suffix>
                    <el-icon v-if="userSearchLoading" class="el-input__icon is-loading">
                      <Loading />
                    </el-icon>
                  </template>
                </el-input>
                <el-button type="primary" @click="handleUserSearch" :loading="userSearchLoading">搜索</el-button>
                <div v-if="userSearchResults.length > 0" class="user-search-results">
                  <el-card shadow="hover" class="search-result-card">
                    <div v-for="user in userSearchResults" :key="user.userId" @click="handleUserSelect(user)"
                      class="search-result-item">
                      <span>{{ user.name }}</span>
                      <span class="user-dept">{{ user.deptNames || '' }}</span>
                    </div>
                  </el-card>
                </div>
                <div v-if="selectedUsers.length > 0" class="selected-users">
                  <el-tag v-for="user in selectedUsers" :key="user.userId" closable @close="handleUserRemove(user)"
                    style="margin-right: 8px; margin-bottom: 8px;">
                    {{ user.name }}
                  </el-tag>
                </div>
                <div v-if="selectedUsers.length === 0 && !userSearchKeyword" class="user-tip">
                  <span style="color: #909399; font-size: 12px;">暂未选择可见用户，不设置则所有人可见</span>
                </div>
              </div>
            </el-form-item>
          </el-tab-pane>
        </el-tabs>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="submitForm">提交</el-button>
        <el-button @click="dialogVisible = false">取消</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Article">
import { ref, reactive, toRefs } from 'vue'
import { Loading } from '@element-plus/icons-vue'
import { listArticle, delArticle, getArticle, addArticle, updateArticle } from "@/api/cms/article"
import { listCategory } from "@/api/cms/category"
import { listDeptTree } from "@/api/system/dept"
import { listUser, listUserByIds } from "@/api/cqcst/user"

const { proxy } = getCurrentInstance()

const articleList = ref([])
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const scopeRow = ref({})
const scopeLoading = ref(false)

const dialogVisible = ref(false)
const dialogTitle = ref("")
const activeTab = ref('basic')
const isEdit = ref(false)
const categoryOptions = ref([])
const deptOptions = ref([])
const userSearchKeyword = ref('')
const userSearchResults = ref([])
const userSearchLoading = ref(false)
const selectedUsers = ref([])

const data = reactive({
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    title: null,
    categoryName: null,
    status: null,
    isTop: null,
    isRecommend: null,
    params: {}
  },
  form: {
    articleId: null,
    title: null,
    content: null,
    summary: null,
    categoryId: null,
    categoryName: null,
    coverImg: null,
    author: null,
    source: null,
    status: '1',
    viewCount: 0,
    deptIds: [],
    userIds: [],
  },
  rules: {
    title: [
      { required: true, message: "文章标题不能为空", trigger: "blur" }
    ],
    categoryId: [
      { required: true, message: "所属分类不能为空", trigger: "change" }
    ],
    status: [
      { required: true, message: "状态不能为空", trigger: "change" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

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

function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.articleId)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

function getTreeselect() {
  listCategory().then(response => {
    categoryOptions.value = proxy.handleTree(response.data, "categoryId", "parentId")
  })
}

function getDeptTree() {
  listDeptTree().then(response => {
    deptOptions.value = response.data
  })
}

function resetForm() {
  form.value = {
    articleId: null,
    title: null,
    content: null,
    summary: null,
    categoryId: null,
    categoryName: null,
    coverImg: null,
    author: null,
    source: null,
    status: '1',
    viewCount: 0,
    deptIds: [],
    userIds: [],
  }
  selectedUsers.value = []
  userSearchKeyword.value = []
  userSearchResults.value = []
  activeTab.value = 'basic'
}

function handleAdd() {
  resetForm()
  isEdit.value = false
  dialogTitle.value = "添加文章"
  dialogVisible.value = true
  getTreeselect()
  getDeptTree()
}

function handleUpdate(row) {
  const articleId = row.articleId || ids.value
  resetForm()
  isEdit.value = true
  dialogTitle.value = "修改文章"
  dialogVisible.value = true
  getTreeselect()
  getDeptTree()
  getArticle(articleId).then(response => {
    form.value = response.data
    if (response.data.deptIds && Array.isArray(response.data.deptIds)) {
      form.value.deptIds = response.data.deptIds.map(id => Number(id))
    }
    loadSelectedUsers(response.data.userIds)
  })
}

function handleDelete(row) {
  const _articleIds = row.articleId || ids.value
  proxy.$modal.confirm('是否确认删除文章信息编号为"' + _articleIds + '"的数据项？').then(function () {
    return delArticle(_articleIds)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => { })
}

function handleExport() {
  proxy.download('cms/article/export', {
    ...queryParams.value
  }, `article_${new Date().getTime()}.xlsx`)
}

function submitForm() {
  proxy.$refs["articleRef"].validate(valid => {
    if (valid) {
      if (isEdit.value) {
        updateArticle(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          dialogVisible.value = false
          getList()
        })
      } else {
        addArticle(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          dialogVisible.value = false
          getList()
        })
      }
    }
  })
}

function categoryChangeHandel(a) {
  form.value.categoryName = a.categoryName
}

function handleUserSearch() {
  if (!userSearchKeyword.value) {
    userSearchResults.value = []
    return
  }
  userSearchLoading.value = true
  listUser({ name: userSearchKeyword.value }).then(response => {
    userSearchResults.value = response
    userSearchLoading.value = false
  })
}

function handleUserSelect(user) {
  if (!selectedUsers.value.find(u => u.userId === user.userId)) {
    selectedUsers.value.push(user)
    form.value.userIds = selectedUsers.value.map(u => u.userId)
  }
  userSearchKeyword.value = ''
  userSearchResults.value = []
}

function handleUserRemove(user) {
  selectedUsers.value = selectedUsers.value.filter(u => u.userId !== user.userId)
  form.value.userIds = selectedUsers.value.map(u => u.userId)
}

function loadSelectedUsers(userIds) {
  if (userIds && userIds.length > 0) {
    listUserByIds(userIds).then(response => {
      selectedUsers.value = response
    })
  }
}

function getScopeText(row) {
  const hasDept = row.deptCount > 0
  const hasUser = row.userCount > 0
  if (hasDept && hasUser) {
    return `部门${row.deptCount}个，用户${row.userCount}个`
  } else if (hasDept) {
    return `部门${row.deptCount}个`
  } else if (hasUser) {
    return `用户${row.userCount}个`
  } else {
    return '所有人可见'
  }
}

function getScopeTagType(row) {
  if (row.deptCount === 0 && row.userCount === 0) {
    return 'success'
  } else if (row.deptCount > 0 && row.userCount > 0) {
    return 'warning'
  } else {
    return 'info'
  }
}

function handleScopeShow(row) {
  if (row.deptCount === 0 && row.userCount === 0) {
    scopeRow.value = { deptNames: null, userNames: null }
    return
  }
  scopeLoading.value = true
  getArticle(row.articleId).then(response => {
    scopeRow.value = response.data
    scopeLoading.value = false
  }).catch(() => {
    scopeLoading.value = false
  })
}

function handleScopeHide() {
  scopeRow.value = { deptNames: null, userNames: null }
  scopeLoading.value = false
}

getList()
</script>

<style scoped>
.scope-loading {
  padding: 10px;
  color: #909399;
}

.scope-item {
  margin-bottom: 8px;
}

.scope-item:last-child {
  margin-bottom: 0;
}

.scope-title {
  font-weight: 500;
  color: #303133;
}

.scope-all {
  color: #67c23a;
  font-weight: 500;
}

.user-search-container {
  width: 100%;
}

.user-search-results {
  margin-top: 10px;
}

.search-result-card {
  max-height: 200px;
  overflow-y: auto;
}

.search-result-item {
  display: flex;
  justify-content: space-between;
  padding: 8px 0;
  cursor: pointer;
}

.search-result-item:hover {
  background-color: #f5f7fa;
}

.user-dept {
  color: #909399;
  font-size: 12px;
}

.selected-users {
  margin-top: 10px;
  min-height: 32px;
}

.user-tip {
  margin-top: 10px;
}
</style>
