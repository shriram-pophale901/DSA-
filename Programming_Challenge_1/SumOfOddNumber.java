import java.util.*;
public class SumOfOddNumber {

    public static int SumOddNum(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                sum += i;
            }
        }
        return sum;
    }



    public static void main(String [] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter number");

        int n = Sc.nextInt();
        int result = SumOddNum(n);
        System.out.println("Sum of odd numbers from 1 to " + n + " is: " + result);
        Sc.close();


    }
}
