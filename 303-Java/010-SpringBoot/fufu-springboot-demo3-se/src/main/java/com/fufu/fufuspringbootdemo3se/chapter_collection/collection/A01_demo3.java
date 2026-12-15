package com.fufu.fufuspringbootdemo3se.chapter_collection.collection;

import java.util.ArrayList;
import java.util.Collection;

public class A01_demo3 {

    public static void function1(){

        Collection<String> coll = new ArrayList<>();

        coll.add("zhangsan");
        coll.add("wangwu");
        coll.add("zhaoliu");

        for (String s : coll) {
            System.out.println(s);
        }
        System.out.println(coll);


        coll.forEach(s -> System.out.println(s));
    }
}
