# Module 1 · Variables, types, String

In Ruby a variable can hold anything. In Java you say what type it holds, and the compiler holds you to it.
{: .lead}

## Why types exist

Ruby checks types while the program runs. If you add a number to `nil`, you find out when that line runs, maybe in production. Java checks types when it **compiles**. A wrong type is an error before anything runs.

The price is that you write the type. The gain: the compiler catches a whole class of bugs, your editor knows exactly what methods exist, and reading code is easier because every variable says what it is.

## Ruby → Java: declaring variables

```ruby
name = "Arvind"
age = 35
height = 5.9
admin = true
initial = "A"
```

```java
String name = "Arvind";
int age = 35;
double height = 5.9;
boolean admin = true;
char initial = 'A';
```

The pattern is always **type, name, `=`, value, `;`**. Once a variable has a type, it keeps it:

```java
int age = 35;
age = 36;          // fine: still an int
age = "thirty";    // compile error: incompatible types
```

### `var`: let Java work out the type

```java
var city = "Noida";   // Java sees a String
var count = 10;       // Java sees an int
```

`var` only works for local variables that get a value right away. The type is still fixed: `city = 5;` is still an error. Use `var` when the type is obvious from the right side.

## The 8 primitive types

Ruby has one kind of value: everything is an object. Java has **primitives**, plain values that aren't objects, plus objects like `String`.

| Type | Holds | Example | Ruby equivalent |
|---|---|---|---|
| `int` | whole numbers up to about ±2.1 billion | `int users = 500;` | `Integer` |
| `long` | whole numbers up to about ±9.2 × 10¹⁸ | `long views = 9_000_000_000L;` | `Integer` |
| `double` | decimals | `double price = 99.5;` | `Float` |
| `boolean` | `true` / `false` | `boolean paid = false;` | `true` / `false` |
| `char` | one character | `char grade = 'B';` | a 1-letter String |
| `byte`, `short`, `float` | smaller versions | rarely used | — |

Use `int` for counts, `long` for big counts and IDs, `double` for measurements, `boolean` for flags.

> Underscores in numbers are allowed for reading: `1_000_000`. The `L` on `9_000_000_000L` tells Java it's a `long`. Without it, Java reads the number as an `int` and fails because it's too big.
{: .tip}

## Numbers behave differently

### Integer overflow

```ruby
big = 2_147_483_647
big + 1   # => 2147483648, Ruby grows the number
```

```java
int big = 2_147_483_647;      // Integer.MAX_VALUE
System.out.println(big + 1);  // -2147483648
```

Java doesn't grow an `int`. It **wraps around** to the most negative value, with no error. This is a classic interview question and a real bug source, for example when summing money in cents. Use `long` when a value can pass 2 billion.

### Division

```java
System.out.println(7 / 2);      // 3     both are ints, so the result is an int
System.out.println(7 / 2.0);    // 3.5   one is a double, so the result is a double
System.out.println(7 % 2);      // 1     remainder, same as Ruby
System.out.println((double) 7 / 2);  // 3.5
```

Ruby does the same with `7 / 2`, so this one won't surprise you. The common bug in Java is averages: `int avg = sum / count;` throws away the decimal part.

### Casting

```java
double price = 9.99;
int rupees = (int) price;            // 9: the decimal part is cut off, not rounded
long rounded = Math.round(price);    // 10
int x = 42;
double d = x;                        // 42.0: widening needs no cast
```

Going from a bigger type to a smaller one needs an explicit cast, `(int)`, because data can be lost. Going the other way is automatic.

### Decimals aren't exact

```java
System.out.println(0.1 + 0.2);   // 0.30000000000000004
```

Same as Ruby. For money, real code uses `long` amounts in paise or cents, or `BigDecimal`. You already do this with Stripe amounts.

## Strings

### Joining and formatting

```ruby
name = "Arvind"
"Hi #{name}, you have #{3} tasks"
"%.2f" % 12.5
```

