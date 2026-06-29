import java.util.Arrays;

//public class Zeros {
//
//    public static void main(String[] args) {
//        int[] arr = {4, 5, 0, 9, 0, 5, 0};
//        int index = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] != 0) {
//                arr[index] = arr[i];
//                index++;
//            }
//        }
//        for (int i = index; i < arr.length; i++) {
//            arr[i] = 0;
//        }
//        System.out.println(Arrays.toString(arr));
//    }
//}
public class Zeros {

    public static void main(String[] args) {
        int[] arr = {4, 5, 0, 9, 0, 5, 0};
        int front = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]!= 0) {
                int temp = arr[front];
                arr[front] = arr[i];
                arr[i] = temp;
            front++;
            }

        }
        System.out.println(Arrays.toString(arr));
    }
}