package Cognigent2025;

import java.util.Scanner;

public class KmGallons {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter fuel:");

        double fuel=sc.nextDouble();
        if(fuel<=0){
            System.out.println("invalid");
            return;
        }
        System.out.println("distance travelled:");
        double dis=sc.nextDouble();
        if(dis<=0){
            System.out.println("invalid dis");
            return;
        }
        double ltkm=(fuel/dis)*100;
        System.out.printf("lt/km: %.2f%n",ltkm);
        double gallons=(dis*0.6214)/(fuel*0.2642);
        System.out.printf(" lit/100km: %.2f%n",gallons);

    }
}
