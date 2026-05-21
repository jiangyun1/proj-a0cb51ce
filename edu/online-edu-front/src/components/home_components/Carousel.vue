<template>
  <div class="container">
    <el-carousel :interval="5000" arrow="always" height="260px">
      <el-carousel-item v-for="item in url" :key="item.imgurl">
        <a :href="item.link"><img class="pic" :src="item.imgurl" alt="" /></a>
      </el-carousel-item>
    </el-carousel>
  </div>
</template>

<script setup>
let url=[
        { imgurl: 'https://gimg2.baidu.com/image_search/src=http%3A%2F%2Fp8.itc.cn%2Fimages01%2F20210308%2Fde2e4ae367264e9c9a340fb8a56069ee.jpeg&refer=http%3A%2F%2Fp8.itc.cn&app=2002&size=f9999,10000&q=a80&n=0&g=0n&fmt=auto?sec=1659236955&t=a91d61ac336a345b3e26602a5826bbe7', link: '#/class' },
        { imgurl: 'https://img1.baidu.com/it/u=3477525921,2607701981&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=500', link: '#/quiz' },
        { imgurl: 'https://media.issedu365.com/media/midocument/examineadmin/20220129/taskfile/a6wdf7jafsi7541xzc6lmo27j3gjv4wl/compress-ocijqdd9ttvqio4j..jpg', link: '#/group' }
      ]

</script>

<style lang="less" scoped>
.container {
  .el-carousel__item h3 {
    color: #475669;
    font-size: 18px;
    opacity: 0.75;
    line-height: 300px;
    margin: 0;
  }

  .el-carousel__item:nth-child(2n) {
    background-color: #99a9bf;
  }

  .el-carousel__item:nth-child(2n + 1) {
    background-color: #d3dce6;
  }
  .pic {
    width: 800px;
    height: 260px;
  }
}
</style>