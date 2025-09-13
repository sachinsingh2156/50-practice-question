// // Print the first 100 prime numbers
// public class question18 {
//     public static void main(String[] args) {
//         for(int i = 2; i<=100; i++ ){
//            if(isPrime(i)){
//             System.out.println(i);
//            }
//         }
//     }
//     private static boolean isPrime(int num){
//         for(int i = 2; i <= num/2; i++){
//             if(num % i == 0){
//                 return false;
//             }
//         }
//         return true;
//     }
// }

public class question18 {

    public static void main(String[] args) {
        int count = 0;
        int num = 2;

        while(count <100){
            if(isPrime(num)){
                System.out.print(num+", ");
                count++;
            }
            num++;
        }
    }
    private static boolean isPrime(int num){
        for(int i = 2; i <=Math.sqrt(num); i++){
            if(num % i == 0){
                return false;
            }
        }
        return true;
    }
}