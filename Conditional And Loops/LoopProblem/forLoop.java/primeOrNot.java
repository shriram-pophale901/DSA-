import java.util.Scanner;

public class primeOrNot {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int n = sc.nextInt();
        
        boolean isPrime = true;
        for(int i=2; i<n-1; i++){
            if (n % i ==0) {
                isPrime = false;

            }
        }
        if(isPrime == true){
            System.out.println("n is Prime");

        } else {
            System.out.println("n is Not Prime ");
        }
    }
}
