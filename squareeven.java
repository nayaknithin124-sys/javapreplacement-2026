public class squareeven {
    public static void main(String[] args) {
        for (int i = 2; i <= 10; i+=2) {
            if (i % 2 == 0) {
                System.out.println("Square of " + i + " is " + (i * i));
            }
        }
    }
    
}
