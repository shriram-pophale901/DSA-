import java.util.*;
class Multiplication_table {
    public static void main(String [] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter a number to generate its multiplication table:");
        int n = inp.nextInt();

        for(int i=1; i<=10; i++) {
            System.out.println(n + " * " + i + " = " + (n*i));
        }
        inp.close();
    }
}
