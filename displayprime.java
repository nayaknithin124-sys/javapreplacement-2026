import java.util.Scanner;

class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int count = 0, num = 2;

        while(count < n) {
            int flag = 1;

            for(int i = 2; i < num; i++) {
                if(num % i == 0) {
                    flag = 0;
                    break;
                }
            }

            if(flag == 1) {
                System.out.print(num + " ");
                count++;            }

            num++;
        }
    }
}