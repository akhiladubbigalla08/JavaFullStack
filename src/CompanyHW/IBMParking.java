package CompanyHW;

public class IBMParking {

    public static void main(String[] args) {

    }
    public static int parking(int[] arr){
        System.out.println(parking(new int[]{1,0,0,0,0,1}));
        int prev=-1;
        int max=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1) {
                if (prev == -1) {
                    max = i;
                } else {
                    max = Math.max(max, (i - prev) / 2);
                }
                prev = i;
            }
        }
            max=Math.max(max,(arr.length-1-prev));

        return max;

    }
}
