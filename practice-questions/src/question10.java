// Calculate the sum of numbers in an array of numbers
public class question10 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int result = 0;

        for (int i: arr){
            result+= i;
        }
        System.out.println("Result = "+result);

    }
    
}
