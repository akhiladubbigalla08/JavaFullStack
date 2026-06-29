package arrays;

public class Arrayevenodd {
    public static void main(String[] args) {
        int[] arr = {1, 4, -7, 8, 0, 125, -125};
        int evensum = 0;
        int oddsum = 0;
        int j = 0;
        //k
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");

        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evensum += arr[i];
            }
            if (arr[i] % 2 != 0) {
                oddsum += arr[i];
            }
        }
            if (evensum > oddsum) {
                System.out.println(evensum - oddsum);
            } else {
                System.out.println(oddsum - evensum);
            }
        }
    }