```java
String name = "Arvind";
"Hi " + name + ", you have " + 3 + " tasks"
String.format("%.2f", 12.5)
"Hi %s, you have %d tasks".formatted(name, 3)
```

Java has no `#{}` interpolation. Use `+` or `String.format`. The format codes: `%s` any value, `%d` whole number, `%.2f` decimal with 2 places, `%n` new line.

### Common methods

| Ruby | Java |
|---|---|
| `s.length` | `s.length()` (a method, with brackets) |
| `s[0]` | `s.charAt(0)` (returns a `char`) |
| `s[1..3]` | `s.substring(1, 4)` (the end index is **not** included) |
| `s.upcase` | `s.toUpperCase()` |
| `s.include?("x")` | `s.contains("x")` |
| `s.start_with?("x")` | `s.startsWith("x")` |
| `s.strip` | `s.strip()` (or `trim()`) |
| `s.split(",")` | `s.split(",")` (returns a `String[]`) |
| `s.empty?` | `s.isEmpty()` |
| `s.reverse` | `new StringBuilder(s).reverse().toString()` |

### Strings can't change

```java
String s = "hello";
s.toUpperCase();          // makes a NEW string and throws it away
System.out.println(s);    // hello
s = s.toUpperCase();      // keep the new string
System.out.println(s);    // HELLO
```

Java strings are **immutable**. Every "change" makes a new string. Ruby strings can change in place (`upcase!`); Java strings can't.

### `==` vs `.equals()`: the most common Java bug

```java
String a = "java";
String b = new String("java");
System.out.println(a == b);        // false
System.out.println(a.equals(b));   // true
```

For objects, `==` asks "is this **the same object** in memory?" `.equals()` asks "do they hold **the same text**?" Always compare strings with `.equals()`.

> Sometimes `==` seems to work, because Java reuses identical string literals (the **string pool**). Code that relies on it breaks the moment a string comes from user input or a database. Interviewers love this question.
{: .interview}

### Watch the order of `+`

> What does each line print? Decide before you open the answer.
>
> ```java
> System.out.println(1 + 2 + "a");
> System.out.println("a" + 1 + 2);
> ```
{: .predict}

<details markdown="1">
<summary>Show the answer</summary>

`3a` and `a12`. Java works left to right. `1 + 2` is number addition, giving `3`, then `+ "a"` joins text. In the second line, `"a" + 1` is already a string, so every `+` after it joins text.

</details>

## Constants

```ruby
TAX_RATE = 0.18
```

```java
final double TAX_RATE = 0.18;
```

`final` means the variable can't get a new value. Ruby only warns when you reassign a constant; Java refuses to compile.

## Type it

Create `practice/java/module01/Basics.java`, type this, and run it with `java Basics.java`. Before running, write down what you expect each line to print.

```java
public class Basics {
    public static void main(String[] args) {
        int items = 3;
        double price = 249.50;
        double total = items * price;
        System.out.println("Total: " + total);
        System.out.println(String.format("Total: %.2f", total));

        String city = "  Noida ";
        System.out.println("[" + city.strip().toUpperCase() + "]");
        System.out.println(city.length());

        int big = Integer.MAX_VALUE;
        long safe = (long) big + 1;
        System.out.println(big + 1);
        System.out.println(safe);

        System.out.println(7 / 2 + " vs " + 7 / 2.0);
        System.out.println((int) 3.99);
    }
}
```

## Break it

| Change | What the compiler says |
|---|---|
| `int items = 3.5;` | `incompatible types: possible lossy conversion from double to int` |
| `String city = 'Noida';` | `unclosed character literal` |
| Use `totl` instead of `total` | `cannot find symbol` |
| `int items = 3;` twice in the same method | `variable items is already defined in method main(String[])` |
| `final int x = 1;` then `x = 2;` | `cannot assign a value to final variable x` |
| `boolean ok = 1;` | `incompatible types: int cannot be converted to boolean` |

