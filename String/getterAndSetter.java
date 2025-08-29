
import java.util.Scanner;




class getterAndSetter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Pen obj = new Pen();
        System.out.println("Enter Color");
        obj.setColor(sc.nextLine());
        System.out.println("Enter tip value");
        obj.setTip(sc.nextInt());

        System.out.println("Color : "+obj.getcolor());
        System.out.println(" Tip :"+obj.getTip());
    }
}
 class Pen {
    private  String color ;
    private  int tip;

    String getcolor(){
        return this.color;
    }

    int getTip() {
        return this.tip;
    }

    void  setColor(String newColor) {
        this.color=newColor;
    }

    void setTip(int tip) {
        this.tip=tip;
    }

 }
