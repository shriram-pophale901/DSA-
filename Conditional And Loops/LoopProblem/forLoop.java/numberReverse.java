import java.util.Scanner;

public class numberReverse {
    public static void main(String srgs[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        while(num>0){
            int lastDigit =num%10;
            System.out.print(lastDigit+" ");

            num/=10;
        }
        System.out.println();
    
    }
}
