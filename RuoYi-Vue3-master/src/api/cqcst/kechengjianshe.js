import request from '@/utils/request'

// 查询课程建设列表
export function listKechengjianshe(query) {
  return request({
    url: '/cqcst/kechengjianshe/list',
    method: 'get',
    params: query
  })
}

// 查询课程建设详细
export function getKechengjianshe(id) {
  return request({
    url: '/cqcst/kechengjianshe/' + id,
    method: 'get'
  })
}

// 新增课程建设
export function addKechengjianshe(data) {
  return request({
    url: '/cqcst/kechengjianshe',
    method: 'post',
    data: data
  })
}

// 修改课程建设
export function updateKechengjianshe(data) {
  return request({
    url: '/cqcst/kechengjianshe',
    method: 'put',
    data: data
  })
}

// 删除课程建设
export function delKechengjianshe(id) {
  return request({
    url: '/cqcst/kechengjianshe/' + id,
    method: 'delete'
  })
}


export function getKechengJibie(params) {
  return request({ url: '/cqcst/kechengjianshe/chart/jibie', method: 'get', params })
}

export function getKechengLeixing(params) {
  return request({ url: '/cqcst/kechengjianshe/chart/leixing', method: 'get', params })
}

export function getKechengZhuangtai(params) {
  return request({ url: '/cqcst/kechengjianshe/chart/zhuangtai', method: 'get', params })
}

export function getKechengYear(params) {
  return request({ url: '/cqcst/kechengjianshe/chart/year', method: 'get', params })
}

export function checkKechengjianshe(id, checkFlag) {
  return request({
    url: '/cqcst/kechengjianshe/check/' + id + '/' + checkFlag,
    method: 'put'
  })
}

export function checkKechengjiansheBatch(checkFlag, ids) {
  return request({
    url: '/cqcst/kechengjianshe/check/' + checkFlag,
    method: 'put',
    data: ids
  })
}