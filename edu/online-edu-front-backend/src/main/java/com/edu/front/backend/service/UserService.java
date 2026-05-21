package com.edu.front.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.edu.front.backend.entity.User;
import com.edu.front.backend.entity.UserDTO;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 上午11:08 2023/6/19
 * @Modified By:
 */
public interface UserService extends IService<User> {
    String login(User admin);

    void register(User user);

    UserDTO getUserInfo(String token);

    void logout(String token);
}
