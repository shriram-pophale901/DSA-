public class Program_7 {
    public static boolean isPalindrome(int [] arr) {
        int n = arr.length;
        for(int i = 0 ; i<n/2; i++) {
            if(arr[i] !=arr[n-1-i] ) {
                return false;
            }
        }
        return true;
    }

    public static void main(String [] args) {
        boolean isPalidrome = isPalindrome(new int[]{1,2,1,3});
        if(isPalidrome) {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }

}
