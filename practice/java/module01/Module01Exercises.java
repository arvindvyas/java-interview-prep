/*
 * Module 1 exercises. Run:  java Module01Exercises.java
 * Fill in each TODO until every line says PASS. AI and autocomplete off.
 */
public class Module01Exercises {

    // 3725 -> "1h 2m 5s"
    static String formatDuration(int totalSeconds) {
        // TODO
        return "";
    }

    // 37.0 -> 98.6   (C * 9 / 5 + 32)
    static double celsiusToFahrenheit(double celsius) {
        // TODO
        return 0;
    }

    // "arvind kumar vyas" -> "AKV"
    static String initials(String fullName) {
        // TODO
        return "";
    }

    // true when both strings hold the same text, even if they are different objects
    static boolean isSameText(String a, String b) {
        // TODO
        return false;
    }

    // 2_000_000_000 + 2_000_000_000 -> 4_000_000_000, with no overflow
    static long safeAdd(int a, int b) {
        // TODO
        return 0;
    }

    public static void main(String[] args) {
        check("formatDuration(3725)", formatDuration(3725), "1h 2m 5s");
        check("formatDuration(59)", formatDuration(59), "0h 0m 59s");
        check("formatDuration(7200)", formatDuration(7200), "2h 0m 0s");

        check("celsiusToFahrenheit(37.0)", celsiusToFahrenheit(37.0), 98.6);
        check("celsiusToFahrenheit(-40.0)", celsiusToFahrenheit(-40.0), -40.0);
        check("celsiusToFahrenheit(100.0)", celsiusToFahrenheit(100.0), 212.0);

        check("initials(\"arvind kumar vyas\")", initials("arvind kumar vyas"), "AKV");
        check("initials(\"Ada Lovelace\")", initials("Ada Lovelace"), "AL");
        check("initials(\"java\")", initials("java"), "J");

        check("isSameText(\"java\", new String(\"java\"))", isSameText("java", new String("java")), true);
        check("isSameText(\"java\", \"Java\")", isSameText("java", "Java"), false);

        check("safeAdd(2_000_000_000, 2_000_000_000)", safeAdd(2_000_000_000, 2_000_000_000), 4_000_000_000L);
        check("safeAdd(-5, 3)", safeAdd(-5, 3), -2L);
    }

    static void check(String call, Object got, Object expected) {
        boolean ok = (got instanceof Double g && expected instanceof Double e)
                ? Math.abs(g - e) < 1e-9
                : got.equals(expected);
        System.out.println((ok ? "PASS  " : "FAIL  ") + call + " -> " + got + (ok ? "" : "   (expected " + expected + ")"));
    }
}
