<template>
  <div class="container">
    <div class="left">
         <div class="logo">
             <img src="https://365.issedu365.com/ouselres/course/static/img/compress-2qer6taol0ptybe5..png"/>
         </div>
         <div class="icon">
             <img src="https://365.issedu365.com/ouselres/course/static/img/inset.png"/>
         </div>
     </div>
     <div class="right">
         <div class="left-line">
             <img  src="https://365.issedu365.com/ouselres/course/static/img/xzjh.png"/>
         </div>
         <div id="rollBox" :class = "{'box_Rolling': isRolling}" >
            <div class="login box">
                <h3>欢迎登录</h3>
                <div class="box-form">
                    <el-form  :model="loginForm" >
                        <el-form-item >
                        <el-input v-model="loginForm.username"  placeholder="请输入姓名" />
                        </el-form-item>
                        <el-form-item >
                        <el-input v-model="loginForm.password" type="password" placeholder="请输入密码" />
                        </el-form-item>

                        <el-form-item >
                            <el-button type="danger" @click="login" round block>登录</el-button>
                        </el-form-item>
                    </el-form>
                    <el-button link type="danger" @click= "changeRolling" class="form-link">还未注册?去注册</el-button>
                </div>
            </div>
            <div class="register box">
                <h3>欢迎注册</h3>
                <div class="box-form">
                    <el-form  :model="registerFrom" >
                        <el-form-item >
                        <el-input v-model="registerForm.username"  placeholder="请输入姓名" />
                        </el-form-item>
                        <el-form-item >
                        <el-input v-model="registerForm.password" type="password" placeholder="请输入密码" />
                        </el-form-item>
                        <el-form-item >
                        <el-input v-model="registerForm.repassword" type="password" placeholder="请输入确认密码" />
                        </el-form-item>
                        <el-form-item >
                            <el-checkbox v-model="registerForm.agreement"  >阅读并接受<a>用户注册与服务协议</a>及<a>隐私政策</a></el-checkbox>
                            
                        </el-form-item>
                        <el-form-item >
                            <el-button type="danger" @click="register" round block>登录</el-button>
                        </el-form-item>
                    </el-form>
                    <el-button link type="danger" @click= "changeRolling" class="form-link">返回登录</el-button>
                </div>
            </div>
        </div>
     </div>
  </div>
</template>

<script setup>
  import userApi from '@/api/public/public.js'
  import {ElMessage} from 'element-plus'
  import {ref,reactive} from 'vue'
  import Cookies from 'js-cookie'
  import {useRouter} from 'vue-router'
  const router=useRouter();
  let loginForm=reactive({
    username:"",
    password:""
   });
   let registerForm=reactive({
    username:"",
    password:"",
    repassword:"",
    agreement:false
   });
 
 let isRolling=ref(false);
  let login=()=>{
     userApi.login(loginForm).then(response=>{
      console.log(response);
      if (response.data.code === 20001) {
            ElMessage({
            message: response.data.message,
            type: 'error',
            duration: 5 * 1000
            })
      } else {
        Cookies.set('token', response.data.data.token, { expires: 1 });
        router.push("/");
      }
    })
   }
  let register=()=>{
    console.log(registerForm.password)
    console.log(registerForm.repassword)
    if(registerForm.password!=registerForm.repassword){
        ElMessage({
            message: "密码不一致",
            type: 'error',
            duration: 5 * 1000
            });
            return false;
    }
    if(!registerForm.agreement){
        ElMessage({
            message: "接受协议才能注册",
            type: 'error',
            duration: 5 * 1000
            });
            return false;
    }
    let params={username:registerForm.username,password:registerForm.password}
     userApi.register(params).then(response=>{
      console.log(response);
      if (response.data.code === 20001) {
            ElMessage({
            message: response.data.message,
            type: 'error',
            duration: 5 * 1000
            })
      } else {
        Cookies.set('token', response.data.data.token, { expires: 1 });
        ElMessage({
            message: "注册成功",
            type: 'info',
            duration: 2 * 1000
            });
        router.push("/");
      }
    })
   }
   let changeRolling=()=>{
    isRolling.value=isRolling.value==true?false:true;
   }
</script>

<style lang="less" scoped>
.container {
  background: #f4f5f7;
  background-color: #f4f5f7;
  .mainbody {
    margin: 0 auto;
    min-height: 560px;
  }
  /deep/ .el-card__body,
  /deep/ .el-main {
    padding: 0px;
  }
}
.left{
    background-color: rgba(84, 136, 246, .1);
    width:55%;
    height:100vh;
    float: left;
    padding-left:8%;
}
.logo{
    margin-top: 15px;
    margin-bottom: 30px;
}
.icon img{
    width:95%;
}
.right{
    width:45%;
    height:100%;
    float: left;
    margin-top:50px;
    padding-left:100px;
}
.left-line{
   position: absolute;
   left:48%;
   z-index:2;
   top:0;
}
.left-line img{
    height:100vh;
    width: 100%;
    
}
.box{
    z-index:999;
    position: relative;
    width:360px;
}
.box h3{
    text-align: center;
    font-size: 24px;
    margin:20px 0;
}

.box-form{
    /*设置内边距 四个值上、右、下、左 两个值 上下、左右 一个值*/
    padding:50px 15px 200px 15px;
    /*设置元素阴影，第一个值设置水平阴影位置，垂直阴影位置，模糊距离，模糊大小，设置阴影颜色，内阴影还是外阴影*/
    box-shadow: 4px 4px 20px  #ccc;
    border-radius: 12px;
}
#rollBox {
    width: 360px;
    display: flex;
    justify-content: center;
    align-items: center;
    perspective: 1000;
}
.box {
    // 元素背对时默认不可见
    backface-visibility: hidden;
    // 元素在3D空间中呈现
    transform-style: preserve-3d;
    // 两秒完成动画
    transition-duration: 0.5s;
    // 过渡效果-ease-in先慢后快
    transition-timing-function: ease-in;
    width: 360px;        
}
//背面元素默认不可见
.register{
    transform: rotateY(180deg);
    visibility: hidden;
    position: absolute;
}
.box_Rolling {
    .login {
        transform: rotateY(180deg);
        visibility: hidden;
    }
    .register {
        transform: rotateY(360deg) !important;
        visibility: visible !important;
    }
}
/deep/ .box-form input{
    height:40px;
}

/deep/  button{
    width: 100%;
    height:40px;
}
.form-link{
    text-align: right;
    display: inline;
}

</style>