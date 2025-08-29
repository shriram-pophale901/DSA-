public class Calculator {

   public static void main(String [] args) {
   clacu obj= new clacu();
   int c=obj.add(1,3);
   System.out.println(c);
   }
}

class clacu {
   int num1;
   int num2;

   public int  add(int a, int b) {


      return a+b;

   }
}