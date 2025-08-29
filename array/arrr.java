package array;
class student {
    String name ;
    int roll;
    int marks;
}
public class arrr {
    public static void main(String []args) 
    {
        student s1=new student();
        s1.name="ram";
        s1.roll=25;
        s1.marks=100;

        // System.out.println(s1.name+":"+s1.roll+":"+s1.marks);
        // System.out.println();

        student s2= new student();
        s2.name="shubham";
        s2.roll=26;
        s2.marks=102;

        // System.out.println(s2.name+":"+s2.roll+":"+s2.marks);
        // System.out.println();

        student s3= new student();
        s3.name="rahul";
        s3.roll=27;
        s3.marks=120;

        // System.out.println(s3.name+":"+s3.roll+":"+s3.marks);
        // System.out.println();

        student s4= new student();
        s4.name="pophale";
        s4.roll=28;
        s4.marks=200;

        // System.out.println(s4.name+":"+s4.roll+":"+s4.marks);


        student std[]= new student[4];
        std[0]=s1;
        std[1]=s2;
        std[2]=s3;
        std[3]=s4;

        // for (int i=0;i<std.length; i++) {
        //     System.out.println(std[i].name +":"+ std[i].roll+":"+ std[i].marks);
        // }

        for (student stud : std) {
            System.out.println(stud.name+"  : "+stud.roll+"  : "+stud.marks) ;    
        }



    }
    
}
