package arrays;

import java.util.Arrays;
import java.util.Scanner;
public class array2d {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int sum=0;
        int[][] arr=new int[3][3];
//h
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println(Arrays.deepToString(arr));
        //sum of every elemt
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                sum+=arr[i][j];
            }
        }
        System.out.println(sum);
        //for getting dignal elements
        for(int i=0;i<arr.length;i++) {
            for (int j = 0; j < arr[i].length; j++) {

                if (i==j) {
                    System.out.println((arr[j][j]));
                }}}

        //for getting (0 2),(1 1),(2 0) places elements
        for(int i=0;i<arr.length;i++) {
            for (int j = 0; j < arr[i].length; j++) {

                if (i + j == arr.length - 1)
                    System.out.println((arr[j][j]));
            }
        }
    }

}
