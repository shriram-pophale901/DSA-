public class rough {
    public static void main(String[] args) {
        int arr [][]= new int[2][2];
        arr[0]= new int[2];
    
        arr[0][0]=1;
        arr[0][1]=2;
       

        arr[1]= new int[3];
        arr[1][0]=11;
        arr[1][1]=12;
        arr[1][2]=13;
        
        // System.out.println(arr[0][0]);
        // System.out.println(arr[0][1]);
        // System.out.println(arr[1][0]);
        // System.out.println(arr[1][1]);
        // System.out.println(arr[1][2]);

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length;j++) {
                System.out.print(arr[i][j] +" ");
            }
            System.out.println();
        }
    }
}
