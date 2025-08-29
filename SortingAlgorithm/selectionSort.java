
public class selectionSort extends  bublessort{

    public static void selection(int arr[]) {
        for(int i=0; i<arr.length-1; i++) {
            int minVal= i;
            for(int j=1+i; j<arr.length; j++) {
                
                if(arr[minVal] > arr[j]) {
                    minVal=j;
                }
            }
            int temp=arr[minVal];
            arr[minVal]=arr[i];
            arr[i]=temp;
        }
    }
    public static void main(String arg[]) {
        int arr[]={2,1,4,5,3,6};
        selection(arr);
        // sort(arr);
        arrshow(arr);

    }
}
