import java.util.Scanner;

public class sumOf {
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
        int sum=0;
        int i=1;

        while(i<=num){
            sum+=i;
            i++;
            
        }
        System.out.println("Sum of number is"+sum);
    }
}
