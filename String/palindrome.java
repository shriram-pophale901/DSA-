class palindrome {

    public static boolean ispalindrome(int num) {
        // int newNum = reverse(num);

        // int n= str.length();
        // for(int i=0; i<n/2; i++){
        //     if(str.charAt(i)!=str.charAt(n-1-i)){
        //         return false;
        //     }
        
        // }
        return num== reverse(num); 
    }

    public static int reverse(int num){
        int newNum=0;
        while(num>0) {
            int digit = num % 10;
            newNum= newNum*10+ digit;
            num/=10;
        }
        return newNum;
    }
    
    public static void main(String[] args) {
        String str ="raar";
        System.out.println(str.substring(0,4));

        System.out.println(ispalindrome(121));

      
        
    }
}