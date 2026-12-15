package com.fufu.fufuspringbootdemo3se.chapter_collection.collection;

import com.fufu.fufuspringbootdemo3se.chapter_collection.collection.A01_demo1;
import com.fufu.fufuspringbootdemo3se.chapter_collection.collection.A01_demo2;
import com.fufu.fufuspringbootdemo3se.chapter_collection.collection.A01_demo3;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class Test_A01 {

    public static void function1(){

    }

    @Test
    @DisplayName("01-集合顶层接口")
    void testDemo1(){
        A01_demo1.function1();
    }

    @Test
    @DisplayName("02-迭代器")
    void testDemo2(){
        A01_demo2.function1();
    }


    @Test
    @DisplayName("03-增强for循环,lambda表达式")
    void testDemo3(){
        A01_demo3.function1();
    }



}
