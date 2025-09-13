// Create a function that will return a Boolean specifying if a number is prime

import java.util.Scanner;

public class question16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();

        System.out.println(isPrime(num));
        sc.close();
    }
    private static boolean isPrime(int num){
        for(int i = 2; i <=num/2; i++){
            if(num%i == 0){
                return false;
            } 
        }
        return true;
    }
}
