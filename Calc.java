public class Calc {
    public static void main(String[] args) {
        // write a prgoram to build a calculator
        // take two variables
        // take an another variable operation

        // oper = 1 -> add
        // oper = 2 -> subt
        // oper = 3 -> mul
        // oper = 4 -> div
        // oper = 5 -> modulo

        // int num1 = 19;
        // int num2 = 91;

        // int op = 1;

        // if(op == 1) {
        //     int add = num1+num2;
        //     System.out.println("Addition of " + num1 + " + " + num2 + " is " + add);
        // } else if(op == 2) {
        //     int sub = num1 - num2;
        //     System.out.println(sub);
        // } else if(op == 3) {
        //     int mul = num1 * num2;
        //     System.out.println(mul);
        // } else if(op == 4) {
        //     int div = num1 / num2;
        //     System.out.println(div);
        // } else if(op == 5) {
        //     int mod = num1 % num2;
        //     System.out.println(mod);
        // } else {
        //     System.out.println("Please enter a no b/w 1-5");
        // }


        int num1 = 90;
        int num2 = 8;

        int op = 12;

        switch(op) {
            case 1:
                System.out.println(num1 + num2);
                break;
            case 2:
                System.out.println(num1 - num2);
                break;
            case 3:
                System.out.println(num1 * num2);
                break;
            case 4:
                System.out.println(num1 / num2);
                break;
            case 5:
                System.out.println(num1 % num2);
                break;
            default:
                System.out.println("Please enter a no b/w 1-5");
        }


        
    }
    
}
