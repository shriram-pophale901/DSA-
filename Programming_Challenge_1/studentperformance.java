public class studentperformance {
    public static void main(String[] args) {
        studentScore(81);
    }

    public static void studentScore(int marks) {
        String categories = marks > 80 ? "High":(marks>50? "Moderate" : "Low");
        System.out.println(categories);
    }


}
