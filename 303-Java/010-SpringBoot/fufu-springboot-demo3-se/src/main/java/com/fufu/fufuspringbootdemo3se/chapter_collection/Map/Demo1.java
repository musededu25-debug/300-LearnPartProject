package com.fufu.fufuspringbootdemo3se.chapter_collection.Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Demo1 {

    public  static void function(){

        Map<String,String> map = new HashMap<>();

        map.put("zhangsan","shuanger");
        System.out.println(map);

        map.put("aaa","ccc");


        Set<Map.Entry<String, String>> entries = map.entrySet();
        for (Map.Entry<String, String> entry : entries) {
            System.out.println(entry.getKey() + "=" + entry.getValue());

        }


    }
}
