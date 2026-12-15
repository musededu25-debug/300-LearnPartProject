package com.fufu.fufuspringbootdemo3se.chapter_collection.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class A01_demo2 {


    public static void function1() {
        Collection<String> coll = new ArrayList<>();

        coll.add("aaa");
        coll.add("bbb");
        coll.add("ccc");
        coll.add("ddd");

        Iterator<String> iterator = coll.iterator();

        while(iterator.hasNext()){
            String str =iterator.next();
            if("bbb".equals(str)){
                iterator.remove();
            }
            System.out.println(str);
        }
        System.out.println(coll);
    }
}
