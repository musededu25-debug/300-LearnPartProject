package com.fufu.fufuspringbootdemo3se.chapter_collection.collection;

import java.util.ArrayList;
import java.util.Collection;

public class A01_demo1 {


    public static void function1(){
        Collection<String> coll = new ArrayList<>();
        coll.add("aaa");
        System.out.println("添加bbb是否成功" + coll.add("bbb"));

        System.out.println("集合是否为空" + coll.isEmpty());

        System.out.println("集合大小" + coll.size());

        System.out.println("集合是否包含aaa" + coll.contains("aaa"));

        System.out.println("集合删除aaa是否成功" + coll.remove("aaa"));

        coll.clear();
    }


}
