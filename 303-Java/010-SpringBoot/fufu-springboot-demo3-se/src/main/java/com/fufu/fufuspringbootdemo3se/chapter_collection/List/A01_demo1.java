package com.fufu.fufuspringbootdemo3se.chapter_collection.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class A01_demo1 {

    public static void function(){

        List<String> list = new ArrayList<>();

        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        System.out.println(list);

        list.add(1,"ddd");
        System.out.println(list);

        list.set(0,"rrr");
        System.out.println(list);

        String remove = list.remove(0);
        System.out.println(list);

        System.out.println(list.get(2));

        Iterator<String> iterator = list.iterator();
        System.out.println("======迭代器遍历");
        while(iterator.hasNext()){
            String sr = iterator.next();
            System.out.println(sr);
        }

        System.out.println("======增强for遍历");
        for (String s : list) {
            System.out.println(s);
        }


        System.out.println("======lambda遍历");
        list.forEach(s -> System.out.println(s));

        System.out.println("======普通for");
        for(int i=0 ; i< list.size(); i++){
            System.out.println(list.get(i));
        }


        System.out.println("======ListIterator");
        ListIterator<String> listIterator = list.listIterator();
        while(listIterator.hasNext()){
            String str = listIterator.next();
            System.out.println(str);
        }


        List<Integer> list2 = new ArrayList<>();

        list2.add(1);
        list2.add(2);
        list2.add(3);
        System.out.println(list2);

        list2.remove(1);

        Integer i =Integer.valueOf(1);
        list2.remove(i);
        System.out.println(list2);

    }

}
