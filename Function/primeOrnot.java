public class primeOrnot {
    public static boolean  primeornot(int n) {
        
        for(int i=2 ; i<=n-1; i++) {
           
            if(n%i==0){
            return false;
            }
        }
        return true;
    }

    public static void main(String arg[]){
        System.out.println("It is  "+primeornot(10));
    }
}
