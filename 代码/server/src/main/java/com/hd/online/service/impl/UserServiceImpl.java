package com.hd.online.service.impl;

import com.hd.online.dao.UserDao;
import com.hd.online.entity.User;
import com.hd.online.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 上午9:27 2023/6/12
 * @Modified By:
 */
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserDao userDao;

    @Override
    public int login(User user) {
        User user1= userDao.getUser(user);
        if(user1!=null){
            System.out.println(user1.getUserName());
            return 1;
        }
        return 0;
    }
}
