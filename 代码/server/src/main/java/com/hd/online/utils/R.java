package com.hd.online.utils;

/**
 * @Author: yanjunfeng
 * @Description: TODO
 * @Date: Created in 上午9:14 2023/6/12
 * @Modified By:
 */

import java.util.HashMap;

/**
 * 向前端响应数据时，返回hashMap
 * {
 *     msg:"success"
 *     code:0,
 *     data:{
 *         id:0，
 *         user："zangsan"
 *         sex:"男"
 *     }
 * }
 */
public class R extends HashMap<String,Object> {

    public R(){
        put("msg","success");
        put("code",0);
    }

    public R put(String key,Object value){
        super.put(key,value);
        return this;
    }

    public R setData(Object data){
        put("data",data);
        return this;
    }

    public  static  R ok(String msg){
        R r=new R();
        r.put("msg",msg);
        return r;
    }

    public static  R ok(HashMap<String,Object> map){
        R r=new R();
        r.putAll(map);
        return r;
    }

    public static  R ok(){
        return new R();
    }

    public static R error(int code ,String msg){
        R r=new R();
        r.put("msg",msg);
        r.put("code",code);
        return r;
    }

}
