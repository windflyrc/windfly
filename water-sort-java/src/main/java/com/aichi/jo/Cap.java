package com.aichi.jo;

import com.aichi.service.Movement;

import java.util.Arrays;

public class Cap {
    public int[] sha;
    public int len;
    public boolean finished;
    public boolean empty;

    public Cap() {
        sha=new int[]{0,0,0,0};
    }
    public Cap(int[] al) {
        sha=al;
        Movement.count(this);
    }


    @Override
    public String toString() {
        return "Cap{" +
                "sha=" + Arrays.toString(sha) +
                ", len=" + len +
                ", finished=" + finished +
                ", empty=" + empty +
                '}';
    }
}
