package com.hd.online.entity;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 上午9:04 2023/6/12
 * @Modified By:
 */
public class User {
    private int id;

    private String userName;

    private String password;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
