package com.edu.backend.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.edu.backend.entity.Admin;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 上午11:44 2023/6/19
 * @Modified By:
 */
@Mapper
public interface AdminDao extends BaseMapper<Admin> {
}
