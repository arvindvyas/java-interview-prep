# Module 2 · Conditions, loops, arrays

The logic is the same as in Ruby. What changes is the syntax, and the arrays: fixed size, one type.
{: .lead}

## Why this module exists

You already think in `if`, `each` and `map`. Java has the same ideas, but it has no blocks for loops. You write loops by hand much more often, and DSA interviews are mostly loops over arrays. This module is where your typing speed comes back.

## `if`, `else if`, `else`

```ruby
if score >= 90
  grade = "A"
elsif score >= 75
  grade = "B"
else
  grade = "C"
end
```

```java
String grade;
if (score >= 90) {
    grade = "A";
} else if (score >= 75) {
    grade = "B";
} else {
    grade = "C";
}
```

- The condition needs **brackets**: `if (score >= 90)`.
- It must be a real `boolean`. `if (count)` or `if (name)` doesn't compile.
- It's `else if`, two words, not `elsif`.
- Ruby's `unless` doesn't exist. Write `if (!paid)`.

The logic operators are `&&`, `||` and `!`, the same as Ruby's. Java has no `and`, `or` or `not` keywords.

### The ternary operator

```java
String label = stock > 0 ? "In stock" : "Sold out";
```

Same as Ruby. Use it for short choices only.

## `switch`

```ruby
type = case day
       when "SAT", "SUN" then "weekend"
       else "weekday"
       end
```

```java
String type = switch (day) {
    case "SAT", "SUN" -> "weekend";
    default -> "weekday";
};
```

This is a **switch expression** (Java 14+): it returns a value, and each `->` case runs only its own line. Note the `;` after the closing brace.

You'll also see the **old switch** in existing code. It falls through to the next case unless you write `break`:

```java
switch (day) {
    case "SAT":
    case "SUN":
        System.out.println("weekend");
        break;
    default:
        System.out.println("weekday");
}
```

> Forgetting `break` in an old-style switch runs the next case too. Prefer the `->` form in new code.
{: .warn}

## Loops

### Counting loop

```ruby
5.times { |i| puts i }
(1..5).each { |i| puts i }
```

```java
for (int i = 0; i < 5; i++) {
    System.out.println(i);
}
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}
```

The three parts of `for (start; keep going while; after each round)`. `i++` adds 1 to `i`. Ruby has no `++`; it's the same as `i += 1`.

### Loop over every item

```ruby
names.each { |name| puts name }
```

```java
for (String name : names) {
    System.out.println(name);
}
```

Read `:` as "in". Use this form when you don't need the index.

### `while` and `do-while`

```java
int n = 100;
while (n > 1) {
    n = n / 2;
}

int guess;
do {
    guess = readGuess();
} while (guess != secret);
```

`do-while` always runs the body at least once, then checks. It's useful for "ask until valid" loops.

### `break` and `continue`

```java
for (int i = 0; i < 10; i++) {
    if (i % 2 == 0) continue;  // skip even numbers, like Ruby's next
    if (i > 7) break;          // stop the loop
    System.out.println(i);     // 1 3 5 7
}
```

`continue` is Ruby's `next`. `break` is the same in both.

## Arrays

A Java array has a **fixed size** and holds **one type**. Ruby's growing array is closer to Java's `ArrayList`, which comes in Module 7. DSA interviews use plain arrays all the time, so learn them well first.

```ruby
nums = [4, 8, 15]
nums.length
nums[0]
nums << 16           # grows
nums.sort
puts nums.inspect
```

```java
int[] nums = {4, 8, 15};
nums.length                          // no brackets: a field, not a method
nums[0]
// no way to add: the size is fixed
Arrays.sort(nums);                   // sorts in place
System.out.println(Arrays.toString(nums));
```

Making an empty array of a given size:

```java
int[] scores = new int[5];        // [0, 0, 0, 0, 0]
String[] names = new String[3];   // [null, null, null]
boolean[] seen = new boolean[26]; // all false
```

Every slot starts with a default value: `0`, `false` or `null`.

> `nums.length` has no brackets, but `name.length()` on a String does. Everyone mixes these up in the first weeks. The compiler will remind you.
{: .tip}

### Going past the end

```ruby
nums[10]   # => nil
```

```java
nums[10]   // ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 3
```

Ruby quietly returns `nil`. Java stops the program. In DSA problems, most crashes are an index that goes one too far: check every `<` vs `<=`.

### Printing an array

```java
System.out.println(nums);                   // [I@1b6d3586  (not useful)
System.out.println(Arrays.toString(nums));  // [4, 8, 15]
```

Add `import java.util.Arrays;` at the top of the file to use `Arrays`.

### 2D arrays

```java
int[][] grid = new int[3][4];   // 3 rows, 4 columns
grid[1][2] = 7;
for (int r = 0; r < grid.length; r++) {
    for (int c = 0; c < grid[r].length; c++) {
        System.out.print(grid[r][c] + " ");
    }
    System.out.println();
}
```

You'll need these for matrix and grid problems in DSA.

## Type it

Create `practice/java/module02/Loops.java`. Type it, guess the output, then run it.

