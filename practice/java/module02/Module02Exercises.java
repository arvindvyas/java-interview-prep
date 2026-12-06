import java.util.Arrays;

/*
 * Module 2 exercises. Run:  java Module02Exercises.java
 * Fill in each TODO until every line says PASS. AI and autocomplete off.
 */
public class Module02Exercises {

    // 15 -> "1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz 11 Fizz 13 14 FizzBuzz"
    static String fizzBuzz(int n) {
        // TODO
        return "";
    }

    // largest value in a non-empty array
    static int max(int[] nums) {
        // TODO
        return 0;
    }

    // reverse IN PLACE: change nums itself, don't create a new array
    static void reverse(int[] nums) {
        // TODO
    }

    // "Interview" -> 4 (a, e, i, o, u, any case)
    static int countVowels(String s) {
        // TODO
        return 0;
    }

    // largest value that is smaller than the max; -1 if there is none
    static int secondLargest(int[] nums) {
        // TODO
        return 0;
    }

    // true if every item is >= the one before it
    static boolean isSorted(int[] nums) {
        // TODO
        return false;
    }

    // "SAT" or "SUN" -> "weekend", anything else -> "weekday". Use a switch expression.
    static String dayType(String day) {
        // TODO
        return "";
    }

    public static void main(String[] args) {
        check("fizzBuzz(15)", fizzBuzz(15), "1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz 11 Fizz 13 14 FizzBuzz");
        check("fizzBuzz(1)", fizzBuzz(1), "1");

        check("max({3, 9, 2})", max(new int[]{3, 9, 2}), 9);
        check("max({-7, -3, -10})", max(new int[]{-7, -3, -10}), -3);
        check("max({42})", max(new int[]{42}), 42);

        int[] a = {1, 2, 3, 4};
        reverse(a);
        check("reverse({1, 2, 3, 4})", Arrays.toString(a), "[4, 3, 2, 1]");
        int[] b = {1, 2, 3};
        reverse(b);
        check("reverse({1, 2, 3})", Arrays.toString(b), "[3, 2, 1]");
        int[] c = {};
        reverse(c);
        check("reverse({})", Arrays.toString(c), "[]");

        check("countVowels(\"Interview\")", countVowels("Interview"), 4);
        check("countVowels(\"rhythm\")", countVowels("rhythm"), 0);
        check("countVowels(\"AEIOU\")", countVowels("AEIOU"), 5);

        check("secondLargest({5, 1, 5, 3})", secondLargest(new int[]{5, 1, 5, 3}), 3);
        check("secondLargest({2, 2, 2})", secondLargest(new int[]{2, 2, 2}), -1);
        check("secondLargest({10, 20})", secondLargest(new int[]{10, 20}), 10);

        check("isSorted({1, 2, 2, 5})", isSorted(new int[]{1, 2, 2, 5}), true);
        check("isSorted({1, 3, 2})", isSorted(new int[]{1, 3, 2}), false);
        check("isSorted({})", isSorted(new int[]{}), true);

        check("dayType(\"SUN\")", dayType("SUN"), "weekend");
        check("dayType(\"SAT\")", dayType("SAT"), "weekend");
        check("dayType(\"MON\")", dayType("MON"), "weekday");
    }

    static void check(String call, Object got, Object expected) {
        boolean ok = got.equals(expected);
        System.out.println((ok ? "PASS  " : "FAIL  ") + call + " -> " + got + (ok ? "" : "   (expected " + expected + ")"));
    }
}