The last one surprises Ruby developers: in Java, `0` and `1` are not booleans, and `if (count)` doesn't compile. Write `if (count > 0)`.

## Build it: tip calculator

Create `practice/java/module01/TipCalculator.java`. It should:

1. Use a bill amount (`double`), a tip percent (`int`) and the number of people (`int`). Start with fixed values in the code.
2. Print the tip, the total, and the amount per person, each with 2 decimals.
3. Print the per-person amount **rounded up** to the next whole rupee, using `Math.ceil`.

Expected output for a bill of 2450.75, a 10% tip and 4 people:

```
Tip:         245.08
Total:       2695.83
Per person:  673.96
Rounded up:  674
```

<details markdown="1">
<summary>Hint</summary>

`tipPercent / 100` is integer division and gives `0`. Write `tipPercent / 100.0`. `Math.ceil` returns a `double`, so cast it: `(int) Math.ceil(perPerson)`. `%-12s` in a format string pads a label to 12 characters.

</details>

<details markdown="1">
<summary>Optional: read the values from the keyboard</summary>

```java
import java.util.Scanner;

Scanner in = new Scanner(System.in);
System.out.print("Bill amount: ");
double bill = in.nextDouble();
System.out.print("Tip %: ");
int tipPercent = in.nextInt();
```

`import` goes at the very top of the file, above the class. You'll learn more about `Scanner` in Module 2.

</details>

## Exercises

Open `practice/java/module01/Module01Exercises.java`. It has 5 methods marked `TODO`, and a `main` that tests them. Run it:

```
java Module01Exercises.java
```

Every line starts as `FAIL`. Fill in the methods one by one until every line says `PASS`.

1. `formatDuration(3725)` → `"1h 2m 5s"`
2. `celsiusToFahrenheit(37.0)` → `98.6` (formula: C × 9 / 5 + 32)
3. `initials("arvind kumar vyas")` → `"AKV"`
4. `isSameText("java", new String("java"))` → `true`
5. `safeAdd(2_000_000_000, 2_000_000_000)` → `4000000000` (return a `long` with no overflow)

<details markdown="1">
<summary>Hints</summary>

1. Use `/` and `%` with 3600 and 60.
2. Use `9.0 / 5`, not `9 / 5`. What would `9 / 5` give?
3. `split(" ")`, then `charAt(0)` of each word, then `Character.toUpperCase(...)`. Build the result with `+=` on a `String`, or with a `StringBuilder`.
4. One word: `equals`.
5. Cast **one** of the numbers to `long` **before** adding.

</details>

## Test yourself

<details class="q" markdown="1">
<summary>1. What does Integer.MAX_VALUE + 1 give, and why?</summary>

`-2147483648`. An `int` has 32 bits and wraps around when it overflows. Java gives no error.

</details>

<details class="q" markdown="1">
<summary>2. Why should you never compare strings with ==?</summary>

`==` compares object identity: are they the same object? `.equals()` compares the text. Two equal strings from input or a database are different objects.

</details>

<details class="q" markdown="1">
<summary>3. What do 7 / 2 and (int) 3.99 give?</summary>

`3` and `3`. Integer division drops the decimal part, and a cast to `int` cuts it off without rounding.

</details>

<details class="q" markdown="1">
<summary>4. You call s.toUpperCase() but s doesn't change. Why?</summary>

Strings are immutable. `toUpperCase()` returns a new string, so write `s = s.toUpperCase();`.

</details>

<details class="q" markdown="1">
<summary>5. When is var allowed?</summary>

For local variables that get a value in the same line, where Java can work out the type. The type is still fixed after that.

</details>

<div class="review" data-id="java-1" data-title="Java · Module 1 · Variables, types, String"></div>

<div class="pager">
  <a class="prev" href="00-setup.html"><small>Back</small>Module 0 · Setup</a>
  <a class="next" href="02-control-flow-arrays.html"><small>Next</small>Module 2 · Conditions, loops, arrays</a>
</div>
