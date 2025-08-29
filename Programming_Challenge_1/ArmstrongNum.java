import java.util.*;

public class ArmstrongNum {
    public static boolean  isarmstrong(int num) {
      int numCopy = num;
      int noOfdigits= noOfDigit(num);
      int finalNumber = 0;
      while(num > 0) {
        int Lastdigit = num % 10;
        num/=10;
        finalNumber+=power(Lastdigit, noOfdigits);
      }

        return finalNumber==numCopy;
    }

    public static int noOfDigit(int num) {
        int digits =2;
        while(num>0) {
            digits++;
            num/=10;
            
        }
        return digits;
    }

    public static int power(int num1, int num2){
        int result = num1;
        int i = 0;
        while(i< num2) {
            result*=num1;
            i++;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
      System.out.println("Enter Your number");
      int num = input.nextInt();
      boolean isarmstrong = isarmstrong((num));

      if(isarmstrong) {
        System.out.println("Your number is  Armstrong ");
      }
      else {
        System.out.println("Your Number is not Armstrong ");
      }

    }

}