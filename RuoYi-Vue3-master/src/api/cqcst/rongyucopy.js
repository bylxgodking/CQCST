import request from '@/utils/request'

// 查询师生荣誉列表
export function listRongyucopy(query) {
  return request({
    url: '/cqcst/rongyucopy/list',
    method: 'get',
    params: query
  })
}

// 查询师生荣誉详细
export function getRongyucopy(id) {
  return request({
    url: '/cqcst/rongyucopy/' + id,
    method: 'get'
  })
}

// 新增师生荣誉
export function addRongyucopy(data) {
  return request({
    url: '/cqcst/rongyucopy',
    method: 'post',
    data: data
  })
}

// 修改师生荣誉
export function updateRongyucopy(data) {
  return request({
    url: '/cqcst/rongyucopy',
    method: 'put',
    data: data
  })
}

// 删除师生荣誉
export function delRongyucopy(id) {
  return request({
    url: '/cqcst/rongyucopy/' + id,
    method: 'delete'
  })
}
