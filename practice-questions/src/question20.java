// Rotate an array to the left 1 position

import java.util.Arrays;

public class question20 {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8,9,0};
        
        int temp = arr[0];
        for (int i = 0; i < arr.length-1; i++){
            arr[i] = arr[i+1];
        }
        arr[arr.length-1] = temp;
        System.err.println(Arrays.toString(arr));
    }
}
