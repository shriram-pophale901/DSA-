public class digonal {
    public static int diagonalDifference(int[][] arr) {
        int n = arr.length;
        System.out.println(n);
        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < n; i++) {
            primarySum = primarySum + arr[i][i];              // Primary diagonal
            secondarySum = secondarySum + arr[i][n - 1 - i];   // Secondary diagonal
        }

        int diff = primarySum - secondarySum;
        System.out.println(diff);

        // Custom absolute value logic (without Math.abs)
        if (diff < 0) {
            diff = -diff;
            System.out.println(diff);
        }

        return diff;
    }

    // Test the function
    public static void main(String[] args) {
        int[][] matrix = {
            {11, 2, 4},
            {4, 5, 6},
            {10, 8, -12}
        };

        int result = diagonalDifference(matrix);
        System.out.println("Diagonal Difference: " + result);
    }


}
