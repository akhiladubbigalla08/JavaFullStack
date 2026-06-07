package arrays;

public class ratandhouse {
    public static int main(String[] args) {
        int r = 7, n = 8;
        int unit = 2;
        int arr[] = {2, 8, 3, 5, 7, 8, 9, 4};
        if (arr.length == 0) {
            return -1;
        }
        int totalfood = r * unit;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum >= totalfood) {
                return i + 1;
            } else {
                return 0;
            }
        }

        return r;
    }
}
