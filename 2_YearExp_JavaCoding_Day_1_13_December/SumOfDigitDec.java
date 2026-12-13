import java.util.Scanner;

public class SumOfDigitDec {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        n = Math.abs(n);
        int sum = 0;

        while(n!=0){
            int rem = n%10;
            sum += rem;
            n/=10;
        }

        System.out.println(sum);
    }
}
