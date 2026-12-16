<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2011 — Final Value of Variable After Performing Operations

### *Strings · Array, String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2011** | 🟢 Easy | Array, String, Simulation | [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1.java`](./Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1.java) · [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2.java`](./Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2.java) · [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3.java`](./Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3.java) | [Open Problem](https://leetcode.com/problems/final-value-of-variable-after-performing-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a programming language with only **four** operations and **one** variable `X`:

  * `++X` and `X++` **increments** the value of the variable `X` by `1`.
  * `--X` and `X--` **decrements** the value of the variable `X` by `1`.



Initially, the value of `X` is `0`.

Given an array of strings `operations` containing a list of operations, return _the**final** value of _`X` _after performing all the operations_.

**Example 1:**
    
    
    **Input:** operations = ["--X","X++","X++"]
    **Output:** 1
    **Explanation:** The operations are performed as follows:
    Initially, X = 0.
    --X: X is decremented by 1, X =  0 - 1 = -1.
    X++: X is incremented by 1, X = -1 + 1 =  0.
    X++: X is incremented by 1, X =  0 + 1 =  1.
    

**Example 2:**
    
    
    **Input:** operations = ["++X","++X","X++"]
    **Output:** 3
    **Explanation:** The operations are performed as follows:
    Initially, X = 0.
    ++X: X is incremented by 1, X = 0 + 1 = 1.
    ++X: X is incremented by 1, X = 1 + 1 = 2.
    X++: X is incremented by 1, X = 2 + 1 = 3.
    

**Example 3:**
    
    
    **Input:** operations = ["X++","++X","--X","X--"]
    **Output:** 0
    **Explanation:** The operations are performed as follows:
    Initially, X = 0.
    X++: X is incremented by 1, X = 0 + 1 = 1.
    ++X: X is incremented by 1, X = 1 + 1 = 2.
    --X: X is decremented by 1, X = 2 - 1 = 1.
    X--: X is decremented by 1, X = 1 - 1 = 0.
    

**Constraints:**

  * `1 <= operations.length <= 100`
  * `operations[i]` will be either `"++X"`, `"X++"`, `"--X"`, or `"X--"`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1.java`](./Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1.java)

```java
import java.util.*;

public class Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1 {

    public int finalValueAfterOperations(String[] operations) {
        int x = 0;
        for (String op : operations) {
            if ("X++".equals(op) || "++X".equals(op)) {
                x++;
            } else {
                x--;
            }
        }
        return x;
    }
}
```

### 💡 Approach 2: ✅Shortest & Optimal Approach [C++/Python/Java] — [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2.java`](./Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2.java)

#### 📝 Explanation

**🚀 Approach**

- If the **second index** is `+`, simply **add one** to our result else **reduce one** from it.
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/final-value-of-variable-after-performing-operations/solutions/7287183/)_

```java
import java.util.*;

public class Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2 {
    public int finalValueAfterOperations(String[] operations) {
        return java.util.Arrays.stream(operations).mapToInt(op -> op.charAt(1) == '+' ? 1 : -1).sum();
    }
}
```

### 💡 Approach 3: Final Value of Variable After Performing Operations | Beats 100% | Java | C++ | Python3 — [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3.java`](./Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem involves a single variable `X` and four possible operations: `"++X"`, `"X++"`, `"--X"`, and `"X--"`.
Each operation either increments or decrements `X` by 1.
Therefore, the task reduces to counting how many times `X` is increased and decreased.

---

**Approach**

1. Initialize `x = 0`.
2. Iterate through the list of operations.
3. If an operation contains `'+'` (either at the start or end), increment `x`.
4. Otherwise, decrement `x`.
5. Return the final value of `x`.

This approach is efficient since each operation string is of fixed length, allowing constant-time checks for `'+'` or `'-'`.

**Complexity**

- Time complexity: $$O(N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/final-value-of-variable-after-performing-operations/solutions/7287417/)_

```java
import java.util.*;

public class Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3 {
    public int finalValueAfterOperations(String[] o) {
        int x = 0;
        int l = o.length;
        for(int i = 0;i<l;i++){
            if(o[i].charAt(0)=='+'||o[i].charAt(2)=='+') x++;
            else x--;
        }
        return x;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2011_final_value_of_variable_after_performing_operations/java/Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1Test.java)
- [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2011_final_value_of_variable_after_performing_operations/java/Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2Test.java)
- [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2011_final_value_of_variable_after_performing_operations/java/Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
