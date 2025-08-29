import java.util.Scanner;

public class EvenOdd {
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int number ;
        int evensum = 0;
        int oddsum = 0;
        int choice;
         

        do{
            System.out.println("Enter number");
            number = sc.nextInt();

            if(number % 2 == 0) {
                evensum+=number;
            } else {
            oddsum += number;
            }
            System.out.println("Enter if continue 1 or no then 0");
            choice =sc.nextInt();
        } while (choice == 1);


        System.out.println("EvenSum is "+ evensum);
        System.out.println("OddSum is "+ oddsum);
    }
}
