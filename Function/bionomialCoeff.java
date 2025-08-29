public class bionomialCoeff {

    public static int factorial_1(int n) {
        int f=1;
        for(int i=1; i<=n; i++) {
            f=f*i;
        }
        return f;
        
    }

    public static int factorial_2(int r) {
        int f=1;
        for(int i=1; i<=r; i++) {
            f=f*i;
        }
        return f;
        
    }

    public static int factorial_3(int n, int r ) {
        int f=1;
        for(int i=1; i<=(n-r); i++) {
            f=f*i;
        }
        return f;
    }

    public static int  BinoCoeff(int n, int r) {
        int a=factorial_1(n);
        int b = factorial_2(r);
        int c = factorial_3(n,r);

        int result =a/(b*c);
        return result;
    }

    public static void main(String[] args) {
        System.out.println(BinoCoeff(5, 2));
    }
}
