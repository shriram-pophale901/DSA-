public class Switch {
    public static void main(String[] args) {
        int a = 2;
        int b = 3;
        int choice = 1;
        
        int output = switch(choice) {
            case 1 -> a+b; 
            case 2 -> a-b; 
            case 3 -> a*b; 
            case 4 -> a/b;  
            default -> 0;
        };


        int month =7;
        int days = switch (month) {
        case 1, 3, 5, 7, 8, 10, 12 -> 31;
        case 4, 6, 9              -> 30;
        case 2                    -> 28;
        default                   -> 0;
};
        System.out.println(output +" " +days);
    }
}
