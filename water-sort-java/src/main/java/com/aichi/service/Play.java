package com.aichi.service;

import com.aichi.jo.Cap;

import java.util.ArrayList;

public class Play {
    static int co=0;
    public static boolean step(ArrayList<Cap> c,int ti,int tj) {
        if(checkWin(c)){
            return true;
        }
        for (int i = 0; i < c.size() ; i++) {
            for (int j = 0; j < c.size() ; j++)
                if (i != j&(i!=tj||j!=ti)) {
                    if(Movement.move(c.get(i), c.get(j))){
                        if( step(findEmpty(findSame(c)),i,j)){
                            return true;
                        }
                    }
                }
        }
        System.out.println(co+2);
        return false;
    }


    public static boolean checkWin(ArrayList<Cap> c) {
        for (Cap tempC : c) {
            if (!tempC.finished) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList<Cap> findEmpty(ArrayList<Cap> al){
        for(Cap c:al){
            Movement.ifEmpty(c);
            if(c.empty&al.indexOf(c)!=al.size()){
                al.remove(c);
                al.add(c);
                return al;
            }
        }
        return al;
    }

    public static ArrayList<Cap> findSame(ArrayList<Cap> al){
        for(Cap c:al){
            if(Movement.ifSame(c)){
                al.remove(c);
                al.add(c);
                return al;
            }
        }
        return al;
    }

}