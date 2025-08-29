public class AbsoluteNumber {
    public static void main(String [] Args){
        System.out.println(absolutevalue(-88));
    }

    public static int absolutevalue(int num) {
        return num>=0 ? num : -num;
    }
}
