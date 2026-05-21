<template>
  <div class="container" style="display: inline-block; margin: 10px">
    <div class="wrap" @click="gotoGroupDetail">
      <img id="avator" :src="testUrl" alt="" />
      <div class="right">
        <div class="title">
          <span>{{ title }}</span>
        </div>
        <div class="bottom">
          <div class="leftNumber">
            <img class="groupPeopleIcon" :src="groupPeopleIcon" alt="" />
            <span>{{ groupPeopleNumber }}</span>
          </div>
          <div class="rightAdd">
            <el-link type="primary">+加入群组</el-link>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'group-card',
  data() {
    return {
      groupPeopleIcon: require('./assets/group-user-icon.png')
    }
  },
  methods: {
    gotoGroupDetail() {
      // this.$router.push({ path: `/group/${this.groupId}` })
      let routeData = this.$router.resolve({ path: `/group/${this.groupId}` })
      window.open(routeData.href, '_blank')
    }
  },
  computed: {},
  watch: {},
  components: {},
  props: {
    groupId: {
      type: String,
      default: ''
    },
    testUrl: {
      type: String,
      default: 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'
    },
    title: {
      type: String,
      default: '群组名'
    },
    groupPeopleNumber: {
      type: String,
      default: '123'
    }
  },
  created() {},
  mounted() {}
}
</script>

<style lang="less" scoped>
.container {
  width: 312px;
  background-color: white;
}
* {
  box-sizing: border-box;
}
.wrap {
  font-size: 15px;
  width: 100%;
  height: 80px;
  margin: 10px;
  padding: 10px;
  overflow: hidden;
}
.wrap:hover {
  cursor: pointer;
}
#avator {
  width: 60px;
  height: 60px;
  float: left;
  vertical-align: top;
}
.right {
  float: left;
  width: calc(100% - 70px);
  height: 100%;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.title {
  margin: 0 0 0 10px;
}
.leftNumber {
  color: rgba(0, 0, 0, 0.529);
  margin: 0 0 0 10px;
  display: inline-block;
}
.rightAdd {
  color: #409eff;
  display: inline-block;
}
.bottom {
  display: flex;
  justify-content: space-between;
}

.groupPeopleIcon {
  vertical-align: bottom;
  width: 21px;
  height: 21px;
}
</style>