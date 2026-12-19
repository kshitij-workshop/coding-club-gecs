package loops;

import java.util.Scanner;

public class DigitMultiply {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int mul = 1;

        while(n > 0) {
            int mod = n % 10;
            mul *= mod;
            n /= 10;
        }

        System.out.println(mul);
    }
}
