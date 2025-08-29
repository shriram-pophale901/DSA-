public class Program_5 {
    public static int[] deleteEleArr(int[] arr, int delEle){
        int occ =Program_2.NoOfOcc(arr,delEle);
        int size = arr.length-occ;
        int [] newArr = new int[size];

        int i=0, j=0;
        while(i<arr.length){
            if(arr[i]!=delEle){
                newArr[j++]=arr[i];

            }
            i++;


        }

        return newArr;
    }

    public static void main(String[] args) {
        ArrayDisplay.display(deleteEleArr(new int[]{1,2,3,4,2},2));
    }
}
