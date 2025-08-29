import java.util.*;
public class minimumNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        int minimumNum = num1>num2? num2:num1;
        System.out.println("Minimum number is : " + minimumNum);

        String evenorodd = num1%2==0  ? "Even" : "Odd";

       
        System.out.println(evenorodd +":" +num1);

    }
}
