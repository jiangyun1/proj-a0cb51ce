package com.hd.online.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hd.online.dao.StudentDao;
import com.hd.online.entity.Student;
import com.hd.online.service.SutdentService;
import com.hd.online.utils.PageInfoUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 下午2:20 2023/6/12
 * @Modified By:
 */
@Service
public class StudentServiceImpl implements SutdentService {
    @Autowired
    private StudentDao studentDao;
    @Override
    public PageInfoUtil<Student> getStudentLists(PageInfoUtil<Student> pageInfoUtil) {
        //该语句一定要在执行sql 语句之前，参数第一个参数代表当前第几页，第二个参数代表每页的数量
        PageHelper.startPage(pageInfoUtil.getCurrent(),pageInfoUtil.getPageSize());
        System.out.println(pageInfoUtil.getPageSize());
        List<Student> lists=this.studentDao.getlists(pageInfoUtil.getParams());

        PageInfo<Student>  pageInfo=  new PageInfo<Student>(lists);
        System.out.println(pageInfo);
        pageInfoUtil.setCurrent(pageInfo.getPageNum());
        pageInfoUtil.setPageSize(pageInfo.getPageSize());
        pageInfoUtil.setPageTotal(pageInfo.getPages());
        pageInfoUtil.setTotal(pageInfo.getTotal());
        pageInfoUtil.setList(lists);
        return pageInfoUtil;
    }

    @Override
    public int updateStudent(Student student) {
        int result=this.studentDao.update(student);
        return result;
    }

    @Override
    public int saveStudent(Student student) {
        int result=this.studentDao.save(student);
        return result;
    }

    @Override
    public int deleteStudent(int id) {
        int result=this.studentDao.deleteById(id);
        return result;
    }
}
