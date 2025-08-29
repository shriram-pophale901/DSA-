import java.util.Scanner;

class incomeTax {
    public static void main (String arg[]){
        Scanner sc = new Scanner(System.in);
        float income = sc.nextFloat();
        int tax;

        if(income < 500000) {
            System.out.println("tax 0%");
            tax = 0;

        } else if (income > 500000 || income<1000000){
            System.out.println("TAx 20%");
            tax =(int)(income*0.2);

        }else {
            System.out.println("Tax 30%");
            tax = (int )(income * 0.3);

        }
        System.out.print(tax);


    }
}