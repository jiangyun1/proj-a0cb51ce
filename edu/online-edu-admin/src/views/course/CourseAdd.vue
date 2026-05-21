<template>
  <el-dialog v-model="visible" title="添加课程" width="60%" align-center>
    <el-form :model="course" label-width="180px">
      <el-form-item label="课程编号">
        <el-input v-model="course.username" placeholder="请输入课程编号" />
      </el-form-item>
      <el-form-item label="课程名称">
        <el-input v-model="course.telphone" placeholder="请输入课程名称" />
      </el-form-item>
      <el-form-item label="课程教师">
        <el-input v-model="course.password" type="password" placeholder="请输入课程教师" />
      </el-form-item>
      <el-form-item label="课程类型">
        <el-radio-group v-model="course.sex">
          <el-radio label="1">1</el-radio>
          <el-radio label="2">2</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="授课时间">
        <el-input v-model="course.email" placeholder="请输入授课时间" />
      </el-form-item>
      <el-form-item label="课程评估方式">
        <el-input v-model="course.email" placeholder="请输入课程评估方式" />
      </el-form-item>
      <el-form-item label="教材名称">
        <el-input v-model="course.email" placeholder="请输入教材名称" />
      </el-form-item>
      <el-form-item label="教学目标">
        <el-input v-model="course.email" placeholder="请输入教学目标" />
      </el-form-item>
      <el-form-item label="课程介绍">
        <el-input v-model="textarea" :rows="2" type="textarea" placeholder="请输入课程介绍" />
      </el-form-item>

    </el-form>
    <template #footer>
      <span class="dialog-footer">
        <el-button @click="visible = false">返回</el-button>
        <el-button type="primary" @click="add">
          确定
        </el-button>
      </span>
    </template>
  </el-dialog>
</template>
<script setup>
import { ref, reactive, watch, onBeforeUnmount, defineEmits } from 'vue'
import userApi from '@/api/course/course.js'

const emit = defineEmits(['addVisible'])
let props = defineProps({
  visibleModel: {
    type: Boolean,
    default: false
  }
})

let visible = ref(props.visibleModel);
watch(visible, (newVal) => {
  console.log(newVal);
  emit('addVisible');
}
)
let course = reactive({
  username: "",
  sex: "男",
  telphone: "",
  email: "",
  role: ""
});

const add = () => {
  console.log(props);
  userApi.addcourse(course).then(response => {
    if (response.data.code == 20000) {
      visible.value = false;
    }
  })
}
</script>
<style scoped></style>
