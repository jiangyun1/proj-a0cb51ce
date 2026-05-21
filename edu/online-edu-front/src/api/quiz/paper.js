import request from "@/utils/request";

export default{
  getQuestionList(id, type) {
    return request({
      url: `/quiz/user-exam/getQuestionList/${id}/${type}`,
      method: 'get'
    })
  },
  submitAns(id,message){
    return request({
      url: `/quiz/user-exam/submit/${id}`,
      method: 'post',
      data:message
    })
  },
  confirmPaper(id){
    return request({
      url: `/quiz/user-exam/confirm/${id}`,
      method: 'get',
    })
  },
  getCardList(current,size){
    return request({
      url: `/quiz/exam/retrieve/${current}/${size}`,
      method: 'post',
      data:{query:{}}
    })
  },
  getQuizDetail(id){
    return request({
      url: `/quiz/exam/${id}`,
      method: 'get',
    })
  },
 
  getQuizQnum(id){
    return request({
      url: `/quiz/exam/getQuestionCount/${id}`,
      method: 'get',
    })
  },
  startQuiz(id){
    return request({
      url: `/quiz/user-exam/start/${id}`,
      method: 'get',
    })
  }
}