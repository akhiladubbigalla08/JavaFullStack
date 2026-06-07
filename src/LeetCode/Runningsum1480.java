package LeetCode;

public class Runningsum1480 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int res[]=new int[arr.length];
        res[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            res[i]=arr[i]+res[i-1];
        }
        for (int i = 0; i <arr.length ; i++) {
            System.out.println(res[i]+" ");
    }
}
}
