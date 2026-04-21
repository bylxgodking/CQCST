import request from '@/utils/request'

// 查询专利列表
export function listZhuanli(query) {
  return request({
    url: '/cqcst/zhuanli/list',
    method: 'get',
    params: query
  })
}

// 查询专利列表
export function myListZhuanli(query) {
  return request({
    url: '/cqcst/zhuanli/mylist',
    method: 'get',
    params: query
  })
}


// 查询专利详细
export function getZhuanli(id) {
  return request({
    url: '/cqcst/zhuanli/' + id,
    method: 'get'
  })
}

// 新增专利
export function addZhuanli(data) {
  return request({
    url: '/cqcst/zhuanli',
    method: 'post',
    data: data
  })
}

// 修改专利
export function updateZhuanli(data) {
  return request({
    url: '/cqcst/zhuanli',
    method: 'put',
    data: data
  })
}

// 删除专利
export function delZhuanli(id) {
  return request({
    url: '/cqcst/zhuanli/' + id,
    method: 'delete'
  })
}


export function countByCollege(params) {
  return request({ url: '/cqcst/zhuanli/countByCollege', method: 'post', data: params })
}
export function countByDept(params) {
  return request({ url: '/cqcst/zhuanli/countByDept', method: 'post', data: params })
}
export function countByType(params) {
  return request({ url: '/cqcst/zhuanli/countByType', method: 'post',data:  params })
}
export function countByYear(params) {
  return request({ url: '/cqcst/zhuanli/countByYear', method: 'post',data:  params })
}

export function checkZhuanli(id, checkFlag) {
  return request({
    url: '/cqcst/zhuanli/check/' + id + '/' + checkFlag,
    method: 'put'
  })
}

export function checkZhuanliBatch(checkFlag, ids) {
  return request({
    url: '/cqcst/zhuanli/check/' + checkFlag,
    method: 'put',
    data: ids
  })
}