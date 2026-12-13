import java.util.Scanner;

public class CountFactorsOfNumber {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;

        if(n<=0){
            System.out.println("Invalid Input");
            return;
        }

        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }

        System.out.println(count);
    }
}
