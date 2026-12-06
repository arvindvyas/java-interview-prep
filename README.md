# Java Interview Prep

A 24-week route from Ruby to Java, DSA, low-level design and system design. Learn by doing, no books.

**Site:** https://arvindvyas.github.io/java-interview-prep/

- [Route and progress](https://arvindvyas.github.io/java-interview-prep/): eight weeks of Java, then a Spring Boot project, low-level design and system design, with DSA all the way through.
- [Java by Doing](https://arvindvyas.github.io/java-interview-prep/java/): Java for Ruby developers, one module at a time.
- [DSA for Beginners](https://arvindvyas.github.io/dsa-for-beginners/): the pattern lessons used by the DSA track.

## Daily loop

1. Open the lesson for the current station and type every example.
2. Write the exercise in `practice/` with AI completion off. Run it until every line says `PASS`.
3. Commit and push.
4. When a station is finished, set its `done:` date in `_data/route.yml`. The route page updates after the push.

## Layout

```
index.html          route map and progress (reads _data/route.yml)
_data/route.yml     every track and station; tick stations here
java/               Java by Doing lessons
practice/java/      exercises, one folder per module
practice/dsa/       DSA solutions, one file per problem
practice/mistakes.md
```
