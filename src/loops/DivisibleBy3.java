package loops;

import java.util.Scanner;

public class DivisibleBy3 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i=1; i<=n; i++) {
            if(i % 3 == 0)
                continue;
            System.out.println(i);
        }
    }
}
