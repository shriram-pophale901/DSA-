import java.util.Scanner;

public class problme3 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt() ;
        int k =1;
        do{
            for( int i =2; i<=num; i++){
            System.out.print(i+ " ");
            i++;
        }
        System.out.println();

        for(int j=1; j<=num; j++){
            System.out.print(j+" ");
            j++;
        }
        
        System.out.println();
        k++;

        } while(k<=2);
        
        
    }
}
