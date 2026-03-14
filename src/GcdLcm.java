import java.util.*;

public class GcdLcm {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any 2 numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int x = a;
        int y = b;

        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }

        int gcd = a;
        int lcm = (x * y) / gcd;

        System.out.println("GCD of " + x + " and " + y + " is " + gcd);
        System.out.println("LCM of " + x + " and " + y + " is " + lcm);
    }
}