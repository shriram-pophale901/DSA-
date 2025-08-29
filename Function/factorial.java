import java.util.*;

public class factorial {
    public static double factorial_a(double a) {
        int f=1;
        for(int i=1; i<=a; i++) {
            f=f*i;
        }
            return f;

    }

    public static int factorial_a(int n) {
        int f=1;
        for(int i=1; i<=n; i++) {
            f=f*i;
        }
            return f;

    }

    public static void main(String arg[]) {
        // Scanner sc =new Scanner(System.in);
        // System.out.println("ENter number : ");
        // int n = sc.nextInt();
        System.out.println(factorial_a(22.45));
    }
}
