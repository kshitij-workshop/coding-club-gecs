package loops;

import java.util.Scanner;

public class Reverse {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int rev = 0;

        while(num > 0) {
            int mod = num % 10;
            rev = rev * 10 + mod;
            num /= 10;
        }

        System.out.println(rev);
    }
}
