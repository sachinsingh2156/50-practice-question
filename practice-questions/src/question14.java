// Print the first 10 Fibonacci numbers without recursion

import java.util.Scanner;

public class question14 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        int num1 = 0;
        int num2 = 1;
        int fibo = 0;
        if (num<1) {
            System.out.println("Invalid Input");
        }else if(num == 1){
            System.out.println(num1);
        } else{
            System.out.println(num1);
            System.out.println(num2);
            for(int i = 2; i < num; i++){
                fibo = num1 + num2;
                System.out.println(fibo);
                num1 = num2;
                num2 = fibo;
            }
        }
        sc.close();

    }

}
