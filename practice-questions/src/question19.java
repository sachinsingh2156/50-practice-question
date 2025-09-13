// Create a function that will return in an array the first “p” prime numbers greater than “n”
import java.util.*;

public class question19 {
    public static void main(String[] args) {
        int n = 35;   // start after this number
        int p = 5;    // how many primes you want

        int[] result = primesAfterN(n, p);

        System.out.println("First " + p + " primes greater than " + n + ":");
        System.out.println(Arrays.toString(result));
    }

    // Function to return first p primes greater than n
    public static int[] primesAfterN(int n, int p) {
        int[] primes = new int[p];
        int count = 0;
        int num = n + 1;

        while (count < p) {
            if (isPrime(num)) {
                primes[count] = num;
                count++;
            }
            num++;
        }
        return primes;
    }

    // Prime check
    private static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}

