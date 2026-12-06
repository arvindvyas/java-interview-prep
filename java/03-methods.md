# Module 3 · Methods, static, scope

A Java method says what it takes and what it gives back. The compiler checks every call against that promise.
{: .lead}

## Why this module exists

Ruby methods take anything and return the last line. Java methods declare their **parameter types** and **return type**, and must return explicitly. This module also explains `static`, the word that appeared in `main` in Module 0, and the error that every Java beginner meets: "non-static method cannot be referenced from a static context".

## Ruby → Java: writing a method

```ruby
def area(width, height)
  width * height
end

def greet(name)
  puts "Hi #{name}"
end
```

```java
static int area(int width, int height) {
    return width * height;
}

static void greet(String name) {
    System.out.println("Hi " + name);
}
```

Reading `static int area(int width, int height)`:

| Part | Meaning |
|---|---|
| `static` | Belongs to the class, so `main` can call it directly. Explained below. |
| `int` | The return type. `void` means it returns nothing. |
| `area` | The name, in camelCase: `totalPrice`, not `total_price`. |
| `(int width, int height)` | Each parameter has a type. |
| `return` | Required. Java has no implicit return of the last line. |

### Every path must return

```java
static String sign(int n) {
    if (n > 0) {
        return "positive";
    } else if (n < 0) {
        return "negative";
    }
    // compile error: missing return statement
}
```

The compiler checks that **every** path returns a value. Add `return "zero";` at the end.

### Returning early

```java
static boolean hasNegative(int[] nums) {
    for (int n : nums) {
        if (n < 0) return true;
    }
    return false;
}
```

Same idea as Ruby's `return` inside `each`. You'll write this shape in almost every DSA problem.

## Overloading: same name, different parameters

Ruby uses default arguments. Java has no defaults; instead you can write several methods with the same name and different parameters:

```ruby
def price(amount, discount = 0)
  amount - discount
end
```

```java
static double price(double amount) {
    return price(amount, 0);
}

static double price(double amount, double discount) {
    return amount - discount;
}
```

Java picks the version that matches the arguments. `System.out.println` is overloaded too: there's a version for `int`, one for `String`, one for `double`, and so on.

## `static`, finally explained

Methods and variables belong either to **the class** or to **each object**.

```ruby
class Counter
  def self.describe   # class method
    "counts things"
  end

  def increment       # instance method
    @count += 1
  end
end
```

```java
public class Counter {
    static String describe() {   // class method
        return "counts things";
    }

    int count;
    void increment() {           // instance method
        count++;
    }
}
```

`static` = Ruby's `self.` method. You call it on the class: `Counter.describe()`. No object is needed. An instance method needs an object: `new Counter().increment()`.

`main` is `static` because Java calls it before any object exists. So inside `main` you can only call `static` methods directly. That's why every method in Modules 1–3 is `static`. From Module 4 on, you'll create objects.

> The error **"non-static method greet(String) cannot be referenced from a static context"** means you called an instance method from `main`. For now, the fix is to add `static` to the method. In Module 4 the fix will be to create an object first.
{: .warn}

## Pass by value: the classic interview question

Java **always passes a copy of the value**. What that means depends on the type.

**Primitives:** the method gets a copy of the number. Changes don't reach the caller.

```java
static void addOne(int n) {
    n = n + 1;
}

int x = 5;
addOne(x);
System.out.println(x);   // 5
```

**Objects and arrays:** the method gets a copy of the **reference**, the address of the same object. Changing the object's contents **does** reach the caller. Pointing the copy at a new object doesn't.

```java
static void setFirst(int[] arr) {
    arr[0] = 99;              // changes the caller's array
}

static void replace(int[] arr) {
    arr = new int[]{1, 2, 3}; // only changes the local copy of the reference
}

int[] nums = {5, 6};
setFirst(nums);
System.out.println(nums[0]);   // 99
replace(nums);
System.out.println(nums[0]);   // still 99
```

Ruby behaves the same way. Java just makes you say it precisely.

> "Is Java pass by reference?" No. Java is **always pass by value**. For objects, the value that's copied is the reference. Say it in that one sentence.
{: .interview}

## Scope: where a variable exists

A variable exists from where it's declared to the end of its `{ }` block.

```java
static void demo() {
    int total = 0;
    for (int i = 0; i < 3; i++) {
        int square = i * i;
        total += square;
    }
    System.out.println(total);    // fine
    System.out.println(square);   // compile error: cannot find symbol
    System.out.println(i);        // compile error: cannot find symbol
}
```

Java also refuses to reuse a name inside a nested block, while the outer variable still exists:

```java
int count = 1;
if (true) {
    int count = 2;   // compile error: variable count is already defined
}
```

