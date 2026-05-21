<template>
  <div class="container">
    <div class="navbar" style="display: flex; text-align: center">
      <a href="#/home"><img class="logo" :src="src" style="padding-top: 10px" /></a>
      <el-menu :default-active="$route.path" class="el-menu-demo" mode="horizontal" router>
        <el-menu-item index="/home" route="/home">首页</el-menu-item>
        <el-menu-item index="/class" route="/class">课程</el-menu-item>
        <el-menu-item index="/quiz" route="/quiz">评测</el-menu-item>
        <el-menu-item index="/group" route="/group">群组</el-menu-item>
      </el-menu>
      <div class="userbox" style="margin-left: auto; vertical-align: middle; margin-top: 10px; margin-right: 50px">
        <el-input v-model="input" placeholder="请输入内容"></el-input>
        <i class="el-icon-search" @click="search"></i>
        <a class="message" href="#/messagecenter"><i class="el-icon-chat-line-round"></i></a>
        <a class="user" :href="url"><i class="el-icon-user"></i></a>
      </div>
    </div>
  </div>
</template>

<script setup>

</script>

<style lang="less" scoped>
a {
  text-decoration: none;
}
.container {
  width: 100%;
  position: fixed;
  background-color: #fff;
  z-index: 50;
  min-width: 1100px;
  .navbar {
    background-color: #fff;
  }
  .logo {
    display: inline-block;
    height: 50px;
    margin-left: 30px;
    vertical-align: middle;
  }
  .el-menu-demo {
    display: inline-block;
    vertical-align: middle;
  }
  /deep/ .el-input {
    display: inline-block;
    width: 300px;
    vertical-align: middle;
  }
  .el-icon-search:hover {
    cursor: pointer;
  }
  /deep/ .el-icon-search,
  .el-icon-chat-line-round,
  .el-icon-user {
    font-size: 24px;
    display: inline-block;
    vertical-align: middle;
    color: #000;
  }
  .message {
    margin-left: 50px;
    display: inline-block;
  }
  .user {
    margin-left: 30px;
    display: inline-block;
  }
}
</style>
