
import java.util.Scanner;

public class MonthOfYear {
    public static void main(String[] args) {
        System.out.println(MonthOfYear());
    }

    public static String MonthOfYear() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int month = sc.nextInt();
 
        String monthName = switch(month) {
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";  
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "October";
            case 11-> "November";
            case 12,13,23,132 -> "December";

            default -> "invalid";
        };
        return monthName;
    }
}
