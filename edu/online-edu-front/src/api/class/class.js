import request from "@/utils/request";

export default{
  getClassList() {
    return request({
      url: `/course?simple=false`,
      method: 'get'
    })
  },
  getClassDetail(id){
    return request({
      url: `/course/${id}?simple=false`,
      method: 'get'
    })
  },
  
  getLesInfo(id){
    return request({
      url: `/lesson/${id}`,
      method: 'get'
    })
  },
  getClassListbyCount(count){
    return request({
      url: `/course?simple=false&limit=${count}`,
      method: 'get'
    })
  }
}