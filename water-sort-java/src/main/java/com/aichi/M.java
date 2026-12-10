package com.aichi;

import com.aichi.jo.Cap;
import com.aichi.service.Play;

import java.util.ArrayList;

public class M {
    public static void main(String[] args) {

        ArrayList<Cap> al = new ArrayList<>();
        al.add(new Cap(new int[]{1, 10, 4, 3}));//1
        al.add(new Cap(new int[]{9, 9, 8, 10}));//2
        al.add(new Cap(new int[]{5, 6, 1, 5}));//3
        al.add(new Cap(new int[]{6, 3, 8, 3}));//4
        al.add(new Cap(new int[]{4, 3, 2, 5}));//5
        al.add(new Cap(new int[]{10, 8, 8, 10}));//6
        al.add(new Cap(new int[]{4, 5, 1, 5}));//7
        al.add(new Cap(new int[]{1, 2, 9, 7}));//8
        al.add(new Cap(new int[]{6, 2, 2, 9}));//9
        al.add(new Cap(new int[]{7, 6, 7, 7}));//10
        al.add(new Cap(new int[]{0, 0, 0, 0}));//11
        al.add(new Cap(new int[]{0, 0, 0, 0}));//12
        System.out.println(al);
//        Cap cap1 = new Cap(new int[]{1, 1, 2, 3});
//        Cap cap2 = new Cap(new int[]{3, 4, 4, 5});
//        Cap cap3 = new Cap(new int[]{4, 1, 6, 7});
//        Cap cap4 = new Cap(new int[]{5, 7, 8, 1});
//        Cap cap5 = new Cap(new int[]{5, 8, 9, 10});
//        Cap cap6 = new Cap(new int[]{11, 2, 4, 6});
//        Cap cap7 = new Cap(new int[]{10, 3, 2, 9});
//        Cap cap8 = new Cap(new int[]{7, 7, 8, 11});
//        Cap cap9 = new Cap(new int[]{10, 3, 10, 9});
//        Cap cap10 = new Cap(new int[]{9, 11, 11, 2});
//        Cap cap11 = new Cap(new int[]{6, 5, 8, 6});
//        Cap cap12 = new Cap(new int[]{0, 0, 0, 0});
//        Cap cap13 = new Cap(new int[]{0, 0, 0, 0});
//        al.add(cap1);
//        al.add(cap2);
//        al.add(cap3);
//        al.add(cap4);
//        al.add(cap5);
//        al.add(cap6);
//        al.add(cap7);
//        al.add(cap8);
//        al.add(cap9);
//        al.add(cap10);
//        al.add(cap11);
//        al.add(cap12);
//        al.add(cap13);


        System.out.println(Play.step(al, 20, 20));
    }
}
