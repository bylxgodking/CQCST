import request from '@/utils/request'

// 查询科研项目列表
export function listKeyan(query) {
  return request({
    url: '/cqcst/keyan/list',
    method: 'get',
    params: query
  })
}

// 查询科研项目详细
export function getKeyan(id) {
  return request({
    url: '/cqcst/keyan/' + id,
    method: 'get'
  })
}

// 新增科研项目
export function addKeyan(data) {
  return request({
    url: '/cqcst/keyan',
    method: 'post',
    data: data
  })
}

// 修改科研项目
export function updateKeyan(data) {
  return request({
    url: '/cqcst/keyan',
    method: 'put',
    data: data
  })
}

// 删除科研项目
export function delKeyan(id) {
  return request({
    url: '/cqcst/keyan/' + id,
    method: 'delete'
  })
}

export function getKeyanLevel(params) {
  return request({ url: '/cqcst/keyan/chart/level', method: 'get', params })
}
export function getKeyanStatus(params) {
  return request({ url: '/cqcst/keyan/chart/status', method: 'get', params })
}
export function getKeyanDept(params) {
  return request({ url: '/cqcst/keyan/chart/dept', method: 'get', params })
}

export function getKeyanYear(params) {
  return request({ url: '/cqcst/keyan/chart/year', method: 'get', params })
}

export function checkKeyan(id, checkFlag) {
  return request({
    url: '/cqcst/keyan/check/' + id + '/' + checkFlag,
    method: 'put'
  })
}

export function checkKeyanBatch(checkFlag, ids) {
  return request({
    url: '/cqcst/keyan/check/' + checkFlag,
    method: 'put',
    data: ids
  })
}