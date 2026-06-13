import java.util.Scanner;

public class Series4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int term = 1;
        int diff = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(term + " ");
            term += diff;
            diff++;
        }
    }
}