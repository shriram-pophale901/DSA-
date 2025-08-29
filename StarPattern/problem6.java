public class problem6 {
    public static void main(String arg[]){
        char ch ='!';
        for(int line = 1; line<6; line++){
            for(int chr = 1; chr <=line; chr++) {
                System.out.print(ch +" ");
                ch++;
            }
            System.out.println();
        }
    }
}
