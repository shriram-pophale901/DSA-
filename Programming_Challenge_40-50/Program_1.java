//Sum And Average of element in Array


class Program_1 {
    public static void main(String [] args){
        int arr[] = ArrayUtility.getRandomArray(4);
        ArrayDisplay.display(arr);
        sumAndAveOfArray(arr);
    }
    public static void sumAndAveOfArray(int[] arr){
        int sum = 0;
        float ave = 0;
        for(int i = 0; i<arr.length; i++) {
            sum += arr[i];
        }
        ave = (float)sum/arr.length;
        System.out.println("The sum is " + sum);
        System.out.println("The average is " + ave);
    }


}