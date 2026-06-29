package Cognigent2025;

import java.util.Scanner;

public class TheatreBill {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int pizzac=100;
        int puffc=20;
       int coolc=10;
        System.out.println("no.of pizzas bought");
        int pizzas= sc.nextInt();
        System.out.println("no.of puffs bought");
        int puffs=sc.nextInt();
        System.out.println("no.of cool drinks  bought");
        int cooldrinks=sc.nextInt();
        System.out.println("bill details:");
        System.out.println("no of pizzas:"+pizzas);
        System.out.println("no.of puffs:"+puffs);
        System.out.println("no.of cool drinks:"+cooldrinks);
        double total=(pizzas*pizzac)+(puffs*puffc)+(cooldrinks*coolc);
        System.out.println("total bill:"+total);
        System.out.println("ENJOY THE SHOW");
    }
}
