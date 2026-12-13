import java.util.*;
public class PalindromeNumberDec {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<0){
            System.out.println("Not Palindrome Number");
        }else {
            int orignal = n;
            int rev = 0;

            while (n != 0) {
                int rem = n % 10;
                rev = rev * 10 + rem;
                n /= 10;
            }

            if (orignal == rev) {
                System.out.println("Palindrome Number");
            } else {
                System.out.println("Not Palindrome Number");
            }
        }
    }
}