```java
import java.util.Arrays;

public class Loops {
    public static void main(String[] args) {
        int[] marks = {72, 95, 58, 88, 64};

        int sum = 0;
        int best = marks[0];
        for (int m : marks) {
            sum += m;
            if (m > best) best = m;
        }
        System.out.println("Average: " + (double) sum / marks.length);
        System.out.println("Best: " + best);

        for (int i = 0; i < marks.length; i++) {
            String grade = marks[i] >= 85 ? "A" : marks[i] >= 65 ? "B" : "C";
            System.out.println("Student " + (i + 1) + ": " + grade);
        }

        int[] copy = marks.clone();
        Arrays.sort(copy);
        System.out.println(Arrays.toString(marks) + " -> " + Arrays.toString(copy));
    }
}
```

## Break it

| Change | What happens |
|---|---|
| `if (marks.length)` | `incompatible types: int cannot be converted to boolean` |
| `for (int i = 0; i <= marks.length; i++)` | Runs, then crashes: `ArrayIndexOutOfBoundsException` |
| `marks.length()` | `cannot find symbol` (arrays have the field `length`, no method) |
| `int[] marks = {72, "95"};` | `incompatible types: String cannot be converted to int` |
| Remove the `import` line | `cannot find symbol ... variable Arrays` |
| Use `i` after the `for` loop ends | `cannot find symbol`: `i` only exists inside the loop |

## Build it: number guessing game

Create `practice/java/module02/GuessingGame.java`:

1. Pick a secret number from 1 to 100.
2. Ask for guesses until the player gets it. Answer **Too high** or **Too low** after each one.
3. At the end, print how many guesses it took.
4. Extra: if the player types 0, stop and show the number.

What you need:

```java
import java.util.Random;
import java.util.Scanner;

Random random = new Random();
int secret = random.nextInt(100) + 1;    // nextInt(100) gives 0..99

Scanner in = new Scanner(System.in);
int guess = in.nextInt();
```

<details markdown="1">
<summary>Hint</summary>

A `do-while` loop fits: you always ask at least once. Keep a `count` variable outside the loop, and add 1 each round.

</details>

> Think like an interviewer: what's the best strategy for the player? Always guess the middle of what's left. That's **binary search**: at most 7 guesses for 100 numbers, because 2⁷ = 128. You'll meet it again in the DSA track.
{: .interview}

## Exercises

Open `practice/java/module02/Module02Exercises.java` and run it with `java Module02Exercises.java`. Make every line `PASS`.

1. `fizzBuzz(15)` → `"1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz 11 Fizz 13 14 FizzBuzz"`
2. `max(new int[]{3, 9, 2})` → `9`
3. `reverse(new int[]{1, 2, 3, 4})` → `[4, 3, 2, 1]`, done **in place**, with no new array
4. `countVowels("Interview")` → `4`
5. `secondLargest(new int[]{5, 1, 5, 3})` → `3`: the largest **different** value after the max; `-1` if there is none
6. `isSorted(new int[]{1, 2, 2, 5})` → `true`
7. `dayType("SUN")` → `"weekend"`, using a switch expression

<details markdown="1">
<summary>Hints</summary>

1. Check `% 15` (or both 3 and 5) **first**. Build the result with a `StringBuilder`, then `trim()` it.
2. Start `best` at `nums[0]`, not at `0`. Why? Think of an array of negative numbers.
3. Two indexes, `left = 0` and `right = length - 1`. Swap and move them toward each other until they meet. This is the **two pointers** pattern.
4. Lower-case the string first, then check each `char` with `"aeiou".indexOf(c) >= 0`.
5. Keep two variables, `first` and `second`, in one pass. When a number is bigger than `first`, the old `first` moves down to `second`.
6. Compare each item with the one before it. One loop, starting at `i = 1`.

</details>

## Test yourself

<details class="q" markdown="1">
<summary>1. What's the difference between nums.length and s.length()?</summary>

Arrays have a `length` **field**. Strings have a `length()` **method**.

</details>

<details class="q" markdown="1">
<summary>2. What happens if you read past the end of a Java array?</summary>

An `ArrayIndexOutOfBoundsException` stops the program. Ruby would return `nil`.

</details>

<details class="q" markdown="1">
<summary>3. What's the Ruby `next` in Java?</summary>

`continue`.

</details>

<details class="q" markdown="1">
<summary>4. What goes wrong in an old-style switch without break?</summary>

It falls through: after the matching case runs, the next cases run too. The `->` form doesn't fall through.

</details>

<details class="q" markdown="1">
<summary>5. What does new int[4] contain?</summary>

`[0, 0, 0, 0]`. Every slot starts at its type's default: `0`, `false` or `null`.

</details>

<div class="review" data-id="java-2" data-title="Java · Module 2 · Conditions, loops, arrays"></div>

<div class="pager">
  <a class="prev" href="01-variables-types.html"><small>Back</small>Module 1 · Variables, types, String</a>
  <a class="next" href="03-methods.html"><small>Next</small>Module 3 · Methods, static, scope</a>
</div>
