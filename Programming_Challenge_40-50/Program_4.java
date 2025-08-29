public class Program_4 {
    public static void main(String [] args) {
        MaxAndMin(new int[] {8,2,3,4,4,5});
    }

    public static void MaxAndMin(int[] arr ) {
        int max = arr[0];
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];

            }
            if (arr[i] < min) {
                min = arr[i];
            }

        }
        System.out.println("Max: "+max + "  Min: " + min);
    }
}
