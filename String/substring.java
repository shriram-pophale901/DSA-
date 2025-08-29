public class substring{


    public static  String suString( String str, int start , int end){
        String substr = "";
        for(int i=start; i<end; i++) {
            substr+=str.charAt(i);
        }
        return substr;
    }
    public static void main(String args[]) {
        String str ="Pophale";
    //    System.out.println( str.substring(1,5));

    Integer a = 10;
    System.out.println(a.toString());
    System.out.println(a.TYPE);

    StringBuilder sb= new StringBuilder();
    for(char ch='a'; ch<='z'; ch++) {
        sb.append(ch);
    }
    System.out.println(sb.length());


        // System.out.println(suString("Shriram",1,3));

    }
}