import java.util.Scanner;

public class CheckStrongNumber {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if(n==0){
            System.out.println("Strong Number");
            return;
        }

        int original = n;
        int sum = 0;

        while(n!=0){
            int rem = n%10;
            int fact = 1;
            for(int i=1;i<=rem;i++){
                fact *= i;
            }
            sum += fact;
            n/=10;
        }

        if(sum == original){
            System.out.println("Strong Number");
        }
        else{
            System.out.println("Not a Strong Number");
        }
    }
}
