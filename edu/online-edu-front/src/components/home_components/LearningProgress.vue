<template>
  <div class="container">
    <img src="https://www.issedu365.com/cdnpage/imagedata/product/userImg.png" alt="" />
    <div class="userinfo">
      <div class="userbox">
        <img class="head" src="https://365.issedu365.com/ouselres/dashboard/static/frontend/img/people.jpg" alt="" />
        <span style="font-size: 24px; display: inline-block; vertical-align: middle">HI,{{ username }}</span>
      </div>

      <br />
      <br />
      <span style="font-size: 16px">待完成</span>
      <span style="font-size: 16px">共{{ jobnum }}任务</span>
      <hr />
      <div class="jobbox">
        <a href="#/class">
          <div class="classbox" style="text-align: center">
            <br />
            <span style="font-size: 24px">{{ classnum }}</span>
            <br />
            <br />
            <span style="font-size: 20px">已学习课程</span>
          </div>
        </a>
        <a href="#/quiz">
          <div class="quizbox" style="text-align: center">
            <br />
            <span style="font-size: 24px">{{ quiznum }}</span>
            <br />
            <br />

            <span style="font-size: 20px">已参与评测</span>
          </div>
        </a>
        <a href="#/group" style="font-size: 22px"><div class="gruopbox" style="text-align: center">进入群组中心</div></a>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      jobnum: '3',
      classnum: '2',
      quiznum: '1'
    }
  },
  methods: {},
  computed: {},
  watch: {},
  components: {},
  props: {
    username: {
      type: String,
      default: ''
    }
  },
  created() {},
  mounted() {}
}
</script>

<style lang="less" scoped>
a {
  text-decoration: none; /* 去除默认的下划线 */
  color: #000; /* 去除默认的颜色和点击后变化的颜色 */
}
* {
  margin: 0;
  padding: 0;
}
.container {
  .head {
    width: 64px;
    height: 64px;
    display: inline-block;
    margin: 10px;
    display: inline-block;
    vertical-align: middle;
  }
  .classbox,
  .quizbox {
    display: inline-block;
    width: 110px;
    height: 110px;
    background-color: rgba(57, 114, 255, 0.1);
    margin: 15px;
  }
  .gruopbox {
    margin: 0 auto;
    width: 250px;
    height: 40px;
    background-color: rgba(245, 166, 35, 0.1);
  }
}
</style>
