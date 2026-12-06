/*
 * Module 3 build: math utilities. Run:  java MathUtils.java
 * Fill in each TODO until every line says PASS. AI and autocomplete off.
 */
public class MathUtils {

    // only check divisors up to the square root of n
    static boolean isPrime(int n) {
        // TODO
        return false;
    }

    // Euclid: gcd(a, b) = gcd(b, a % b), and gcd(a, 0) = a
    static int gcd(int a, int b) {
        // TODO
        return 0;
    }

    // 20! needs a long. Try it with int first and watch the test fail.
    static long factorial(int n) {
        // TODO
        return 0;
    }

    // base to the power exp, with a loop. No Math.pow.
    static long power(int base, int exp) {
        // TODO
        return 0;
    }

    // 12321 -> true, without converting the number to a String
    static boolean isPalindrome(int n) {
        // TODO
        return false;
    }

    // 9875 -> 9 + 8 + 7 + 5 = 29
    static int digitSum(int n) {
        // TODO
        return 0;
    }

    // average(4, 8, 15, 16) -> 10.75
    static double average(int... nums) {
        // TODO
        return 0;
    }

    public static void main(String[] args) {
        check("isPrime(29)", isPrime(29), true);
        check("isPrime(1)", isPrime(1), false);
        check("isPrime(2)", isPrime(2), true);
        check("isPrime(91)", isPrime(91), false);
        check("isPrime(2147483647)", isPrime(2147483647), true);

        check("gcd(84, 36)", gcd(84, 36), 12);
        check("gcd(17, 5)", gcd(17, 5), 1);
        check("gcd(9, 0)", gcd(9, 0), 9);

        check("factorial(0)", factorial(0), 1L);
        check("factorial(5)", factorial(5), 120L);
        check("factorial(20)", factorial(20), 2432902008176640000L);

        check("power(2, 10)", power(2, 10), 1024L);
        check("power(7, 0)", power(7, 0), 1L);
        check("power(3, 20)", power(3, 20), 3486784401L);

        check("isPalindrome(12321)", isPalindrome(12321), true);
        check("isPalindrome(1231)", isPalindrome(1231), false);
        check("isPalindrome(7)", isPalindrome(7), true);

        check("digitSum(9875)", digitSum(9875), 29);
        check("digitSum(0)", digitSum(0), 0);

        check("average(4, 8, 15, 16)", average(4, 8, 15, 16), 10.75);
        check("average(5)", average(5), 5.0);
    }

    static void check(String call, Object got, Object expected) {
        boolean ok = (got instanceof Double g && expected instanceof Double e)
                ? Math.abs(g - e) < 1e-9
                : got.equals(expected);
        System.out.println((ok ? "PASS  " : "FAIL  ") + call + " -> " + got + (ok ? "" : "   (expected " + expected + ")"));
    }
}
