package ComparableandComaparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CC {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(26);
        list.add(33);
        list.add(77);
        list.add(14);

//        Comparator<Integer> com = new Comparator<>() {
//            public int compare(Integer a, Integer b) {
//                if (a % 10 > b % 10) {
//                    return 1;
//                }                        //here swapping is done by collections or colloections.sort
//                    return -1;
//
//            }
//
//
//        };
        Comparator<Integer> com =(a,b)->a%10>b%10 ? 1 : -1;

        Collections.sort(list,com);
        System.out.println(list);


    }
}