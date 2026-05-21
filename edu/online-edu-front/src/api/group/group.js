import request from "@/utils/request";

export default{
  getGroupList(count) {
    return request({
      url: `/group/info/getSomeGroupCard/${count}`,
      method: 'get'
    })
  },
  getGroupListbyLabel(count,label) {
    return request({
      url: `/group/info/getSomeGroupCard/${count}/${label}`,
      method: 'get'
    })
  },
  getGroupInfo(id){
    return request({
      url: `/group/info/groupInfo/${id}`,
      method: 'get'
    })
  },
  getTopicList(id,count){
    return request({
      url: `/group/forum/getHotGroupForum/${id}/${count}`,
      method: 'post'
    })
  },
  getRankList(id,count){
    return request({
      url: `/group/member/getStudyTimeRank/${id}/${count}`,
      method: 'get'
    })  
  },
  getPlanList(id){
    return request({
      url: `/group/plan/allGroupPlan?id=${id}`,
      method: 'post'
    })  
  },
  applyJoin(message){
    return request({
      url: `/group/apply/applyJoin`,
      method: 'post',
      data:message
    })  
  },
  addForum(message){
    return request({
      url: `/group/forum/addForum`,
      method: 'post',
      data:message
    })  
  },
  
  addComment(message){
    return request({
      url: `/group/comment/sendCommentRequest`,
      method: 'post',
      data:message
    })  
  }
}