import java.util.Scanner;

public class isPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");

        int num=sc.nextInt();
        boolean isPrime=true;

        for(int i=2;i<=num/2;i++){
            if(num%i==0){
                isPrime=false;
            }

        }
        if(isPrime){
            System.out.println("prime");
        }

        else{
            System.out.println("not a prime");
        }

        
    }
    
    
    
}
