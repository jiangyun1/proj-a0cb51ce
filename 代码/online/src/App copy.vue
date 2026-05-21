<template>
  <div>
    <!-- <main-header>
      <div>这是一个插槽</div>
    </main-header>

    <main-header>
      <input type="text" />
    </main-header> -->
  <main>
    <!-- {{ num }}
    <FirstVue :result="num" @inputChange="change"></FirstVue>
    <first-vue></first-vue> -->
    <router-link to="/">跳转到home页面</router-link>
    <router-link to="/about">跳转到about页面</router-link>
  </main>

  <!-- 最终我们的路由页面渲染位置 -->
  <router-view/>
</div>
</template>
<script >
import MainHeader from '@/components/MainHeader.vue'
import FirstVue from './components/FirstVue.vue'
export default{
  data(){
    return {
      num:2
    }
  },
  components:{
    // FirstVue,
    // MainHeader
  },
  methods:{
    change(s){
      this.num=s;
    }
  }
}
</script>
<style scoped>
header {
  line-height: 1.5;
}

.logo {
  display: block;
  margin: 0 auto 2rem;
}

@media (min-width: 1024px) {
  header {
    display: flex;
    place-items: center;
    padding-right: calc(var(--section-gap) / 2);
  }

  .logo {
    margin: 0 2rem 0 0;
  }

  header .wrapper {
    display: flex;
    place-items: flex-start;
    flex-wrap: wrap;
  }
}
</style>
