package com.fufu.fufuspringbootdemo3se.chapter_stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 *
 * @author M <musededu25@gmail.com>
 * @since 2026/12/16 22:08
 */


public class Demo1 {

    public static void function(){

        List<Integer> list = new ArrayList<>();

        Collections.addAll(list,1,2,3,4,5,6,7,8,9,10);

        List<Integer> newList = list.stream()
                .filter(num -> num % 2 == 0)
                .collect(Collectors.toList());


        System.out.println(newList);


        System.out.println("step2=====================================");


        ArrayList<String> list1 = new ArrayList<>();

        list1.add("zhangsan,23");
        list1.add("lisi,24");
        list1.add("wangwu,25");


        Map<String, Integer> map = list1.stream()
                .filter(s -> Integer.parseInt(s.split(",")[1]) >= 24)
                .collect(Collectors.toMap(
                        s -> s.split(",")[0],
                        s -> Integer.parseInt(s.split(",")[1])
                        ));

        System.out.println(map);
    }

}
