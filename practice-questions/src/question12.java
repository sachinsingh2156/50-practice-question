// Create a function that receives an array of numbers as argument 
// and returns an array containing only the positive numbers
import java.util.*;

public class question12 {
    static Integer[] positiveArr(int arr[]){
        ArrayList<Integer> list = new ArrayList<>();
        
        for(int i : arr){
            if(i >= 0){
                list.add(i); // add only positives
            }
        }

        // Convert ArrayList to Integer[]
        return list.toArray(new Integer[0]);
    }

    public static void main(String[] args) {
        int[] arr = {1, -2, 3, -4, 5, 6, -7, 8, 9, -10};
        
        Integer[] positives = positiveArr(arr);

        System.out.println("Positive numbers: " + Arrays.toString(positives));
    }
}
