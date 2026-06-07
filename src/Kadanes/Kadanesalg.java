package Kadanes;

public class Kadanesalg {
    public static void main(String[] args) {
        int[] arr={2,-5,1,7,-3,4,-6};
        int curr=0;
        int max=0;
        for(int i=0;i<arr.length;i++){
            curr+=arr[i];
            if(curr>max){
                max=Math.max(curr,max);
            }
        }
        System.out.println(max);
        if(curr<0){
            curr=0;
        }
    }
}
