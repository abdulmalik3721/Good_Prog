import java.util.Scanner;
public class Fabonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int term = sc.nextInt();

        int a=0,b=1;
        for(int i=1;i<=term;i++){
            System.out.println(a + " ");
            int next =a+b;
            a=b;
            b=next;
        }
    }
    
}
