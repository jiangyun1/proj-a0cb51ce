<template>
  <div class="container">
    <div class="wrap">
      <div class="mainbody">
        <div class="leftside">
          <div class="banner">
            <Carousel></Carousel>
          </div>
          <div class="classbody" style="padding: 0px">
            <span style="font-size: 32px; margin: 20px; display: inline-block">推荐课程</span>
            <div style="display: inline-block; margin-left: 150px; vertical-align: middle">
            </div>
            <br />
            <br />
            <el-divider></el-divider>
            <br />
            <div style="margin-left: 26px">
              <ClassCard v-for="card in classList" :key="card.id" :title="card.name" :dep="card.summary" :id="card.id" :imgurl="card.logo"></ClassCard>
            </div>
          </div>
          <div class="quizbody">
            <span style="font-size: 32px; margin: 20px; display: inline-block">推荐评测</span>
            <div style="display: inline-block; margin-left: 150px; vertical-align: middle">
              
            </div>
            <br />
            <br />
            <el-divider></el-divider>
            <br />
            <div style="margin-left: 26px">
              <VideoCard v-for="card in cardList" :key="card.id" :title="card.description" :imgurl="card.photo" :id="card.id"></VideoCard>
            </div>
          </div>
          <div class="groupbody">
            <span style="font-size: 32px; padding: 20px; display: inline-block">推荐群组 </span>
            <div style="display: inline-block; margin-left: 150px; vertical-align: middle">
              <el-radio-group v-model="radio3">
                <el-radio-button label="全部"></el-radio-button>
                <el-radio-button label="java"></el-radio-button>
                <el-radio-button label="python"></el-radio-button>
                <el-radio-button label="软件测试"></el-radio-button>
                <el-link type="primary" style="margin-left: 30px; vertical-align: middle" href="#/group">查看全部</el-link>
              </el-radio-group>
            </div>
            <br />
            <br />
            <el-divider></el-divider>
            <br />
            <GroupCard v-for="(card, index) in grouplist" :key="card.groupId" :avatorUrl="card.avatar" :title="card.name" :groupPeopleNumber="card.memberCount" :groupId="card.groupId">
            
            </GroupCard>
          </div>
        </div>
        <div class="rightside">
          <div class="userinfo">
            <div v-if="!isLogin">
              <img src="https://www.issedu365.com/cdnpage/imagedata/product/userImg.png" alt="" />
              <a href="login">
                <div style="text-align: center; font-size: 20px">请登录查看学习进度</div>
                <img src="https://365.issedu365.com/ouselres/course/static/img/image-sign.png" 
                alt="" style="width: 100%" />
              </a>
            </div>
            <LearningProgress v-if="isLogin" :username="userInfo.username"></LearningProgress>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import VideoCard from '../components/public_components/VideoCard.vue'
import Carousel from '../components/home_components/Carousel.vue'
import LearningProgress from '@/components/home_components/LearningProgress.vue'
import GroupCard from '@/components/group_components/GroupCard_homeversion.vue'
import ClassCard from '../components/class_components/ClassCard.vue'
import {getToken} from '@/utils/auth.js'
import {ref,reactive,onMounted} from 'vue'
import userApi from '@/api/public/public.js'
let token=getToken();

let isLogin=token!=null?true:false;

let userInfo=ref({});

onMounted(()=>{
  if(token!=null&&token!=""){
    userApi.getUserInfo(token).then(response=>{
       console.log(response);
       userInfo.value=response.data.data;
    })
  }
})

</script>

<style lang="less" scoped>
* {
  margin: 0px;
  padding: 0px;
}
a {
  text-decoration: none;
  color: black;
}

.container {
  .wrap {
    display: flex;
    justify-content: center;
  }
  .mainbody {
    margin: 20px;
    display: flex;
    width: 1100px;
  }
  .rightside {
    width: 280px;

    .userinfo {
      width: 100%;
      height: 580px;
      background-color: #f4f5f7;
    }
  }
  .leftside {
    width: 800px;
    margin-right: auto;

    .banner {
      width: 100%;
      height: 260px;
    }
    .classbody {
      width: 100%;
      height: 680px;
      background-color: #f4f5f7;
      margin-top: 20px;
    }
    .quizbody {
      width: 100%;
      height: 680px;
      background-color: #f4f5f7;
      margin-top: 20px;
    }
    .groupbody {
      width: 100%;
      height: 400px;
      background-color: #f4f5f7;
      margin-top: 20px;
    }
  }
}
</style>