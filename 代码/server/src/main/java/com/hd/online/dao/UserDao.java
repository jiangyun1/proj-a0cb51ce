package com.hd.online.dao;

import com.hd.online.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 上午9:31 2023/6/12
 * @Modified By:
 */
@Mapper
public interface UserDao {
    public User getUser(User user);
}
