<template>
  <div class="box">
    <el-form :inline="true" :model="student" >
    <el-form-item label="姓名">
      <el-input v-model="student.userName" placeholder="请输入姓名" />
    </el-form-item>
    <el-form-item label="性别">
      <el-input v-model="student.sex" placeholder="请输入性别" />
    </el-form-item>
    <el-form-item>
      <el-button type="primary" @click="onSearch">查询</el-button>
    </el-form-item>
    <el-form-item>
      <el-button type="primary" @click="onSubmit">新增</el-button>
    </el-form-item>
  </el-form>
  <el-table :data="list.data" border style="width: 100%">
    <el-table-column fixed prop="id" label="编号" width="80" />
    <el-table-column prop="userName" label="姓名"  />
    <el-table-column prop="age" label="年龄"  />
    <el-table-column prop="sex" label="性别"  />
    <el-table-column prop="telphone" label="手机号"  />
    <el-table-column fixed="right" label="操作" width="120">
      <template #default>
        <el-button link type="primary" size="small" @click="editStu">删除</el-button
        >
        <el-button link type="primary" size="small" @click="delStu">编辑</el-button>
      </template>
    </el-table-column>
  </el-table>
  <el-pagination
      :current-page="currentPage"
      :page-size="pageSize"
      :background="true"
      layout="total, prev, pager, next"
      :total="total"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
      class="pagination"
    />
  </div>
  

</template>

<script setup>
import { ElMessageBox } from 'element-plus'
import {ref,reactive,getCurrentInstance,onMounted} from 'vue'
const {proxy}=getCurrentInstance();//proxy就代表Vue对象
   //将数组数据包含成一个对象
   let list=reactive({data:[]});
   let student=reactive({
    userName:"",
    sex:""
   });
   let currentPage=ref(1);
   let pageSize=ref(1);
   let total=ref(0)
   //删除功能
   let editStu=()=>{
     ElMessageBox.confirm(
    '确定要删除吗',
    '提示',
    {confirmButtonText: '确定',cancelButtonText: '返回',type: 'warning'}
  ).then(() => {
       console.log("确定删除")
    })
   };
   let delStu=()=>{

   };
   onMounted(()=>{
   
   proxy.$http.get("student/lists",{
    params:{
    curernt:1,
    pageSize:1
    }
   }).then((response)=>{
     console.log(response);
     list.data=response.data.data.list;
    // console.log(list.data);
    total.value=response.data.data.total;
    pageSize.value=response.data.data.pageSize;
    console.log(total);
   });
   
   });

   function onSearch(){
     proxy.$http.get("student/lists",{
      params:{
        userName:student.userName.trim(),
        sex:student.sex.trim()
      }}).then((response)=>{
     console.log(response.data.data);
     list.data=response.data.data;
     console.log(list.data);
     });
   };
  function handleCurrentChange(number){
       console.log(number);
       proxy.$http.get("student/lists",{
      params:{
        userName:student.userName.trim(),
        sex:student.sex.trim(),
        curernt:number,
        pageSize:1
      }}).then((response)=>{
        list.data=response.data.data.list;
    // console.log(list.data);
       total.value=response.data.data.total;
       pageSize.value=response.data.data.pageSize;
       currentPage.value=response.data.data.current;
     });
   }
</script>

<style scoped>
.box{
  margin-top:30px;
}
.pagination{
  margin-top:15px;
}
</style>