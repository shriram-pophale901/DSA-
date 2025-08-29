import java.util.Scanner;
public class FactorialFind {
    public static int  CalcuFactorial(int num) {
        return (num == 0 || num == 1) ? 1 : num * CalcuFactorial(num - 1);
    }



    public static int clacfact(int num) {
        int fact = 1;
        for (int i =2; i<= num; i++ ) {
            fact *= i ; 

        }
        return  fact;
    }



    public static void main(String [] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter a number to find its factorial:");

        int n = Sc.nextInt();
        // int result = CalcuFactorial(n);
        int result = clacfact(n);   

        System.out.println("Factorial of " + n + " is: " + result);
        Sc.close();
    }
}
