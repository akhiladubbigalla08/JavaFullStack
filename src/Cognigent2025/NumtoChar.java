package Cognigent2025;

import java.util.Scanner;

public class NumtoChar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        char ch1=(char)a;
        char ch2=(char)b;
        char ch3=(char)c;
        char ch4=(char)d;
        System.out.println(a+"-"+ch1);
        System.out.println(b+"-"+ch2);
        System.out.println(c+"-"+ch3);
        System.out.println(d+"-"+ch4);

//        for(int i=0;i<4;i++) {
//            int num = sc.nextInt();
//
//
//            char ch = (char) num;
//
//            System.out.println(num+"-"+ch);
//        }
    }
}
