import request from "@/utils/request";


export default{
  login(message) {
    return request({
      url: `/user/login`,
      method: 'post',
      data:message
    })
  },
  register(message) {
    return request({
      url: `/user/register`,
      method: 'post',
      data:message
    })
  },
  getUserInfo(token){
    return request({
      url: `/user/info?token=${token}`,
      method: 'get',
    })
  }


}