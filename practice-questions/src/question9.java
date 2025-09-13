// Create a function that will convert from Fahrenheit to Celsius

import java.util.Scanner;

public class question9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the temperature in Fahrenheit : ");
        double temp = sc.nextDouble();
        double celsius = (temp - 32) * 5/9;
        System.out.println("The temperature in celsius = "+celsius);
        sc.close();
    }
    
}
