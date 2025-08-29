package inhertance;
import java.util.Scanner;
class calc
{
    public int add(int n1,int n2)
    {
        System.out.print("Sum of a & b is :");
        return n1+n2;

    }
}

class advcalc extends calc
{
    public int add1(int n1,int n2)
    {
        return n1+n2+1;
    }
}

public class overriding {
    public static void main(String[] args) {
        advcalc objAdvcalc = new advcalc();

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum =objAdvcalc.add(a,b);

        System.out.println(sum);
    }
}
