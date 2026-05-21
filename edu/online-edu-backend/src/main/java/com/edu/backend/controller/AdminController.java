package com.edu.backend.controller;

import com.edu.backend.entity.Admin;
import com.edu.backend.entity.AdminDTO;
import com.edu.backend.service.AdminService;
import com.edu.backend.utils.R;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 上午11:06 2023/6/19
 * @Modified By:
 */
@RestController
public class AdminController {
    @Resource
    AdminService userService;
    @PostMapping("/login")
    public R login(@RequestBody Admin admin) {
        String token = userService.login(admin);
        return R.ok().data("token", token);
    }

    @ApiOperation("获取用户信息")
    @GetMapping("/info")
    public R info(String token) {
        if (token == null) R.ok().data("user", null);
        AdminDTO user = userService.getAdminInfo(token);
        System.out.println(user);
        return R.ok().data("user", user);
    }

    @ApiOperation("登出")
    @GetMapping("logout")
    public R logout(@RequestParam String token) {
        userService.logout(token);
        return R.ok().code(5000);
    }
}
