// Calculate 10!

import java.util.Scanner;

public class question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int result = 1;
        if(n == 0 || n == 1){
            result = 1;
        } else {
            for(int i = 2; i <= n; i++){
                result *= i;
            }
        }
        System.out.println("Factorial = "+result);
        sc.close();
    }
    
}
