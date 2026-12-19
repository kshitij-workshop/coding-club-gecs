package loops;

import java.util.Scanner;

public class LargestOfThree {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.print("Enter first Number: ");
        a = sc.nextInt();
        System.out.print("Enter second number: ");
        b = sc.nextInt();
        System.out.print("Enter third number: ");
        c = sc.nextInt();

        int largest;

        largest = (a >=b && a >= c) ? a : (b >= a && b >= c) ? b : c;

//        if(a >= b && a >= c) largest = a;
//        else if(b >= a && b >= c) largest = b;
//        else largest = c;

        System.out.print(largest + " is the largest number");
    }
}
