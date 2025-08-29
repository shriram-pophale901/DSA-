import java.util.Scanner;

class linear{
    public static void main(String args[]){
        int num[]={1,2,3,14,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20};

        Scanner sc = new Scanner(System.in);
        int target=sc.nextInt();
        int result = linearSearch(num, target);

        if(result!=-1){
            System.out.println(" Element is found  "+result);
        }

        else{
            System.out.println("Element is not found");
        }
    }

    public static int linearSearch(int num[],int target){
            int step=0;
            for(int i=0; i<num.length; i++){
                step++;
                if (num[i]==target) {
                    System.out.println("Totle step to search"+step);
                    return i;
                }
            }
        return -1;
    }
}
