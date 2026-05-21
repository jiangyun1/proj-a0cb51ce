<template>
  <router-view></router-view>
</template>

<script setup>
import {onMounted} from 'vue'
onMounted(()=>{
  console.log("onMounted 执行")
})
</script>

<style scoped>
</style>
