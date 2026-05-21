<template>
  <div class="container">
    <div style="margin: 0 auto">
      <el-divider style="margin: 5px" />
      <div class="block" style="margin: 10px; display: inline-block; vertical-align: middle"><el-avatar :size="50" :src="circleUrl"></el-avatar></div>
      <span style="display: inline-block; vertical-align: middle; width: 100px">{{ this.userId }}</span>
      <div style="display: inline-block; vertical-align: middle; margin-left: 210px; text-align: right">
        <span>学习时间：{{ this.studyTime }}小时</span>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      circleUrl: 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'
    }
  },
  methods: {},
  computed: {},
  watch: {},
  components: {},
  props: {
    userId: {
      type: String,
      default: 'XXX'
    },
    studyTime: {
      type: Number,
      default: 123
    }
  },
  created() {},
  mounted() {}
}
</script>

<style lang="less" scoped>
.container {
  .el-divider--horizontal {
    margin: 5px;
  }
}
</style>