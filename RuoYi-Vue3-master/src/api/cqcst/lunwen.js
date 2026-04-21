import request from '@/utils/request'

// 查询论文列表
export function listLunwen(query) {
  return request({
    url: '/cqcst/lunwen/list',
    method: 'get',
    params: query
  })
}

// 查询论文详细
export function getLunwen(id) {
  return request({
    url: '/cqcst/lunwen/' + id,
    method: 'get'
  })
}

// 新增论文
export function addLunwen(data) {
  return request({
    url: '/cqcst/lunwen',
    method: 'post',
    data: data
  })
}

// 修改论文
export function updateLunwen(data) {
  return request({
    url: '/cqcst/lunwen',
    method: 'put',
    data: data
  })
}

// 删除论文
export function delLunwen(id) {
  return request({
    url: '/cqcst/lunwen/' + id,
    method: 'delete'
  })
}




export function countByFangxiang(params) {
  return request({ url: '/cqcst/lunwen/chart/fangxiang', method: 'get', params })
}
export function countByDengji(params) {
  return request({ url: '/cqcst/lunwen/chart/dengji', method: 'get', params })
}
export function countByDepartment(params) {
  return request({ url: '/cqcst/lunwen/chart/department', method: 'get', params })
}
export function countByMonth(params) {
  return request({ url: '/cqcst/lunwen/chart/month', method: 'get', params })
}

export function checkLunwen(id, checkFlag) {
  return request({
    url: '/cqcst/lunwen/check/' + id + '/' + checkFlag,
    method: 'put'
  })
}

export function checkLunwenBatch(checkFlag, ids) {
  return request({
    url: '/cqcst/lunwen/check/' + checkFlag,
    method: 'put',
    data: ids
  })
}