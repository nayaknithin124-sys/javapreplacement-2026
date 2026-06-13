import java.util.Scanner;
public class oddnum {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter num");
int n=sc.nextInt();
int i;
for( i=1;i<=n;i+=2){
if(i%2==1)
{
    System.out.println("odd num" + i);
}
}
    }
}


