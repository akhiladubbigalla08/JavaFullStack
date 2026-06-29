package Cognigent2025;

import java.util.Scanner;

public class Theatrediscount {
    public static void main(String[] args) {
//        Enter the no of ticket:35
//        Do you want refreshment:y
//        Do you have coupon code:y
//        Enter the circle:k
        Scanner sc=new Scanner(System.in);
        int k=75;
        int q=150;
        int total=0;
        System.out.println("enter no of tickets:");
        int tickets=sc.nextInt();
        if(tickets<5||tickets>40){
            System.out.println("min4 max 20");
            return;
        }
        System.out.println("do you want refreshment:");
        String ref=sc.next();

        System.out.println("do you have coupon:");
        String coupon=sc.next();
        System.out.println("enter the circle:");
        String circle=sc.next();
        if(!circle.equals("k")&&!circle.equals("q")){
            System.out.println("invalid");
            return;
        }
        double price;
        double cost;
       double coupcost;
       double refcost = 0;
        if(circle.equals("k")){
             price=k*tickets;
        }
        else{
            price=q*tickets;
        }
        if(tickets>20){
            double dis=(price*10)/100;
            cost=price-dis;
        }
        else{
            cost=price;
        }
        if(coupon.equals("y")){
            double coupdis=(cost*2)/100;
            coupcost=cost-coupdis;

        }
        else{
            coupcost=cost;
        }
        if(ref.equals("y")){
            refcost=coupcost+(50*tickets);
        }
        else{
            refcost=coupcost;
        }
        System.out.printf("total :%.2f",refcost);


    }
}
