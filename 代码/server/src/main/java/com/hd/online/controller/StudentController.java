package com.hd.online.controller;

import com.hd.online.entity.Student;
import com.hd.online.service.SutdentService;
import com.hd.online.utils.PageInfoUtil;
import com.hd.online.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 下午2:12 2023/6/12
 * @Modified By:
 */
@Controller
/*@RequestMapping("/student")*/
public class StudentController {

    @Autowired
    private SutdentService studentService;
    /**
     * 查询学生 根据学生姓名和性别进行查询
     * @return
     */
    @GetMapping("/student/lists")
    @ResponseBody
    public R getList(int curernt,int pageSize,Student student){
        System.out.println("学生姓名:"+student.getUserName());
        System.out.println("学生性别:"+student.getSex());
        PageInfoUtil<Student> pageInfoUtil =new PageInfoUtil<Student> ();
        pageInfoUtil.setCurrent(curernt);
        pageInfoUtil.setPageSize(pageSize);
        System.out.println(pageSize);
        pageInfoUtil.setParams(student);
        PageInfoUtil<Student> pageInfo= this.studentService.getStudentLists(pageInfoUtil);
        return  R.ok().setData(pageInfo);
    }

    @PostMapping("/student/save")
    @ResponseBody
    public R insert(@RequestBody  Student student){
       int result= this.studentService.saveStudent(student);
       if(result>0){
           return R.ok();
       }else{
           return R.error(100,"新增失败");
       }
    }

    @PutMapping("/student/update")
    @ResponseBody
    public R update(@RequestBody  Student student){
        int result= this.studentService.updateStudent(student);
        if(result>0){
            return R.ok();
        }else{
            return R.error(100,"更新失败");
        }
    }

    @DeleteMapping("/student/delete")
    @ResponseBody
    public R delete(@RequestBody Student student){
        int result= this.studentService.deleteStudent(student.getId());
        if(result>0){
            return R.ok();
        }else{
            return R.error(100,"删除失败");
        }
    }
}