## Varargs: any number of arguments

```ruby
def sum(*nums)
  nums.sum
end
```

```java
static int sum(int... nums) {
    int total = 0;
    for (int n : nums) total += n;
    return total;
}

sum(1, 2, 3);   // nums is an int[] inside the method
```

## Type it

Create `practice/java/module03/Methods.java`, type it, predict the output, run it.

```java
public class Methods {
    static int square(int n) {
        return n * n;
    }

    static String repeat(String s, int times) {
        String out = "";
        for (int i = 0; i < times; i++) out += s;
        return out;
    }

    static String repeat(char c, int times) {
        return repeat(String.valueOf(c), times);
    }

    static void double_all(int[] nums) {
        for (int i = 0; i < nums.length; i++) nums[i] *= 2;
    }

    public static void main(String[] args) {
        System.out.println(square(12));
        System.out.println(repeat("ab", 3));
        System.out.println(repeat('*', 5));

        int[] prices = {10, 20, 30};
        double_all(prices);
        System.out.println(java.util.Arrays.toString(prices));
    }
}
```

> `double_all` uses Ruby-style snake_case. It compiles, but no Java developer writes it that way. Rename it to `doubleAll` and update the call. Interviewers do notice naming.
{: .tip}

## Break it

| Change | What the compiler says |
|---|---|
| Remove `return` from `square` | `missing return statement` |
| Remove `static` from `square` | `non-static method square(int) cannot be referenced from a static context` |
| Call `square("12")` | `incompatible types: String cannot be converted to int` |
| Make `square` return `String` but keep `return n * n;` | `incompatible types: int cannot be converted to String` |
| Call `repeat("ab")` with one argument | `no suitable method found for repeat(String)` |

## Build it: math utilities

Open `practice/java/module03/MathUtils.java`. It has 7 methods marked `TODO` and tests in `main`. Run `java MathUtils.java` and make every line `PASS`.

1. `isPrime(29)` → `true`. Only check divisors up to √n.
2. `gcd(84, 36)` → `12`, using Euclid's method: `gcd(a, b) = gcd(b, a % b)`, and `gcd(a, 0) = a`.
3. `factorial(20)` → `2432902008176640000`. Use `long`. What happens with `int`?
4. `power(2, 10)` → `1024`, with a loop, without `Math.pow`.
5. `isPalindrome(12321)` → `true`, without turning the number into a String.
6. `digitSum(9875)` → `29`.
7. `average(4, 8, 15, 16)` → `10.75`, using varargs.

<details markdown="1">
<summary>Hints</summary>

1. Numbers below 2 aren't prime. Loop `for (int d = 2; (long) d * d <= n; d++)`. Why the `long` cast? Think about overflow for big `n`.
2. Recursion works: a method that calls itself. Or use a `while (b != 0)` loop.
3. `int` overflows after 12!. Your tests will show a wrong, possibly negative, number.
5. Build the reversed number: `rev = rev * 10 + n % 10`, then `n = n / 10`. Compare `rev` with the original.
6. Same loop shape as hint 5: `% 10` gives the last digit, `/ 10` removes it.
7. Watch out for integer division: `sum / nums.length` with two ints gives `10`, not `10.75`.

</details>

## Test yourself

<details class="q" markdown="1">
<summary>1. What does static mean on a method? What's the Ruby equivalent?</summary>

The method belongs to the class, not to an object, so it can be called without creating one. Ruby's `def self.method_name`.

</details>

<details class="q" markdown="1">
<summary>2. Is Java pass by value or pass by reference?</summary>

Always pass by value. For objects and arrays, the value copied is the reference, so the method can change the object's contents but can't make the caller's variable point somewhere else.

</details>

<details class="q" markdown="1">
<summary>3. Java has no default arguments. What do you use instead?</summary>

Overloading: several methods with the same name and different parameter lists. The shorter one usually calls the longer one.

</details>

<details class="q" markdown="1">
<summary>4. Why does the compiler say "missing return statement" when your if and else-if both return?</summary>

Because there is a path where neither condition is true, and that path returns nothing. Every path must return.

</details>

<details class="q" markdown="1">
<summary>5. You get "non-static method cannot be referenced from a static context". What happened?</summary>

You called an instance method from a static method such as `main`, with no object. Make the method `static`, or create an object and call the method on it.

</details>

<div class="review" data-id="java-3" data-title="Java · Module 3 · Methods, static, scope"></div>

<div class="pager">
  <a class="prev" href="02-control-flow-arrays.html"><small>Back</small>Module 2 · Conditions, loops, arrays</a>
  <span><small>Next</small>Module 4 · Classes and objects (coming soon)</span>
</div>
