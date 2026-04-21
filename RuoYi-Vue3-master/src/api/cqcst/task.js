import request from '@/utils/request'

// 查询任务列表
export function getTaskList(query) {
  return request({
    url: '/cqcst/task/list',
    method: 'get',
    params: query
  })
}

// 获取任务详细信息
export function getTask(taskId) {
  return request({
    url: `/cqcst/task/${taskId}`,
    method: 'get'
  })
}

// 新增任务
export function addTask(data) {
  return request({
    url: '/cqcst/task',
    method: 'post',
    data: data
  })
}

// 修改任务
export function updateTask(data) {
  return request({
    url: '/cqcst/task',
    method: 'put',
    data: data
  })
}

// 删除任务
export function deleteTask(taskIds) {
  return request({
    url: `/cqcst/task/${taskIds}`,
    method: 'delete'
  })
}

// 导出任务
export function exportTask(query) {
  return request({
    url: '/cqcst/task/export',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}

// 更新任务状态
export function updateTaskStatus(data) {
  return request({
    url: '/cqcst/task/status',
    method: 'put',
    data: data
  })
}

// 提交任务
export function submitTask(data) {
  return request({
    url: '/cqcst/task/submit',
    method: 'post',
    data: data
  })
}

// 查询任务提交
export function getTaskSubmission(taskId) {
  return request({
    url: `/cqcst/task/submission?taskId=${taskId}`,
    method: 'get'
  })
}

// 查询任务状态历史
export function getTaskStatusHistory(taskId) {
  return request({
    url: `/cqcst/task/history/${taskId}`,
    method: 'get'
  })
}

// 下载附件
export function downloadAttachment(attachmentId) {
  return request({
    url: `/cqcst/task/attachment/${attachmentId}`,
    method: 'get',
    responseType: 'blob'
  })
}

// 获取部门树
export function getDeptTree() {
  return request({
    url: '/system/dept/tree',
    method: 'get'
  })
}

// 获取用户列表
export function getUsers(query) {
  return request({
    url: '/system/user/list',
    method: 'get',
    params: { keyword: query }
  })
}
