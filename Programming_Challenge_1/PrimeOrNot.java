public class PrimeOrNot {
    public static String checkPrime(int num) {
        
            for(int i =2; i<num; i++){
            if(num%i == 0) {
                return " Not Prime";
            }
        }
        
        
 
        return "Prime";
    }


    public static void main(String [] args) {
        System.out.println(checkPrime(2));

    }
}
