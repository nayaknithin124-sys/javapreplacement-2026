import java.util.Scanner;

public class train {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t1=0, t2=0, t3=0;

      
        for (int i = 0; i < 3; i++) {
            t1 += sc.nextInt();
            t2 += sc.nextInt();
            t3 += sc.nextInt();
        }

        int avg1 = t1 / 3;
        int avg2 = t2 / 3;
        int avg3 = t3 / 3;

int max = (avg1 > avg2) ? ((avg1 > avg3) ? avg1 : avg3) : ((avg2 > avg3) ? avg2 : avg3);


        if (max < 70) {
            System.out.println("All trainees are unfit");
        } else {
            if (avg1 == max)
                System.out.println("Trainee Number : 1");

            if (avg2 == max)
                System.out.println("Trainee Number : 2");

            if (avg3 == max)
                System.out.println("Trainee Number : 3");
        }

        sc.close();
    }
}