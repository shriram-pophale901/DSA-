import java.util.Scanner;
public class DigitsSum {
    public static int sumOfDigits(int n) {
        int sum = 0; 
        while(n > 0) {
            sum+=n%10;
            n/=10;

        }
        return sum;
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int No = sc.nextInt();
        DigitsSum dobj = new DigitsSum();
        int iRet = sumOfDigits(No);
        System.out.println("Sum of digits is : " + iRet);

    }
}
