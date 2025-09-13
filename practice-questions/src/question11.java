// Calculate the average of the numbers in an array of numbers
public class question11 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int sum = 0;
        for(int i: arr){
            sum += i;
        }
        float average = sum/arr.length;

        System.out.println("Average = "+average);
    }
}