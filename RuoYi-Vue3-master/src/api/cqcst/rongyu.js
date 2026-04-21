import request from '@/utils/request'

// 查询师生荣誉列表
export function listRongyu(query) {
  return request({
    url: '/cqcst/rongyu/list',
    method: 'get',
    params: query
  })
}

// 查询师生荣誉详细
export function getRongyu(id) {
  return request({
    url: '/cqcst/rongyu/' + id,
    method: 'get'
  })
}

// 新增师生荣誉
export function addRongyu(data) {
  return request({
    url: '/cqcst/rongyu',
    method: 'post',
    data: data
  })
}

// 修改师生荣誉
export function updateRongyu(data) {
  return request({
    url: '/cqcst/rongyu',
    method: 'put',
    data: data
  })
}

// 删除师生荣誉
export function delRongyu(id) {
  return request({
    url: '/cqcst/rongyu/' + id,
    method: 'delete'
  })
}


export function countByLeixing(params) {
  return request({ url: '/cqcst/rongyu/chart/leixing', method: 'get', params })
}
export function countByJibie(params) {
  return request({ url: '/cqcst/rongyu/chart/jibie', method: 'get', params })
}
export function countByDepartment(params) {
  return request({ url: '/cqcst/rongyu/chart/department', method: 'get', params })
}
export function countByYear(params) {
  return request({ url: '/cqcst/rongyu/chart/year', method: 'get', params })
}

export function checkRongyu(id, checkFlag) {
  return request({
    url: '/cqcst/rongyu/check/' + id + '/' + checkFlag,
    method: 'put'
  })
}

export function checkRongyuBatch(checkFlag, ids) {
  return request({
    url: '/cqcst/rongyu/check/' + checkFlag,
    method: 'put',
    data: ids
  })
}