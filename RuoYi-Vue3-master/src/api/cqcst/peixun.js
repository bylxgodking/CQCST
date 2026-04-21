import request from '@/utils/request'

// 查询培训情况列表
export function listPeixun(query) {
  return request({
    url: '/cqcst/peixun/list',
    method: 'get',
    params: query
  })
}

// 查询培训情况详细
export function getPeixun(id) {
  return request({
    url: '/cqcst/peixun/' + id,
    method: 'get'
  })
}

// 新增培训情况
export function addPeixun(data) {
  return request({
    url: '/cqcst/peixun',
    method: 'post',
    data: data
  })
}

// 修改培训情况
export function updatePeixun(data) {
  return request({
    url: '/cqcst/peixun',
    method: 'put',
    data: data
  })
}

// 删除培训情况
export function delPeixun(id) {
  return request({
    url: '/cqcst/peixun/' + id,
    method: 'delete'
  })
}

export function checkPeixun(id, checkFlag) {
  return request({
    url: '/cqcst/peixun/check/' + id + '/' + checkFlag,
    method: 'put'
  })
}

export function checkPeixunBatch(checkFlag, ids) {
  return request({
    url: '/cqcst/peixun/check/' + checkFlag,
    method: 'put',
    data: ids
  })
}
