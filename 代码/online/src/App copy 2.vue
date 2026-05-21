<template>
  <div>
    {{name}}
    <button @click="sayhello">点击修改</button>
    {{ obj.name }}
    {{ num }}
    <main-header></main-header>

    <table>
            <thead>
                <th>编号</th>
                <th>书名</th>
                <th>作者</th>
                <th>价格</th>
                <th>数量</th>
                <th>操作</th>
            </thead>
            <tbody>
                <tr v-if="lists.length>0" v-for="(item,index) in lists" :key="index">
                    <td>{{item.id}}</td>
                    <td>{{item.name}}</td>
                    <td>{{item.author}}</td>
                    <td>{{item.price|price}}</td>
                    <td>{{item.num}}</td>
                    <td>
                        <a href="#" @click="del(index)">删除</a>
                    </td>
                </tr>
                <tr v-if="lists.length>0"><td  colspan="6">总计：{{total}}</td></tr>
                <tr v-else>
                    <td colspan="6">暂无数据</td>
                </tr>
            </tbody>
        </table>
</div>
</template>
<!-- <script >
import MainHeader from '@/components/MainHeader.vue'
import FirstVue from './components/FirstVue.vue'
export default{
  props:{
    title:string
  }
  setup(props,context){//props 接收父组件的传值，context 上下文对象
      let name="张三";
      console.log(pros.title)
      function sayhello(){
         console.log(name);
      }
      return {name,sayhello};
  }
  /**
   * 尽量不要与vue(data,methods,computed....)混用 setup中，访问不到vue2(data,methods,computed....)
   */
}
</script> -->
<script setup>
import MainHeader from '@/components/MainHeader.vue'
//script setup 在单文件是使用steup函数的语法糖，里面代码最后编译成组件steup函数里
//<script setup> 的时候，任何在<script setup>  声明的变量、函数以及import 导入的内容 都能直接在模板中使用
import {ref,reactive,watch,computed,defineProps,defineEmits,onMounted} from 'vue'

let name=ref("李四"); //定义一个响应式数据 js代码中引用该值name.value,末班中读取数据{{name}}

let props=defineProps({
  title:{
    type:String
  }

})
const emit=defineEmits(["inputChange"]);
function change(){
  emit("inputChange",2);
}

let num=ref(0);

let  lists=reactive([ {
                      id:1,
                        name:"三国演义",
                        author:"罗贯中",
                        price:12.8,
                        num:2
                    },{
                        id:2,
                        name:"西游记",
                        author:"吴承恩",
                        price:13,
                        num:2
                    },{
                        id:3,
                        name:"红楼梦",
                        author:"曹雪芹",
                        price:20.8,
                        num:3
                    },{
                        id:4,
                        name:"水浒传",
                        author:"施耐庵",
                        price:18,
                        num:4
                    }
                ]);



function sayhello(){
   console.log(name);
   name.value="张三";
   obj.name="王五";
  };
  let obj=reactive({name:"张三",age:18,sex:"男"});

  watch(name,(newVal,oldVal)=>{ //添加监听器
     num.value=newVal+"0";
  });

  let total=computed(function(){ //定义计算属性
                    let total=0;
                    lists.forEach(element => {
                        total+=element.price*element.num;
                    });
                    return total;/*必须要有return */
          });
onMounted(()=>{
  console.log("onMounted 执行")
})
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
