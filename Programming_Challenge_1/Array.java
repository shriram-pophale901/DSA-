
public class Array {
    public static void main(String [] args) {
        // int[] arr = {1, 2, 3, 4, 5};
        
        // System.out.println(arr[3]);
        // arr[3]=44;
        // System.out.println(arr[3]);
        // for (int i = 0; i < arr.length; i++) {
        //     Object elem = arr[i];
        //     System.out.print(elem);
            
        // }


        int [][] arr2 =new int[2][1];

        arr2[0]=new int[2];
        arr2[1]=new int[3];

        // System.out.println(arr2[0].length);
        // System.out.println(new int[] {1, 2, 3, 4});

        
        printSum(new int[] { 4, 5, 6 });

        

        
        int [][] newAray = {{1,2,3},{4,5,6,7},{8,9,10,11,12}};

        for (int i = 0; i < newAray.length; i++) {
            for(int j =0; j<newAray[i].length; j++) {
                System.out.print(newAray[i][j]+" ");

            }
            System.out.println();
        }

        // System.out.println(newAray[1]);


        // arr2[0][1]=3;
        // System.out.println(arr2[0][1]);
            
    }

   
    public static void printSum(int[] numbers) {
        int sum = 0;
        for (int num : numbers) sum += num;
        System.out.println("Sum: " + sum);
    }

    

}
