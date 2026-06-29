package Cognigent2025;

import java.util.Scanner;

public class Seasons {
    public static void main(String[] args) {
//        Spring – March to May,
//                Summer – June to August, 6 8
//                Autumn – September to Novemb0er and,  9 11
//        Winter – December to February.  12 2
        Scanner sc=new Scanner(System.in);
        System.out.println("enter month:");
        int month=sc.nextInt();
        if(month<1||month>12)
        {
            System.out.println("invalid");
            return;
        }
        if(month<=5&&month>=3){
            System.out.println("Spring");
            return;
        }
        if(month<=8&&month>=6){
            System.out.println("summer");

        }
        if(month<=11&&month>=9) {
            System.out.println("autumn");
        }
        if(month==12||month==2||month==1) {
            System.out.println("winter");
        }
    }
}


//or
//import java.util.Scanner;
//public class Main {
//  //  public static void main (String args[]) {
//
//        System.out.print ("Enter the month:");
//        Scanner s = new Scanner (System.in);
//        int entry = s.nextInt ();
//        switch (entry){
//            case 12:
//            case 1:
//            case 2:
//                System.out.println ("Season:Winter");
//                break;
//            case 3:
//            case 4:
//            case 5:
//                System.out.println ("Season:Spring");
//                break;
//            case 6:
//            case 7:
//            case 8:
//                System.out.println ("Season:Summer");
//                break;
//            case 9:
//            case 10:
//            case 11:
//                System.out.println ("Season:Autumn");
//                break;
//            default:
//                System.out.println ("Invalid month");
//
//        }
//    }
//}