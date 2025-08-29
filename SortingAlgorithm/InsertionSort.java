public class InsertionSort extends bublessort {


    public static void inSort(int arr[] ) {
        for(int i=1; i<arr.length; i++) {
            int curr =arr[i];
            int prev =i-1;
            while(prev>=0 && arr[prev]>curr) {
                arr[prev+1]=arr[prev];
                prev--;
            }
            arr[prev+1]=curr;
        }
    }

    public static void main(String[] args) {
        int arr [] = {3,2,1,4,5,6};
        inSort(arr);
        arrshow(arr);

    }
}
