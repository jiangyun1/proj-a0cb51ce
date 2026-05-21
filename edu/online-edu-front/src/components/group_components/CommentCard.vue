<template>
  <div class="container">
    <div style="margin: 0 auto">
      <div class="block" style="margin: 10px; display: inline-block; vertical-align: middle"><el-avatar :size="30" :src="circleUrl"></el-avatar></div>
      <span style="display: inline-block; vertical-align: middle; width: 100px">{{ this.username }}</span>
      <div style="vertical-align: middle; margin: 10px">
        <el-row :gutter="20">
          <el-col :span="20"
            ><span style="display: inline-blockvertical-align: middle;width: 300px;">{{ this.comment }}</span></el-col
          >
          <el-col :span="4" style="text-align: right">
            <img src="https://365.issedu365.com/ouselres/course/static/img/thumb-up-grey.png" alt="" style="display: inline-block; vertical-align: middle" />
            <span style="display: inline-block; vertical-align: middle">{{ this.commentlikes }}</span></el-col
          >
        </el-row>
      </div>
      <el-divider style="margin: 4px" />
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
    comment: {
      type: String,
      default: 'sadjadnk'
    },
    username: {
      type: String,
      default: '123123'
    },
    commentlikes: {
      type: Number,
      default: 123123
    }
  },
  created() {},
  mounted() {}
}
</script>

<style lang="less" scoped>
.container {
}
</style>