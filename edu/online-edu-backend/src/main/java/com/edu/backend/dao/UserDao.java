package com.edu.backend.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.edu.backend.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 下午1:55 2023/6/20
 * @Modified By:
 */
@Mapper
public interface UserDao extends BaseMapper<User> {
}
