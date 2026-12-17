# Algorithms

Data structures and algorithms practice in Java 25.

- `ds_and_algos/src/` — implementations, one package per topic (`arrays`, `graphs`, `trees`, ...)
- `unittest/src/test/java/` — JUnit 5 tests, mirroring the same packages

## Running

```bash
mvn test                                  # everything
mvn test -Dtest=MaxSubArraySumTest -Dsurefire.failIfNoSpecifiedTests=false
```

The second command runs one test class. The extra flag lets Maven pass through the implementation
module, which has no tests of its own. Check the test count to catch a misspelled class name.

In VS Code, use the Testing panel or the ▶ next to any test; each scenario shows up separately.

## Learning from a bug

Start with a test. Predict the result on paper, walk through the method, then run the test.
An **invariant** is a rule that stays true after every step. When your trace breaks that rule,
you have a good place to look for a bug.

### Worked example: finding the first match

Search for `2` in `[3, 3, 4]`. The middle value is `3`, so the only remaining candidate is
index `0`. There is no previous element at that index, but the value is still `3`, not `2`.
Returning `0` would claim a match that never happened.

The rule in [FirstAndLastPosition](ds_and_algos/src/searching/FirstAndLastPosition.java) is:
**the current value must match, and either it is first or the previous value is smaller**.
The parentheses around the second part matter. Try the same trace with target `3`, then run
[SearchBoundariesTest](unittest/src/test/java/searching/SearchBoundariesTest.java).

### More examples to trace

| Exercise | Try this case | Rule to check |
| --- | --- | --- |
| [Sliding window](unittest/src/test/java/arrays/ArrayOrderingTest.java) | `[9,8,7,1]`, width `3` | When `9` leaves the window the maximum must drop to `8`. |
| [Minimum substring](unittest/src/test/java/strings/StringWindowTest.java) | Find `aad` in `aabdccdbcacd` | Count copies, not just distinct letters. `ad` is missing an `a`. |
| [Breadth-first search](unittest/src/test/java/graphs/BreadthFirstSearchTest.java) | Oranges `[2,1,1,1,2]` | Process one queue layer per minute. Both sources reach the middle at minute two. |
| [Weighted paths](unittest/src/test/java/graphs/WeightedPathsTest.java) | Direct cost `10`, detour `1 + 2` | With nonnegative weights, finalize a node when its cheapest arrival leaves the priority queue, not when it enters. |
| [Subset counting](unittest/src/test/java/dynamicprogramming/SumRegressionTest.java) | `[0,2,2]`, target `2` | Either `2` works. Each choice can include or skip `0`, giving four subsets. |
| [Linked lists](unittest/src/test/java/linkedlists/LinkedListsTest.java) | `99 + 1` | After both lists end, the carry still needs its own node. |
| [Tree height and diameter](unittest/src/test/java/trees/BinaryTreeDiameterTest.java) | Root with one child | Height counts two nodes. Diameter counts one edge. The longest path can also skip the root. |
| [Circular queue](unittest/src/test/java/queues/QueueTest.java) | Add `10,20`, remove `10`, add `30` | The freed slot stores `30`, but `20` still comes out first. |
| [Integer arithmetic](unittest/src/test/java/math/NumberAlgorithmsTest.java) | Sum `1..50000` | Multiply in `long` **before** dividing by two. Widening an already overflowed `int` is too late. |

### Interview exercises

- [Fair splits](ds_and_algos/src/interviews/MSCodilityFeb172021.java): cut both arrays at the same
  index. All four parts must be nonempty and have equal sums. A zero can make two adjacent cuts valid.
- [Three pieces](ds_and_algos/src/interviews/Toptal.java): `ababa` has four valid splits. Each cut
  can go on either side of a `b`. With no `a` characters, the cuts must still be different.
- [Compression](ds_and_algos/src/interviews/Toptal.java): delete exactly `k` consecutive characters.
  Removing `xxx` from `AAxxxAA` joins the two runs into `4A`, which takes two characters.
- [Digit sum](ds_and_algos/src/strings/IsomorphicStrings.java): the smallest positive integer whose
  digits add to `20` is `299`. Put the largest digits on the right so the leading digit stays small.

Use [PROGRESS.md](PROGRESS.md) to choose the next exercise. A passing example is not a proof:
also try an empty or single-element input when allowed, a repeated value, and a boundary value.

## Adding scenarios

Put inputs in a test, not in a `main` method. Use a parameterized test so every scenario is
checked and reported on its own:

```java
@ParameterizedTest(name = "gcd({0}, {1}) = {2}")
@CsvSource({ "12, 18, 6", "5, 10, 5" })
void gcd(int a, int b, int expected) {
    assertEquals(expected, GCD.gcdForLoop(a, b));
}
```

For arrays, trees or other objects, use `@MethodSource` (see `arrays/MaxSubArraySumTest`).

Methods under test should return their result rather than print it. Keep test classes in the
same package as the code so package-private methods are reachable.
