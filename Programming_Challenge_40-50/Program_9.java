//search Element in 2D array

public class Program_9 {
    public static boolean SearchNum(int[] [] arr,int num){
        for(int i = 0;  i<arr.length;i++){
            for(int j = 0;  j<arr[i].length;j++){
                if(arr[i][j] == num){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[][] arr = {{1,2,3,4},{2,3,5,7}};
        System.out.println(SearchNum(arr,10));
    }
}
