import request from '@/utils/request'

// 查询教材列表
export function listJiaocai(query) {
  return request({
    url: '/cqcst/jiaocai/list',
    method: 'get',
    params: query
  })
}

// 查询教材详细
export function getJiaocai(id) {
  return request({
    url: '/cqcst/jiaocai/' + id,
    method: 'get'
  })
}

// 新增教材
export function addJiaocai(data) {
  return request({
    url: '/cqcst/jiaocai',
    method: 'post',
    data: data
  })
}

// 修改教材
export function updateJiaocai(data) {
  return request({
    url: '/cqcst/jiaocai',
    method: 'put',
    data: data
  })
}

// 删除教材
export function delJiaocai(id) {
  return request({
    url: '/cqcst/jiaocai/' + id,
    method: 'delete'
  })
}

export function checkJiaocai(id, checkFlag) {
  return request({
    url: '/cqcst/jiaocai/check/' + id + '/' + checkFlag,
    method: 'put'
  })
}

export function checkJiaocaiBatch(checkFlag, ids) {
  return request({
    url: '/cqcst/jiaocai/check/' + checkFlag,
    method: 'put',
    data: ids
  })
}
