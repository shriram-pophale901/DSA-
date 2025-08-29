import java.util.Scanner;

public class ArrayUtility {
    public static int[] getRandomArray(int size){
        int[] arr = new int[size];
        for(int i=0;i<size;i++){
            arr[i]=(int)(Math.random()*100);

        }
        return arr;
    }

    public static int[] inputArray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size = sc.nextInt();
        int arr[] = new int[size];
        System.out.println("Enter the elements of the array");
        for(int i = 0; i<arr.length; i++) {
            arr[i]= sc.nextInt();

        }
        System.out.println("Elements are inserted in the array");
        return arr;
    }
    public static int[][] input2DArray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row of the array");
        int row = sc.nextInt();
        System.out.println("Enter the column of the array");
        int col = sc.nextInt();
        int [][] arr = new int[row][col];
        System.out.println("Enter the elements of the array");
        for(int i = 0; i<row; i++) {
            for(int j = 0; j<col; j++) {
                System.out.print("Enter :");
                arr[i][j]= sc.nextInt();
            }

        }
        System.out.println("Elements are inserted in the array");
        return arr;
    }
}
