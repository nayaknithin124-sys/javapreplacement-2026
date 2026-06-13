import java.util.Scanner;

public class Student {
    String name;
    String usn;
    int marks;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] s = new Student[n];

        for (int i = 0; i < n; i++) {
            s[i] = new Student();

            System.out.print("Name: ");
            s[i].name = sc.nextLine();

            System.out.print("USN: ");
            s[i].usn = sc.nextLine();

            System.out.print("Marks: ");
            s[i].marks = sc.nextInt();
            sc.nextLine();
        }

        System.out.println("\nStudent Details");

        for (int i = 0; i < n; i++) {
            System.out.println("Name: " + s[i].name);
            System.out.println("USN: " + s[i].usn);
            System.out.println("Marks: " + s[i].marks);
        }

        sc.close();
    }
}