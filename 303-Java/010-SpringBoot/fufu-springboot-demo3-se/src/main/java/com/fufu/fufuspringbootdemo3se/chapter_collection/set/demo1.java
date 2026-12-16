package com.fufu.fufuspringbootdemo3se.chapter_collection.set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class demo1 {

    public static void function(){

        Set<String> s = new HashSet<>();

        System.out.println(s.add("zhangsan"));
        System.out.println(s.add("zhangsan"));
        System.out.println(s.add("lisi"));

        System.out.println(s);


        System.out.println("=====迭代器遍历");
        Iterator<String> iterator = s.iterator();
        while(iterator.hasNext()){
            String next = iterator.next();
            System.out.println(next);
        }

        System.out.println("=====增强遍历");
        for (String string : s) {
            System.out.println(string);
        }

        System.out.println("=====增强遍历");

        s.forEach(s1 -> System.out.println(s));
    }



}
