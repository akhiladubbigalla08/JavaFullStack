package day1;

public class min {
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6};
        int max=Integer.MIN_VALUE;
        for (int j : arr) {
            if (j > max) {
                max = j;
            }
        }
        System.out.println(max);
    }
}
