<template>
    <div class="box">
        <input type="text" v-model="num" @input="change"/>
    </div>
</template>

<script>
/**
 * 父组件给子组件传值
 * 1.父组件引用子组件时，将值传递过去<FirstVue :result="num"></FirstVue>
 * 2. 子组件里面接收这个值
 * 子组件向父组件传值
 * 1. 子组件通过$emit() 自定义事件传递给父组件
 * 2.父组件通过自定义事件接收
 */
export default {
    data(){ /**data是一个函数 */
        return {
            msg:"这是定义的组件",
            num:0
        }
    },
    props:['result'],
    created(){
       this.num=this.result;
    },
    methods:{
        change(){
            this.$emit("inputChange",this.num);
        }
    }
}
</script>

<style scoped>
/*scoped 设置样式作用域,样式只作用于当前Vue文件里面的html元素 */
 .box{
    width:200px;
    height:200px;
    background-color: red;
 }
 body{
    background-color: red;
 }
</style>