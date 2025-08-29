// Mearge Two sorted array in new array

public class Program_8 {
    public static int[] merge1(int[] arr1 , int [] arr2) {
        int lenArr1 = arr1.length;
        int lenArr2 = arr2.length;

        int size = (lenArr1 + lenArr2);
        int [] mergArr = new int [size];
        int i=0, j=0 , k=0 ;

        while(i < lenArr1 || j < lenArr2) {

            if( j== lenArr2 || ( i<lenArr1 && arr1[i] < arr2[j])) {
                mergArr[k] = arr1[i];
                i++;
                k++;
            }
            else {
                mergArr[k] = arr2[j];
                j++;
                k++;
            }
        }

        return mergArr ;
    }

    public static void main(String[] args) {
        int [] newArr = merge1(new int[]{1,12,13}, new int[]{5,6,7,8,9,10});
        ArrayDisplay.display(newArr);
    }

}
