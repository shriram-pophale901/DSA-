class human {
    private int age ;
    private String name ;

    public int getAge() {
        return age;
    }

    public void setAge(int a, String n){
        age=a;
        name=n;
    }

    public String getName(){
        return name;
    }

    // public void setName(String n) {
    //     name =n;
    // }

}
public class encap {
    public static void main(String []args) {
        
        System.out.println("-----------------------------");

        human objHuman=new human();
        objHuman.setAge(21,"Ram Pophale");
        

        System.out.println(objHuman.getName() +":"+ objHuman.getAge());
        System.out.println("-----------------------------");
    }
}
