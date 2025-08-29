public class reversestring {
   
    // public static String reverseString(String s) {
    //     char[] charArray = s.toCharArray();
    //     int left = 0;
    //     int right = charArray.length - 1;

    //     while (left < right) {
    //         char temp = charArray[left];
    //         charArray[left] = charArray[right];
    //         charArray[right] = temp;
    //         left++;
    //         right--;
    //     }

    //     return new String(charArray);
    // }

    public static String reverseString(String s) {
    String reversed = "";
    for (int i = s.length() - 1; i >= 0; i--) {
        reversed += s.charAt(i); // Each concat creates new String
    }
    return reversed;
}


    public static void main(String[] args) {
        String str = "hello";
        String reversed = reverseString(str);
        System.out.println("Original: " + str);
        System.out.println("Reversed: " + reversed);
    }
}
