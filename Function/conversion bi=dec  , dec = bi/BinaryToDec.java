import java.util.Scanner;

class BinaryToDec {
    public static void binToDec(int binNum) {
        int pow = 0;
        int decNum = 0;

        System.out.print(binNum);

        while (binNum > 0) {
            int lastDig = binNum %10;
            decNum =  decNum +(lastDig * (int) Math.pow(2, pow));
            pow++;
            binNum =binNum/10;
        }
        System.out.println(" = " + decNum);
   
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Binary Number");
        int n = sc.nextInt();
        binToDec(n);
    }
}