public class abcde {
    public static void main(String[] args) {
        int n = 5;

        for (int i = n; i >= 1; i--) {

            // Left part
            for (int j = 0; j < i; j++) {
                System.out.print((char)('A' + j));
            }

            if (i == n) {
                // First row
                for (int j = i - 2; j >= 0; j--) {
                    System.out.print((char)('A' + j));
                }
            } else {
                // Spaces
                int spaces = 2 * (n - i) - 1;
                for (int s = 0; s < spaces; s++) {
                    System.out.print(" ");
                }

                // Right part
                for (int j = i - 1; j >= 0; j--) {
                    System.out.print((char)('A' + j));
                }
            }

            System.out.println();
        }
    }
}