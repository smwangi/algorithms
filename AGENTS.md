# Java practice conventions

- Use four spaces, a 120-column limit, explicit imports, and braces for control flow. Avoid nested ternaries.
- Prefer Spotless with Palantir Java Format when a formatter is configured. Keep changes local to the exercise.
- Put regression cases in `unittest/src/test/java` in the same package as the implementation.
  Show the edge case that broke the algorithm and explain why the fix works.
- Run `mvn test` from the repository root with the Java release specified in `pom.xml`.
