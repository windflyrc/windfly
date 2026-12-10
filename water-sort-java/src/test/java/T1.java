import com.aichi.jo.Cap;
import com.aichi.service.Movement;
import com.aichi.service.Play;
import org.junit.Test;

import java.util.ArrayList;

public class T1 {
    @Test
    public void t1() {
        ArrayList<Cap> al = new ArrayList<>();
        al.add(new Cap(new int[]{1,2,3,2}));
        al.add(new Cap(new int[]{2,3,1,3}));
        al.add(new Cap(new int[]{1,3,2,1}));
        al.add(new Cap(new int[]{}));
        al.add(new Cap(new int[]{}));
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

    @Test
    public void t2() {
       ArrayList<Integer> al=new ArrayList<Integer>();
       al.add(1);
       al.add(2);
       al.add(3);
       al.add(al.size()-1,5);
        System.out.println(al);
    }

    @Test
    public void t3(){
        Cap c=new Cap(new int[]{0,0,1,3});
        Movement.count(c);
        System.out.println(Movement.ifSame(c));
    }
}
