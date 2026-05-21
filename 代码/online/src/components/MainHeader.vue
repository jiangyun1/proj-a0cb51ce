<template>
    <div class="header">
        <div class="logo"></div>
        <div>
            <slot></slot>
        </div>
        <div>
            <a href="#">登录</a>
            <a href="#">注册</a>
        </div>
    </div>
</template>
<script>

export default {
    data(){
        return {

        }
    }
}
</script>

<style scoped>
 .header{
    background-color: #333;
    color:#fff;
    display: flex;
    width:100%;
    height:60px;
    line-height:60px;
 }
</style>