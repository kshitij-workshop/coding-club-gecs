package loops;

import java.util.Scanner;

public class Table {
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int count = 0;

        while(count < 10) {
            System.out.println(++count * num);
        }
    }
}
