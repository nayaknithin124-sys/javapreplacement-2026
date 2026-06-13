import java.util.Scanner;

public class Series5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int count = 0;
        int num = 1;

        while (count < n) {
            if (num % 4 != 0) {
                System.out.print(num * num + " ");
                count++;
            }
            num++;
        }
    }
}