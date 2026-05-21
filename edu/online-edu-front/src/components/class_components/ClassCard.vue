<template>
  <div class="container" @click="jump">
    <a :href="jumpurl">
      <el-card class="cardbox" shadow="hover" body-style="min-height:221.44">
        <div class="courseImg">
          <!---->
          <img :src="imgurl" onerror="this.src=&#39; this.onerror=null;" class="publicCourseImg" />
          <div class="couseClass"></div>
          <div class="courseContent"></div>
        </div>
        <div class="briefInfo">
          <div class="briefTxt">
            <span style="font-size: 20px">{{ this.title }}</span>
          </div>
          <div class="course-study-container">
            <span style="margin-right: 10px; margin-bottom: 10px">{{ num1 }}人学习</span> <span></span>
          </div>

          <div class="contentTxt">{{ num2 }}分</div>

          <div class="regionname" style="height: 14px">{{ dep }}</div>
        </div>
      </el-card>
    </a>
  </div>
</template>

<script>
export default {
  data() {
    return {
      num1: 1,
      num2: 2
    }
  },
  methods: {
    jump() {
      let routeData = this.$router.resolve({ path: `/class/${this.id}` })
      window.open(routeData.href, '_blank')
    },
    randomNum(maxNum, minNum, decimalNum) {
      var max = 0,
        min = 0
      minNum <= maxNum ? ((min = minNum), (max = maxNum)) : ((min = maxNum), (max = minNum))
      switch (arguments.length) {
        case 1:
          return Math.floor(Math.random() * (max + 1))
        case 2:
          return Math.floor(Math.random() * (max - min + 1) + min)
        case 3:
          return (Math.random() * (max - min) + min).toFixed(decimalNum)
        default:
          return Math.random()
      }
    }
  },
  watch: {},
  components: {},
  props: {
    id: {
      type: String,
      default: ''
    },
    jumpurl: {
      type: String,
      default: 'javascript:void(0)'
    },
    imgurl: {
      type: String,
      default: 'https://media.issedu365.com/media/midocument/examineadmin/20220607/logo/yhyfk8bhs02hjwvlhmd4r5gcsn7oteg4/compress-jeqh1rmmdu4hhwe7..png'
    },
    title: {
      type: String,
      default: 'title'
    },
    studynum: {
      type: Number,
      default: 120
    },
    dep: {
      type: String,
      default: '几何冲刺工作室'
    },
    score: {
      type: Number,
      default: 8.0
    }
  },
  created() {
    this.num1 = this.randomNum(10, 200)
    this.num2 = this.randomNum(8, 10, 1)
  },
  mounted() {}
}
</script>

<style lang="less" scoped>
.container {
  display: inline-block;
  // border: 1px solid #ccc;
  margin-left: 25px;
  margin-right: 25px;
  margin-top: 10px;
  margin-bottom: 15px;
  a {
    text-decoration: none;
    color: #000;
  }
  // .cardbox:hover {
  //   box-shadow: 4px 4px 4px 5px rgba(0, 0, 0, 0.3);
  //   transition: 0.8s;
  // }
  width: 200px;
  height: 250px;
  border-radius: 4px;

  .publicCourseImg {
    width: 198px;
    height: 110px;
    border-radius: 4px;
  }
  .likeimg {
    display: inline-block;
  }
  .course-study-container,
  .briefTxt {
    text-align: center;
    span {
      font-size: 14px;
    }
  }
  .contentTxt,
  .regionname {
    font-size: 14px;
    text-align: center;
    margin-bottom: 10px;
  }
  /deep/.el-card__body,
  .el-main {
    padding: 0px;
  }
}
</style>