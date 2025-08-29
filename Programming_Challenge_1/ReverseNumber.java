public class ReverseNumber {
    public static int RevNum(int num) {
        int reverse = 0;
        int i=0;
        while(num>0){
            int digit = num%10;
            reverse = reverse*10 + digit;
            num/=10;
        }


        return reverse;
    } 
    public static void main(String[] args) {
        System.out.println(RevNum(123));
    }
}
