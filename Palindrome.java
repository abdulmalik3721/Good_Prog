import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number for palindrome");
        int num=sc.nextInt();

        int original=num;
        int rev=0;
        while(num>0){
            int remainder=num%10;
            rev=rev*10+remainder;
            num/=10;
        }
        if(original==rev){
            System.out.println("palindrome exists");
        }
        else{
            System.out.println("Palindrome doesn't exist");
        }
       
    }

}
