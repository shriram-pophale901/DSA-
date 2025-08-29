package Exercise;
import java.util.Scanner;

class add {
    public int add(int a, int b){
        return a+b;
    }
}
class mult extends add{
    public int mult(int a, int b){
        return a*b;
    }
}
class subs extends add{
    public int subs(int a, int b){
        return a-b;
    }
}

class divi extends add{
    public int divi(int a, int b){
        return a/b;
    }
}

public class mal {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number 1");
        int a = sc.nextInt();
        System.out.println("Enter b number 1");
        int b = sc.nextInt();

        System.out.println("Enter the Your choice to perform operation");
        System.out.println("1) Addition \n 2) Substration \n 3) Multiplication \n 4) Dividation");

        add objAdd = new add();
        subs objSubs = new subs();
        mult objMult = new mult();
        divi objDivi = new divi();

        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                int ad=objAdd.add(a, b);
                System.out.println(ad);
                break;

            case 2:
                int sub=objSubs.subs(a, b);
                System.out.println(sub);
                break;

            case 3:
                int mult=objMult.mult(a, b);
                System.out.println(mult);
                break;

            case 4:
                int divi=objDivi.divi(a, b);
                System.out.println(divi);
                break;
        
            default:
                break;
        }

    }
    
}
