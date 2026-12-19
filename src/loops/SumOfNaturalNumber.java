package loops;

import java.util.Scanner;

public class SumOfNaturalNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;

//        int i = 1;
//
//        while(i <= n) {
//            sum += i;
//            i++;
//        }
        while(n > 0) sum += n--;



        System.out.println("sum is: " + sum);
    }
}
