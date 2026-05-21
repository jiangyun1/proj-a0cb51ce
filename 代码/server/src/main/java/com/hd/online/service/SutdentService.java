package com.hd.online.service;

import com.hd.online.entity.Student;
import com.hd.online.utils.PageInfoUtil;

import java.util.List;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 下午2:17 2023/6/12
 * @Modified By:
 */
public interface SutdentService {
    /**
     * 查询
     * @param student
     * @return
     */
    PageInfoUtil<Student> getStudentLists(PageInfoUtil<Student> pageInfoUtil);


    int updateStudent(Student student);

    int saveStudent(Student student);


    int deleteStudent(int id);
}
