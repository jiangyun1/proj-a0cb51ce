package com.edu.backend.entity;

import lombok.Data;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 下午1:53 2023/6/19
 * @Modified By:
 */
@Data
public class UserDTO {
    private String id;
    private String username;
    private String telphone;
    private String email;
    private String role;
    private String sex;
    private String avatar;
}
