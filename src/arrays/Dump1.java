package arrays;

public class Dump1 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8};
        for (int i = 0; i < arr.length; i++) {
            arr[i+1]=arr[i];


        System.out.println(arr[i]);
    }
}}
