import request from "@/utils/request";

export function listUser(query) {
  return request({
    url: "/cqcst/user/list",
    method: "get",
    params: query
  });
}

export function listUserByIds(userIds) {
  return request({
    url: "/cqcst/user/listByIds",
    method: "get",
    params: { userIds: userIds.join(',') }
  });
}