import request from '@/utils/request'

// 查询教师信息列表
export function listTeacher(query) {
  return request({
    url: '/cqcst/teacher/list',
    method: 'get',
    params: query
  })
}

// 查询教师信息详细
export function getTeacher(id) {
  return request({
    url: '/cqcst/teacher/' + id,
    method: 'get'
  })
}

export function getTeacherByUserId(userId) {
  return request({
    url: '/cqcst/teacher/getInfoByUserId/' + userId,
    method: 'get'
  })
}


// 根据账号查询教师信息
export function getTeacherByUsername(data) {
  return request({
    url: '/cqcst/teacher/getInfoByNameOrUsername/'+data,
    method: 'get'
  })
}

// 新增教师信息
export function addTeacher(data) {
  return request({
    url: '/cqcst/teacher',
    method: 'post',
    data: data
  })
}

// 修改教师信息
export function updateTeacher(data) {
  return request({
    url: '/cqcst/teacher',
    method: 'put',
    data: data
  })
}

// 删除教师信息
export function delTeacher(id) {
  return request({
    url: '/cqcst/teacher/' + id,
    method: 'delete'
  })
}

// 按职称统计
export function getChartDataByTitle(params) {
  return request({
    url: '/cqcst/teacher/chart/title',
    method: 'get',
    params
  })
}

// 按学历统计
export function getChartDataByDegree(params) {
  return request({
    url: '/cqcst/teacher/chart/degree',
    method: 'get',
    params
  })
}

// 按双师型统计
export function getChartDataByEngineer(params) {
  return request({
    url: '/cqcst/teacher/chart/engineer',
    method: 'get',
    params
  })
}

// 按入职年限统计
export function getChartDataByEntryYear(params) {
  return request({
    url: '/cqcst/teacher/chart/entryYear',
    method: 'get',
    params
  })
}