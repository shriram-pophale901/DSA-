import java.util.Scanner;

public class Program_6 {
    public static int[] reverse(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) ans[i] = arr[n - 1 - i];

        return ans;

    }
    public static void print() {
        int[] arr1 = reverse(new int[] {1,2,3,4,5,6});
        for (int j : arr1) System.out.print(j + " ");
    }

    public static void main(String[] args) {

        print();


    }
}
