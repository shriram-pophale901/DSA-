public class factor {
    public static void  fact(int n) {
        int fact1= 1;
        for (int i =n;i>=1; i--) {
            fact1=fact1*i;
            
        }
        System.out.println(fact1);
    }
    public static void main(String[] args) {
        fact(5);
    }
}
