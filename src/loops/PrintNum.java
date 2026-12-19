package loops;

import java.util.Scanner;

public class PrintNum {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        do{
            System.out.println(n);
            n--;
        } while(n > 0);
    }
}
