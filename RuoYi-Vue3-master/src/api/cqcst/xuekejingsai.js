import request from '@/utils/request'

// 查询学科竞赛列表
export function listXuekejingsai(query) {
  return request({
    url: '/cqcst/xuekejingsai/list',
    method: 'get',
    params: query
  })
}

// 查询学科竞赛详细
export function getXuekejingsai(id) {
  return request({
    url: '/cqcst/xuekejingsai/' + id,
    method: 'get'
  })
}

// 新增学科竞赛
export function addXuekejingsai(data) {
  return request({
    url: '/cqcst/xuekejingsai',
    method: 'post',
    data: data
  })
}

// 修改学科竞赛
export function updateXuekejingsai(data) {
  return request({
    url: '/cqcst/xuekejingsai',
    method: 'put',
    data: data
  })
}

// 删除学科竞赛
export function delXuekejingsai(id) {
  return request({
    url: '/cqcst/xuekejingsai/' + id,
    method: 'delete'
  })
}

export function checkXuekejingsai(id, checkFlag) {
  return request({
    url: '/cqcst/xuekejingsai/check/' + id + '/' + checkFlag,
    method: 'put'
  })
}

export function checkXuekejingsaiBatch(checkFlag, ids) {
  return request({
    url: '/cqcst/xuekejingsai/check/' + checkFlag,
    method: 'put',
    data: ids
  })
}
