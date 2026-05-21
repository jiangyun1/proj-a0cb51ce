package com.hd.online.dao;

import com.hd.online.entity.Student;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 下午2:26 2023/6/12
 * @Modified By:
 */
@Mapper
public interface StudentDao {

    public List<Student> getlists(Student student);


    public int update(Student student);

    public int save(Student student);

    public int deleteById(int id);
}
