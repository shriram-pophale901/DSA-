
import  java.util.*;

class arrayUserInput {
    public static void main(String aegs[]) {
        Scanner sc = new Scanner(System.in);
        
        int arr[] []=new int[2][2];
        int row=arr.length;       int col=arr[0].length;

            arr[0]=new int [2];

        for(int i=0; i<row; i++) {
            for(int j=0; j<col; j++) {
                arr[i][j]=sc.nextInt();
            }
        }

         for(int i=0; i<row; i++) {
            for(int j=0; j<col; j++) {
                System.out.print(arr[i][j] +" ");
            }
            System.out.println("");
        }
        

    }
}