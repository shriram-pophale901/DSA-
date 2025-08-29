public class Program_11 {
    public static void sumOf2dArr(int [][]arr){
        int sum1=0;
        int sum2=0;
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                if(i==j){
                    sum1+=arr[i][j];
                }

            }

            for(int j=0; j<arr[i].length; j++){

                if((j==arr[i].length-1 ) || (i==arr.length-1) ){
                    sum2+=arr[i][j];
                }
            }


        }


        System.out.println("The sum of 1st diagonal is:"+sum1);
        System.out.println("The sum of 2nd diagonal is:"+sum2);
    }

    public static void main(String[] args) {
        int [][] arr = ArrayUtility.input2DArray();
        sumOf2dArr(arr);
    }
}
