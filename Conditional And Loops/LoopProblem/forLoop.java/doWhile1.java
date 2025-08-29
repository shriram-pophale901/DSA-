import java.util.Scanner;

public class doWhile1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("Enter Number : ");
            int n = sc.nextInt();

            if(n%10==0){
                continue;
            }
            System.out.println("Number is : "+n);
        } while(true);
        

    
    }    
}
