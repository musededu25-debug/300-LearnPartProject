package com.fufu.fufuspringbootdemo3se.chapter_collection.List;

public class A01_demo2 {
    public static<E> void function(E ...e){
        for (E e1 : e) {
            System.out.println(e1);
        }
    }
}
