import java.util.Scanner;

public class program1 {
    public static void main(String args []) {
      Scanner sc= new Scanner(System.in);
      System.out.println("Enter number");
      int nth =sc.nextInt();
      int a= 0;
      int b=1;
      int sum =0;
      for(int i=1; i<=nth; i++){
        
        System.out.print(sum+",");
        sum=a+b;
        a=b;
        b=sum;
        
        
      }
     

        
    }
}
