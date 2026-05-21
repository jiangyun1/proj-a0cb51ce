package com.edu.front.backend.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.edu.front.backend.entity.User;
import com.edu.front.backend.entity.UserDTO;
import com.edu.front.backend.interceptor.Login;
import com.edu.front.backend.service.UserService;
import com.edu.front.backend.utils.R;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 上午11:06 2023/6/19
 * @Modified By:
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    UserService userService;

    @PostMapping("/login")
    public R login(@RequestBody User admin) {
        String token = userService.login(admin);
        return R.ok().data("token", token);
    }
    @ApiOperation("注册")
    @PostMapping("register")
    public R register(@RequestBody User user) {
        userService.register(user);
        return R.ok();
    }

    @ApiOperation("获取用户信息")
    @Login
    @GetMapping("info")
    public R info(String token) {
        if (token == null) R.ok().data("user", null);
        UserDTO user = userService.getUserInfo(token);
        String jsonStr = JSON.toJSONString(user, SerializerFeature.WriteDateUseDateFormat);
        Map<String, Object> map = JSON.parseObject(jsonStr, new TypeReference<Map<String, Object>>() {});
        return R.ok().data(map);
    }

    @ApiOperation("登出")
    @GetMapping("logout")
    public R logout(@RequestParam String token) {
        return R.ok();
    }
}
