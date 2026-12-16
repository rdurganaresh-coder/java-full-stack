<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1237 — Find Positive Integer Solution for a Given Equation

### *Binary Search · Math, Two Pointers, Binary Search, Interactive*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1237** | 🟡 Medium | Math, Two Pointers, Binary Search, Interactive | [`Solution1237_FindPositiveIntegerSolutionForAGivenEquation.java`](./Solution1237_FindPositiveIntegerSolutionForAGivenEquation.java) | [Open Problem](https://leetcode.com/problems/find-positive-integer-solution-for-a-given-equation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a callable function `f(x, y)` **with a hidden formula** and a value `z`, reverse engineer the formula and return _all positive integer pairs_`x` _and_`y` _where_`f(x,y) == z`. You may return the pairs in any order.

While the exact formula is hidden, the function is monotonically increasing, i.e.:

  * `f(x, y) < f(x + 1, y)`
  * `f(x, y) < f(x, y + 1)`



The function interface is defined like this:
    
    
    interface CustomFunction {
    public:
      // Returns some positive integer f(x, y) for two positive integers x and y based on a formula.
      int f(int x, int y);
    };
    

We will judge your solution as follows:

  * The judge has a list of `9` hidden implementations of `CustomFunction`, along with a way to generate an **answer key** of all valid pairs for a specific `z`.
  * The judge will receive two inputs: a `function_id` (to determine which implementation to test your code with), and the target `z`.
  * The judge will call your `findSolution` and compare your results with the **answer key**.
  * If your results match the **answer key** , your solution will be `Accepted`.



**Example 1:**
    
    
    **Input:** function_id = 1, z = 5
    **Output:** [[1,4],[2,3],[3,2],[4,1]]
    **Explanation:** The hidden formula for function_id = 1 is f(x, y) = x + y.
    The following positive integer values of x and y make f(x, y) equal to 5:
    x=1, y=4 -> f(1, 4) = 1 + 4 = 5.
    x=2, y=3 -> f(2, 3) = 2 + 3 = 5.
    x=3, y=2 -> f(3, 2) = 3 + 2 = 5.
    x=4, y=1 -> f(4, 1) = 4 + 1 = 5.
    

**Example 2:**
    
    
    **Input:** function_id = 2, z = 5
    **Output:** [[1,5],[5,1]]
    **Explanation:** The hidden formula for function_id = 2 is f(x, y) = x * y.
    The following positive integer values of x and y make f(x, y) equal to 5:
    x=1, y=5 -> f(1, 5) = 1 * 5 = 5.
    x=5, y=1 -> f(5, 1) = 5 * 1 = 5.
    

**Constraints:**

  * `1 <= function_id <= 9`
  * `1 <= z <= 100`
  * It is guaranteed that the solutions of `f(x, y) == z` will be in the range `1 <= x, y <= 1000`.
  * It is also guaranteed that `f(x, y)` will fit in 32 bit signed integer if `1 <= x, y <= 1000`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1237_FindPositiveIntegerSolutionForAGivenEquation.java`](./Solution1237_FindPositiveIntegerSolutionForAGivenEquation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: $$O(nlog(n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-positive-integer-solution-for-a-given-equation/solutions/3420364/)_

```java
import java.util.*;

/*
 * // This is the custom function interface.
 * // You should not implement it, or speculate about its implementation
 * class CustomFunction {
 *     // Returns f(x, y) for any given positive integers x and y.
 *     // Note that f(x, y) is increasing with respect to both x and y.
 *     // i.e. f(x, y) < f(x + 1, y), f(x, y) < f(x, y + 1)
 *     public int f(int x, int y);
 * };
 */

public class Solution1237_FindPositiveIntegerSolutionForAGivenEquation {
    public List<List<Integer>> findSolution(CustomFunction customfunction, int z) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1237_FindPositiveIntegerSolutionForAGivenEquationTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1237_find_positive_integer_solution_for_a_given_equation/java/Solution1237_FindPositiveIntegerSolutionForAGivenEquationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
