import request from '@/utils/request'

// 查询教改项目列表
export function listJiaogai(query) {
  return request({
    url: '/cqcst/jiaogai/list',
    method: 'get',
    params: query
  })
}

// 查询教改项目详细
export function getJiaogai(id) {
  return request({
    url: '/cqcst/jiaogai/' + id,
    method: 'get'
  })
}

// 新增教改项目
export function addJiaogai(data) {
  return request({
    url: '/cqcst/jiaogai',
    method: 'post',
    data: data
  })
}

// 修改教改项目
export function updateJiaogai(data) {
  return request({
    url: '/cqcst/jiaogai',
    method: 'put',
    data: data
  })
}

// 删除教改项目
export function delJiaogai(id) {
  return request({
    url: '/cqcst/jiaogai/' + id,
    method: 'delete'
  })
}

export function getJiaogaiJibie(params) {
  return request({ url: '/cqcst/jiaogai/chart/jibie', method: 'get', params })
}
export function getJiaogaiZhuangtai(params) {
  return request({ url: '/cqcst/jiaogai/chart/zhuangtai', method: 'get', params })
}
export function getJiaogaiDept(params) {
  return request({ url: '/cqcst/jiaogai/chart/dept', method: 'get', params })
}
export function getJiaogaiLixiangTime(params) {
  return request({ url: '/cqcst/jiaogai/chart/lixiangTime', method: 'get', params })
}

export function checkJiaogai(id, checkFlag) {
  return request({
    url: '/cqcst/jiaogai/check/' + id + '/' + checkFlag,
    method: 'put'
  })
}

export function checkJiaogaiBatch(checkFlag, ids) {
  return request({
    url: '/cqcst/jiaogai/check/' + checkFlag,
    method: 'put',
    data: ids
  })
}