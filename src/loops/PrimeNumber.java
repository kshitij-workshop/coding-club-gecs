package loops;

import java.util.Scanner;

public class PrimeNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        boolean isPrime = true;

//        for(int i=2; i<num; i++) {
//            if(num % i == 0) {
//                isPrime = false;
//                System.out.println("Not a prime number");
//                break;
//            }
//        }

        for(int i=2; i<=Math.sqrt(num); i++){
            if(num % i == 0){
                isPrime = false;
                System.out.println("Not a prime number");
                break;
            }
        }
        if(isPrime) {
            System.out.println("Num is a prime number");
        }
    }
}
