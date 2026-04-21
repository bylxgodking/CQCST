import request from '@/utils/request'

// 查询专著列表
export function listZhuanzhu(query) {
  return request({
    url: '/cqcst/zhuanzhu/list',
    method: 'get',
    params: query
  })
}

// 查询专著详细
export function getZhuanzhu(id) {
  return request({
    url: '/cqcst/zhuanzhu/' + id,
    method: 'get'
  })
}

// 新增专著
export function addZhuanzhu(data) {
  return request({
    url: '/cqcst/zhuanzhu',
    method: 'post',
    data: data
  })
}

// 修改专著
export function updateZhuanzhu(data) {
  return request({
    url: '/cqcst/zhuanzhu',
    method: 'put',
    data: data
  })
}

// 删除专著
export function delZhuanzhu(id) {
  return request({
    url: '/cqcst/zhuanzhu/' + id,
    method: 'delete'
  })
}

export function checkZhuanzhu(id, checkFlag) {
  return request({
    url: '/cqcst/zhuanzhu/check/' + id + '/' + checkFlag,
    method: 'put'
  })
}

export function checkZhuanzhuBatch(checkFlag, ids) {
  return request({
    url: '/cqcst/zhuanzhu/check/' + checkFlag,
    method: 'put',
    data: ids
  })
}
