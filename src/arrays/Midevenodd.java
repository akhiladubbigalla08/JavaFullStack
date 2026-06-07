package arrays;

public class Midevenodd {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,7,8,8,9,1};
        int n=arr.length;
        int mid=n/2;
        int evens=0;
        int odds=0;
        for (int i = 0; i < mid; i++) {
            if (i % 2 == 0) {
                evens += arr[i];
            }
        }
            System.out.println("evensum:" + evens);

        for (int i = mid; i <n ; i++) {
            if(i%2!=0){
                odds+=arr[i];
            }}
            System.out.println("oddsum:"+odds);
        }
    
}
