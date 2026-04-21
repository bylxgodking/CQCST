<template>
  <div class="app-container">
    <div class="card-container">
      <el-card shadow="hover">
        <template #header>
          <div class="card-header">
            <span>{{ isEdit ? '修改文章' : '添加文章' }}</span>
          </div>
        </template>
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
              <editor v-model="form.content" :min-height="192" />
            </el-form-item>
            <el-form-item label="文章摘要" prop="summary">
              <el-input v-model="form.summary" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="封面图片" prop="coverImg">
              <image-upload v-model="form.coverImg" :width="100" :height="100" />
            </el-form-item>
          </el-tab-pane>
          <el-tab-pane label="可见范围" name="permission">
            <el-alert
              title="提示：部门和用户同时设置时，满足任一条件即可查看；两者均不设置时，所有人可见"
              type="warning"
              :closable="false"
              show-icon
              style="margin-bottom: 20px; padding: 12px 16px; font-weight: 500;"
            />

            <el-form-item label="可见部门" prop="deptIds">
              <el-tree-select
                v-model="form.deptIds"
                :data="deptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' }"
                value-key="id"
                placeholder="请选择可见部门（不选则所有人可见）"
                multiple
                check-strictly
                clearable
                default-expand-all
                style="width: 100%"
              />
            </el-form-item>
            <el-form-item label="可见用户" prop="userIds">
              
              <div class="user-search-container">
                <el-input
                  v-model="userSearchKeyword"
                  placeholder="输入姓名搜索用户"
                  clearable
                  @input="handleUserSearch"
                  style="width: 200px; margin-right: 10px;"
                >
                  <template #suffix>
                    <el-icon v-if="userSearchLoading" class="el-input__icon is-loading"><Loading /></el-icon>
                  </template>
                </el-input>
                <el-button type="primary" @click="handleUserSearch" :loading="userSearchLoading">搜索</el-button>
                <div v-if="userSearchResults.length > 0" class="user-search-results">
                  <el-card shadow="hover" class="search-result-card">
                    <div
                      v-for="user in userSearchResults"
                      :key="user.userId"
                      @click="handleUserSelect(user)"
                      class="search-result-item"
                    >
                      <span>{{ user.name }}</span>
                      <span class="user-dept">{{ user.deptNames || '' }}</span>
                    </div>
                  </el-card>
                </div>
                <div v-if="selectedUsers.length > 0" class="selected-users">
                  <el-tag
                    v-for="user in selectedUsers"
                    :key="user.userId"
                    closable
                    @close="handleUserRemove(user)"
                    style="margin-right: 8px; margin-bottom: 8px;"
                  >
                    {{ user.name }}
                  </el-tag>
                </div>
                <div v-if="selectedUsers.length === 0 && !userSearchKeyword" class="user-tip">
                  <span style="color: #909399; font-size: 12px;">暂未选择可见用户，不设置则所有人可见</span>
                </div>
              </div>
            </el-form-item>
{{ form.deptIds }}{{ form.userIds }}
          </el-tab-pane>
        </el-tabs>
          <div class="form-actions">
            <el-button type="primary" @click="submitForm">提交</el-button>
            <el-button @click="goBack">返回</el-button>
          </div>
        </el-form>
      </el-card>
    </div>
  </div>
</template>

<script setup name="ArticleForm">
import { ref, reactive, toRefs, computed, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { getArticle, addArticle, updateArticle } from "@/api/cms/article"
import { listCategory } from "@/api/cms/category"
import { listDeptTree } from "@/api/system/dept"
import { listUser, listUserByIds } from "@/api/cqcst/user"

const router = useRouter()
const route = useRoute()
const { proxy } = getCurrentInstance()

const categoryOptions = ref([])
const deptOptions = ref([])
const activeTab = ref('basic')
const userSearchKeyword = ref('')
const userSearchResults = ref([])
const userSearchLoading = ref(false)
const selectedUsers = ref([])

const isEdit = computed(() => {
  return route.params.articleId != null
})

const data = reactive({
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

const { form, rules } = toRefs(data)

/** 查询文章分类下拉树结构 */
function getTreeselect() {
  listCategory().then(response => {
    categoryOptions.value = proxy.handleTree(response.data, "categoryId", "parentId")
  })
}

/** 查询部门下拉树结构 */
function getDeptTree() {
  listDeptTree().then(response => {
    deptOptions.value = response.data
  })
}

/** 查询用户列表 */
function getUserList() {
  listUser({ pageNum: 1, pageSize: 10000 }).then(response => {
    userOptions.value = response.rows
  })
}

/** 获取文章详情 */
function getArticleInfo() {
  if (isEdit.value) {
    const articleId = route.params.articleId
    getArticle(articleId).then(response => {
      form.value = response.data
      loadSelectedUsers(response.data.userIds)
    })
  }
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["articleRef"].validate(valid => {
    if (valid) {
      if (isEdit.value) {
        updateArticle(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          router.push('/cms/article')
        })
      } else {
        addArticle(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          router.push('/cms/article')
        })
      }
    }
  })
}

/** 返回按钮 */
function goBack() {
  router.push('/cms/article')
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

onMounted(() => {
  getTreeselect()
  getDeptTree()
  getArticleInfo()
})
</script>

<style scoped>
.card-container {
  width: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.form-actions {
  margin-top: 20px;
  display: flex;
  justify-content: center;
  gap: 20px;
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