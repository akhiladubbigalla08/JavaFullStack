package day1;

public class stocksales {
    public static void main(String[] args) {
    int[] arr={100,180,260,310,40,535,695};
    buy(arr);

}

    public static void buy(int[] arr) {
        int buy = arr[0];
        int i = 1;
        int profit = 0;
        int n = arr.length;
        for (i = 1; i < n; i++) {
            if (arr[i] < buy) {
                profit += arr[i - 1] - buy;
                buy = arr[i];
            }
        }
        if (i == n) {
            profit += arr[i - 1] - buy;
        }
        System.out.println(profit);

    }
    }
