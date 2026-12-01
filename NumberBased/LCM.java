package NumberBased;

import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = Math.abs(sc.nextInt());

        System.out.print("Enter second number: ");
        int b = Math.abs(sc.nextInt());

        if (a == 0 || b == 0) {
            System.out.println("LCM = 0");
        } else {
            int lcm = Math.max(a, b);

            while (true) {
                if (lcm % a == 0 && lcm % b == 0) {
                    break;
                }
                lcm++;
            }

            System.out.println("LCM = " + lcm);
        }
    }
}
