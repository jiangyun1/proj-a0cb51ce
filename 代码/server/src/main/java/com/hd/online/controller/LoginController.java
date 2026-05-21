package com.hd.online.controller;

import com.hd.online.entity.User;
import com.hd.online.service.UserService;
import com.hd.online.service.impl.UserServiceImpl;
import com.hd.online.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 上午8:59 2023/6/12
 * @Modified By:
 */
@Controller
public class LoginController {

    @Autowired
    private UserService userService;
    //@RequestMapping(value = "/login",method = RequestMethod.POST)
    /**
     *  @GetMapping==@RequestMapping(value = "/login",method = RequestMethod.GET)
     *
     * post 请求时，获取body请求体json参数需要添加@RequestBody
     *
     * @return
     */
    @PostMapping("/login")
    @ResponseBody
    public R login(@RequestBody User user, HttpServletRequest request){
        System.out.println(user.getUserName());
       int result= userService.login(user);
       if(result!=0){
           //登录成功之后，登录信息保存在session
           HttpSession session= request.getSession();
           session.setAttribute("user",user);
           return R.ok();
       }else{
           return R.error(400,"登录失败");
       }

    }
}
