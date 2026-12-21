package loops;

import java.util.Scanner;

public class EvenOddSum {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int evenSum = 0;
        int oddSum = 0;

        while(num > 0) {
            int mod = num % 10;
            if(mod % 2 == 0)
                evenSum += mod;
            else oddSum += mod;

            num /= 10;
        }

        System.out.println("Even Sum: " + evenSum);
        System.out.println("Odd Sum: " + oddSum);
    }
}
