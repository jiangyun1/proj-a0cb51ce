package com.edu.front.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.edu.front.backend.dao.UserDao;
import com.edu.front.backend.entity.User;
import com.edu.front.backend.entity.UserDTO;
import com.edu.front.backend.exception.EduException;
import com.edu.front.backend.service.UserService;
import com.edu.front.backend.utils.JwtUtils;
import com.edu.front.backend.utils.MD5;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import com.alibaba.fastjson.JSON;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 上午11:47 2023/6/19
 * @Modified By:
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserDao, User> implements UserService {
    @Resource
    StringRedisTemplate stringRedisTemplate;

    @Override
    public String login(User user) {
        String username = user.getUsername();
        String password = user.getPassword();
        System.out.println(user.toString());
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.eq("username", username);
        User userDetails = this.getOne(userQueryWrapper);
        System.out.println(userDetails.toString());
        if (userDetails == null || !MD5.encrypt(password).equals(userDetails.getPassword()))
            throw new EduException("用户名或密码错误!");
        assert userDetails != null;
        String jwtToken = JwtUtils.getJwtToken(userDetails.getId(), userDetails.getUsername(),userDetails.getRole());
        UserDTO userDTO = new UserDTO();
        BeanUtils.copyProperties(userDetails, userDTO);
        // 加入到redis中
        System.out.println(jwtToken);
        stringRedisTemplate.opsForValue().set(jwtToken, JSON.toJSONString(userDTO), 1, TimeUnit.DAYS);
        return jwtToken;
    }
    @Override
    public UserDTO getUserInfo(String token) {
        String userJson = stringRedisTemplate.opsForValue().get(token);
        return JSON.parseObject(userJson, UserDTO.class);
    }
    @Override
    public void register(User user){
        user.setPassword(MD5.encrypt(user.getPassword()));
        user.setRole("student");
        user.setStatus(0);
        this.save(user);
    }

    @Override
    public void logout(String token) {
        // 从redis中将token移除
        stringRedisTemplate.delete(token);
    }
}
