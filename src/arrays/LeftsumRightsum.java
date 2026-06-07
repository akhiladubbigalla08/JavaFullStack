package arrays;

public class LeftsumRightsum {
    public static void main(String[] args) {
        int[] arr = {0, 10, 4, 8};
        int[] leftsum = new int[arr.length];
        int[] rightsum = new int[arr.length];
        int[] ans = new int[arr.length];
        for (int i = 1; i < arr.length; i++) {
            leftsum[i] = leftsum[i - 1] + arr[i];
            System.out.println(leftsum[i] + " ");
        }
              for(int i=arr.length-1;i>1;i--){
            rightsum[i-1]=rightsum[i]+arr[i];
            System.out.println(rightsum[i]+" ");
        }


        }
    }

