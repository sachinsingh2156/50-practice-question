// Calculate the sum of digits of a positive integer number
public class question17 {
    public static void main(String[] args) {

        int inputNumber = 123456;
        int num = inputNumber;

        int digit = 0;
        int digitSum = 0;
        while(num != 0){
            digit= num % 10;
            digitSum += digit;
            num /= 10;
        }
        System.out.printf("The sum of the digit of %d = %d",inputNumber, digitSum );
       

    }
    
}
