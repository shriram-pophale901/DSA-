import java.util.Scanner;

public class primeOrNot2 {
    
    public static boolean pon(int n) {
        boolean isPrime =true;
        for(int i=2; i<Math.sqrt(n); i++) {
            if(n % i == 0) {
                isPrime=false;
            }
        }
        return isPrime;
    }

   
    public static void main(String Arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :");
        int a = sc.nextInt();
        System.out.println(pon(a));
    }
}
