import java.util.Scanner;
import java.util.*;

public class function_2 {

    public static int sumNum(int a, int b) {
        return a+b;
    }
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.println("Enter number 1 :");
        int num1  =sc.nextInt();

        System.out.println("Enter number 2");
        int num2 = sc.nextInt();

        System.out.println("Sum of two number is :"+sumNum(num1, num2));
    }
}
