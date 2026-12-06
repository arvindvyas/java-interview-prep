# Module 0 · Setup

Install Java, turn off AI completion, and run your first program two ways.
{: .lead}

## Why this module exists

Ruby runs your file directly: `ruby hello.rb`. Java has one extra step. A **compiler** (`javac`) first checks your whole file and turns it into **bytecode**. Then the **JVM** (`java`) runs that bytecode.

<div class="flow">
  <span class="node">Hello.java<br><small>you write</small></span><span class="arrow"></span>
  <span class="node">javac<br><small>checks types, compiles</small></span><span class="arrow"></span>
  <span class="node">Hello.class<br><small>bytecode</small></span><span class="arrow"></span>
  <span class="node end">java (JVM)<br><small>runs it</small></span>
</div>

This extra step is why Java finds many mistakes **before** the program runs. Ruby finds them only when that line runs. You'll come to like it.

## Install the JDK

Your Mac already has **Java 25** from Homebrew. Check it in a terminal:

```
java -version
javac -version
```

Both should print `25`. If `javac` isn't found, run `brew install openjdk` and follow the "For the system Java wrappers to find this JDK" line that brew prints.

> Java 25 is a **long-term support (LTS)** release, like 21 and 17 before it. Companies mostly run 17 or 21. Everything in this course works on all three.
{: .tip}

## Install IntelliJ IDEA

1. Download **IntelliJ IDEA Community Edition** (free) from jetbrains.com/idea.
2. Open it and choose **New Project** → **Java**. Name it `java-interview-prep` and point it at this repo's folder.
3. For **JDK**, pick the Java 25 that IntelliJ finds.

## Turn off AI completion

This is the most important step in this module. IntelliJ suggests whole lines of code, and that's exactly the habit you're breaking.

1. **Settings → Editor → General → Inline Completion:** turn off every option there, including the local full-line completion.
2. **Settings → Plugins → Installed:** disable **AI Assistant**, **GitHub Copilot** or any other AI plugin you find.
3. Keep **basic completion** (the popup list of method names). It only finishes names you already started, like a dictionary.

> If a whole line appears in grey as you type, AI completion is still on. Go back to step 1.
{: .warn}

## Type it: your first program

Create `practice/java/module00/Hello.java` and type this. Don't paste it.

```ruby
# hello.rb
puts "Hello, Arvind"
```

```java
// Hello.java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, Arvind");
    }
}
```

What every word means:

| Code | Meaning |
|---|---|
| `public class Hello` | Every Java program lives inside a class. A public class must have the **same name as the file**. |
| `public static void main(String[] args)` | Where the program starts. `static` means no object is needed to call it. `void` means it returns nothing. `args` holds the command-line arguments. |
| `System.out.println(...)` | Ruby's `puts`. `print` without `ln` doesn't add a new line, like Ruby's `print`. |
| `;` | Every statement ends with a semicolon. |
| `{ }` | Blocks are braces, not `do ... end`. |

## Run it two ways

**Way 1: compile, then run.** This is what happens in every real project.

```
cd practice/java/module00
javac Hello.java     # creates Hello.class
java Hello           # runs it: no .java, no .class
```

**Way 2: run the source file directly.** Java 11+ compiles in memory for one-file programs. You'll use this for every exercise.

```
java Hello.java
```

Then run it once in IntelliJ: open the file and click the green ▶ next to `main`.

> Java 25 also lets you write a short program as `void main() { IO.println("Hello"); }` with no class around it. It's nice for scripts, but interviews and real codebases use the full form above, so this course does too.
{: .interview}

## Break it

Make each change, run `java Hello.java`, read the error, then undo the change.

| Change | Error you'll see | What it means |
|---|---|---|
| Delete the `;` after `println(...)` | `error: ';' expected` | Java doesn't guess where statements end. |
| Rename the class to `Hi` | `class Hi is public, should be declared in a file named Hi.java` (with `javac`) | Public class name = file name. |
| Write `system.out.println` | `package system does not exist` | Java is case-sensitive: `System` is a class. |
| Change `"Hello"` to `'Hello'` | `unclosed character literal` | Single quotes are for **one character** only. Strings use double quotes. |
| Delete the last `}` | `reached end of file while parsing` | Braces must match. |

> Notice the line number in each error, like `Hello.java:3`. Always read the **first** error first. Later errors are often caused by the first one.
{: .tip}

## Build it

Change `Hello.java` so it prints three lines: your name, the city you live in, and today's date written by hand. Then add `System.out.print("no new line ")` before one of them and see what changes.

## Commit your work

```
git add practice/java/module00
git commit -m "Module 0: first Java program"
git push
```

Then tick the station: in `_data/route.yml`, set `java-0`'s `done:` to today's date.

## Test yourself

<details class="q" markdown="1">
<summary>1. What do javac and java each do?</summary>

`javac` compiles `.java` source into `.class` bytecode and reports type and syntax errors. `java` starts the JVM and runs the bytecode.

</details>

<details class="q" markdown="1">
<summary>2. Your file is Calculator.java. What must the public class be called?</summary>

`Calculator`, exactly, with the same capital letters.

</details>

<details class="q" markdown="1">
<summary>3. What do static and void mean in the main method?</summary>

`static`: Java can call `main` without creating an object first. `void`: `main` returns nothing.

</details>

<details class="q" markdown="1">
<summary>4. What's the difference between 'a' and "a"?</summary>

`'a'` is a `char`, a single character. `"a"` is a `String`. Ruby has no separate char type.

</details>

<div class="review" data-id="java-0" data-title="Java · Module 0 · Setup"></div>

<div class="pager">
  <a class="prev" href="./"><small>Back</small>All modules</a>
  <a class="next" href="01-variables-types.html"><small>Next</small>Module 1 · Variables, types, String</a>
</div>
