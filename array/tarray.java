package array;
import inhertance.overriding;
import java.util.calc;

public class tarray {
    public static void main(String [] args) 
    {
        int num[][]=new int[3][3];
        num[0][0]=1;
        // num[0][1]=1;
        // num[1][0]=1;
        // num[0][2]=1;
        // num[2][0]=1;
        num[1][1]=1;
        // num[1][2]=1;
        // num[2][1]=1;
        num[2][2]=1;
        
        for(int i=0; i<3;i++) 
        {
            for(int j=0;j<3;j++) {
                System.out.print(num[i][j]+ " ");
            }
            System.out.println();

            arrr obj1 = new arrr();
            overriding obj2 = new overriding();
            calc obj3 = new calc();
        }
    }
    
}
