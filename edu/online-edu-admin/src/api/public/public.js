import request from "@/utils/request";


export default{
  login(message) {
    return request({
      url: `/login`,
      method: 'post',
      data:message
    })
  },
 
  getAdminInfo(token){
    return request({
      url: `/info`,
      method: 'get',
      params:{
        token:token
      }
    })
  },
  logout(token){
    return request({
      url: `/logout`,
      method: 'get',
      params:{
        token:token
      }
    })
  }

}