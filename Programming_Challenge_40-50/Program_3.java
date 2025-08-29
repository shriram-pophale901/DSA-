// find array is sorted or not

public class Program_3 {
    public static boolean checkArraySort(int [] arr) {

        if(arr[0] < arr[1]){
            for(int i =1; i<arr.length; i++ ){
                if(arr[i] < arr[i-1]) {
                    return false;
                }
            }
        }
        else{
            for(int i =1; i<arr.length; i++ ){
                if(arr[i] > arr[i-1]) {
                    return false;
                }
            }
        }

        return true;
    }
    public static void main(String [] args) {
        boolean sortOrNot =checkArraySort(new int[]{1,2,3,4});
        if(sortOrNot){
            System.out.println("Sorted array");
        }
        else {
            System.out.println("Not sorted array");
        }
    }
}
