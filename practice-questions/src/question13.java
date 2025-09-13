// Find the maximum number in an array of numbers
public class question13 {

    public static void main(String[] args) {
        int[] arr = {6,2,7,2,9,7,1,3,8,0};
        int max = Integer.MIN_VALUE;
        for (int i : arr) {
            if(i > max){
                max = i;
            }
            
        }
        System.err.println(max);
    }
    
}
