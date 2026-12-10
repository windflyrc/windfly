package com.aichi.service;

import com.aichi.jo.Cap;

public class Movement {
    public static boolean move(Cap c1, Cap c2) {
        if (c1.len == 0) {
            return false;
        }
        if (c2.len == 0 & allEqual(c1)) {
            return false;
        }
        if (c2.len < 4 & c2.len != 0) {
            if (c1.sha[4 - c1.len] == c2.sha[4 - c2.len]) {
                c2.sha[4 - c2.len - 1] = c1.sha[4 - c1.len];
                c1.sha[4 - c1.len] = 0;
                count(c1);
                count(c2);
                checkFinished(c1);
                checkFinished(c2);
                return true;
            }
        } else if (c2.len == 0) {
            c2.sha[3] = c1.sha[4 - c1.len];
            c1.sha[4 - c1.len] = 0;
            count(c1);
            count(c2);
            checkFinished(c1);
            checkFinished(c2);
            return true;
        }
        return false;
    }

    public static void count(Cap c) {
        c.len = 0;
        for (int i = 0; i <= 3; i++) {
            if (c.sha[i] != 0) {
                c.len += 1;
            }
        }
    }

    public static void checkFinished(Cap c) {
        c.finished = false;
        if (c.len == 4 || c.len == 0) {
            for (int i : c.sha) {
                if (c.sha[0] != i) {
                    c.finished = false;
                    break;
                }
                c.finished = true;
            }
        }

    }

    public static boolean allEqual(Cap c) {
        for (int i = 0; i < c.len; i++) {
            if (c.sha[3] != c.sha[3 - i]) {
                return false;
            }
        }
        return true;
    }

    public static void ifEmpty(Cap c) {
        for (int i : c.sha) {
            if (i != 0) {
                c.empty = false;
                break;
            }
            c.empty = true;
        }
    }

    public static boolean ifSame(Cap c) {
        for (int i=0;i<c.len;i++) {
            if (c.sha[3] != c.sha[3-i]) {
                return false;
            }
        }
        return true;
    }
}
