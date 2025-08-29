public class linearSearch {
    public static int linearSearch_1(int number[] ,int key) {
        for(int i=0; i<=number.length; i++) {
            if(number[i]==key) {
                return i;
            }
        }
        return -1;
      
    }
    public static void main(String[] args) {
        int number[] = {10,20,30,40,50,60,70};
        int key = 40;
        int index = linearSearch_1(number, key);
        if (index==-1) {
            System.err.println("No data found");
        }
        else{
            System.out.println(index);
        }
    }
}
