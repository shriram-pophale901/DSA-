public class subArray {
    public static void sub(int arr[]) {
        for(int  i=0; i<arr.length; i++) {
            for(int j=i+1; j<arr.length; j++){
                System.out.print(arr[i] +" ");
            }
            

        }
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        sub(arr);
    } 
}
