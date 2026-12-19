package loops;

import java.util.Scanner;

public class DigitSum {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        while(n > 0) {
            int mod = n % 10;
            sum += mod;
            n /= 10;
        }

        System.out.println(sum);
    }
}
