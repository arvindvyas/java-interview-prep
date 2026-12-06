# Java by Doing

Java for someone who already writes Ruby. You don't need a book: every module has everything you need.
{: .lead}

You already know how to program: variables, loops, classes, hashes. So each module starts from the Ruby you know and shows you the Java version next to it. Most of the work is typing, running and breaking code, not reading.

## How every module works

1. **Why it exists:** what problem this part of Java solves, in a few lines.
2. **Ruby → Java:** what you already know, next to the Java version.
3. **Type it:** a small program you type by hand and run. There is no copy button, on purpose.
4. **Break it:** you change the code to cause an error, then read what the compiler says. Reading errors fast is half of writing Java.
5. **Build it:** one small program that uses everything in the module.
6. **Exercises:** a practice file with tests. You write the methods, run the file, and fix it until every line says `PASS`. Hints and answers are hidden until you open them.
7. **Test yourself:** questions to answer from memory, then a review reminder on day 1, 3, 7 and 21.

> **The one rule:** while you learn, turn off AI completion in your editor. Ask AI for one hint or a review of code you wrote, never for the code. See [Module 0](00-setup.html#turn-off-ai-completion) for how.
{: .tip}

<div class="review-due" id="review-due"></div>

## Modules

<div class="cards">
  <a class="card" href="00-setup.html">
    <span class="card-step">Module 0 · start here</span>
    <span class="card-title">Setup</span>
    <span class="card-meta">JDK, IntelliJ, your first program · <span class="badge live">ready</span></span>
  </a>
  <a class="card" href="01-variables-types.html">
    <span class="card-step">Module 1</span>
    <span class="card-title">Variables, types, String</span>
    <span class="card-meta">Build: tip calculator · <span class="badge live">ready</span></span>
  </a>
  <a class="card" href="02-control-flow-arrays.html">
    <span class="card-step">Module 2</span>
    <span class="card-title">Conditions, loops, arrays</span>
    <span class="card-meta">Build: number guessing game · <span class="badge live">ready</span></span>
  </a>
  <a class="card" href="03-methods.html">
    <span class="card-step">Module 3</span>
    <span class="card-title">Methods, static, scope</span>
    <span class="card-meta">Build: math utilities · <span class="badge live">ready</span></span>
  </a>
  <div class="card soon"><span class="card-step">Module 4</span><span class="card-title">Classes and objects</span><span class="card-meta">Build: BankAccount · coming soon</span></div>
  <div class="card soon"><span class="card-step">Module 5</span><span class="card-title">Inheritance and interfaces</span><span class="card-meta">Build: shapes, payments · coming soon</span></div>
  <div class="card soon"><span class="card-step">Module 6</span><span class="card-title">Exceptions</span><span class="card-meta">Build: safe input reader · coming soon</span></div>
  <div class="card soon"><span class="card-step">Module 7</span><span class="card-title">Collections and generics</span><span class="card-meta">Build: contact book · coming soon</span></div>
  <div class="card soon"><span class="card-step">Module 8</span><span class="card-title">Lambdas, streams, records</span><span class="card-meta">Build: orders report · coming soon</span></div>
  <div class="card soon"><span class="card-step">Module 9</span><span class="card-title">Files and I/O</span><span class="card-meta">Build: expense tracker · coming soon</span></div>
  <div class="card soon"><span class="card-step">Module 10</span><span class="card-title">Maven and JUnit</span><span class="card-meta">Tests for BankAccount · coming soon</span></div>
  <div class="card soon"><span class="card-step">Module 11</span><span class="card-title">Java internals</span><span class="card-meta">JVM, GC, threads · coming soon</span></div>
</div>

## Where your code goes

```
practice/
  java/
    module00/   Hello.java
    module01/   TipCalculator.java, Module01Exercises.java
    module02/   GuessingGame.java, Module02Exercises.java
    module03/   MathUtils.java
  dsa/          your LeetCode solutions, one file per problem
  mistakes.md   every mistake you make, in one line each
```

Every exercise file runs on its own: `java Module01Exercises.java`. You don't need a build tool until Module 10.
