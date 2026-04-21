import request from '@/utils/request'

// 查询学生列表
export function listStudent(query) {
  return request({
    url: '/cqcst/student/list',
    method: 'get',
    params: query
  })
}

// 查询学生详细
export function getStudent(id) {
  return request({
    url: '/cqcst/student/' + id,
    method: 'get'
  })
}

export function getStudentByUserId(userId) {
  return request({
    url: '/cqcst/student/getInfoByUserId/' + userId,
    method: 'get'
  })
}

// 根据账号查询教师信息
export function getStudentByUsername(data) {
  return request({
    url: '/cqcst/student/getInfoByNameOrUsername/'+data,
    method: 'get'
  })
}

// 新增学生
export function addStudent(data) {
  return request({
    url: '/cqcst/student',
    method: 'post',
    data: data
  })
}

// 修改学生
export function updateStudent(data) {
  return request({
    url: '/cqcst/student',
    method: 'put',
    data: data
  })
}

// 删除学生
export function delStudent(id) {
  return request({
    url: '/cqcst/student/' + id,
    method: 'delete'
  })
}

// 按系部统计
export function getChartDataByDepartment(params) {
  return request({
    url: '/cqcst/student/chart/department',
    method: 'get',
    params
  })
}

// 按专业统计
export function getChartDataByMajor(params) {
  return request({
    url: '/cqcst/student/chart/major',
    method: 'get',
    params
  })
}

// 按年级统计
export function getChartDataByGrade(params) {
  return request({
    url: '/cqcst/student/chart/grade',
    method: 'get',
    params
  })
}
