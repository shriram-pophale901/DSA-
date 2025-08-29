public class Program_10 {

    public static int sum(int[][] arr) {
        int sum = 0;
        for (int i =0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                sum += arr[i][j];
            }
        }
        return sum;
    }
    public static double ave(int [][] arr ) {
        int row = arr.length;
        int col = arr[0].length;
        double size = (row*col);
        return sum(arr)/size;

    }

    public static void main(String [] args) {
        int [][]arr =ArrayUtility.input2DArray();


        int sum = sum(arr);
        System.out.println("Sum is :"+sum);

        int len = arr.length;

        double ave = ave(arr);
        System.out.println("Average is :"+ave);
    }
}
