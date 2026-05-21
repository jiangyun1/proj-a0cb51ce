<template>
  <div class="container">
    <div style="background: url('https://www.issedu365.com/cdnpage/imagedata/product/beijing.jpg')">
      <el-container>
        <el-header>
          <Navbar></Navbar>
        </el-header>
        <el-main>
          <keep-alive>
            <router-view ></router-view>
          </keep-alive>
        </el-main>
        <el-footer>
          <Footer></Footer>
        </el-footer>
      </el-container>
    </div>
  </div>
</template>

<script setup>
import Navbar from '../components/public_components/Navbar.vue'
import Footer from '../components/public_components/Footer.vue'
</script>

<style lang="less" scoped>
* {
  margin: 0px;
  padding: 0px;
}
.container {
  /deep/ .el-header {
    padding: 0px;
  }
  .el-footer {
    padding: 0px;
  }
  .el-main {
    padding: 0px;
  }
}
</style>