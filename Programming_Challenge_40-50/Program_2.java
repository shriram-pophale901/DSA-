// how many times element repeate in array check
import java.util.Scanner;

public class Program_2 {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number for search its occurance");
        int num = sc.nextInt();
        int [] arr = ArrayUtility.inputArray();
        ArrayDisplay.display(arr);

        System.out.println(num+" occurance  at "+NoOfOcc(arr,num)+" time");
    }
    public static int NoOfOcc(int [] arr, int n) {
       int i = 0;
       int occ =0;
        while(i < arr.length){
            if(arr[i] == n) {
                occ++;
//                System.out.print("At index : "+i +" ");
            }
            i++;
        }
        return occ;
    }
}
