package Cognigent2025;

import java.util.Scanner;

public class HIghPlacement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no of students placed in CSE:");
        int cse=sc.nextInt();
        System.out.println("Enter the no of students placed in ECE:");
        int ece=sc.nextInt();
        System.out.println("Enter the no of students placed in MECH:");
        int mech=sc.nextInt();
        if(cse<0||ece<0||mech<0){
            System.out.println("invalid");
            return;
        }
        if(cse==ece&&ece==mech){
            System.out.println("none");
            return;
        }
        if(cse==ece&&ece>mech){
            System.out.println("highest is cse");
            System.out.println("highest is ece");
        }
        if(mech==ece&&mech>cse){
            System.out.println("highest is mech");
            System.out.println("highest is ece");
        }
        if(mech==ece&&mech>cse){
            System.out.println("highest is mech");
            System.out.println("highest is ece");
        }

        if(cse==mech&&cse>ece){
           System.out.println("highest is cse");
            System.out.println("highest is mech");
       }
       else if(ece>mech){
           System.out.println("highest is ece:"+ece);
       }
       else{
           System.out.println("highest is mech:"+mech);
           return;
       }
    }
}
