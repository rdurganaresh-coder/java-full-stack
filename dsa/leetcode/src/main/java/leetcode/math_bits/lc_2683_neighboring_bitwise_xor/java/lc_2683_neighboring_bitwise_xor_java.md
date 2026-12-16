<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2683 — Neighboring Bitwise XOR

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2683** | 🟡 Medium | Array, Bit Manipulation | [`Solution2683_NeighboringBitwiseXor_Approach1.java`](./Solution2683_NeighboringBitwiseXor_Approach1.java) · [`Solution2683_NeighboringBitwiseXor_Approach2.java`](./Solution2683_NeighboringBitwiseXor_Approach2.java) · [`Solution2683_NeighboringBitwiseXor_Approach3.java`](./Solution2683_NeighboringBitwiseXor_Approach3.java) | [Open Problem](https://leetcode.com/problems/neighboring-bitwise-xor/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **0-indexed** array `derived` with length `n` is derived by computing the **bitwise XOR** (⊕) of adjacent values in a **binary array** `original` of length `n`.

Specifically, for each index `i` in the range `[0, n - 1]`:

  * If `i = n - 1`, then `derived[i] = original[i] ⊕ original[0]`.
  * Otherwise, `derived[i] = original[i] ⊕ original[i + 1]`.



Given an array `derived`, your task is to determine whether there exists a **valid binary array** `original` that could have formed `derived`.

Return _**true** if such an array exists or **false** otherwise._

  * A binary array is an array containing only **0's** and **1's**



**Example 1:**
    
    
    **Input:** derived = [1,1,0]
    **Output:** true
    **Explanation:** A valid original array that gives derived is [0,1,0].
    derived[0] = original[0] ⊕ original[1] = 0 ⊕ 1 = 1 
    derived[1] = original[1] ⊕ original[2] = 1 ⊕ 0 = 1
    derived[2] = original[2] ⊕ original[0] = 0 ⊕ 0 = 0
    

**Example 2:**
    
    
    **Input:** derived = [1,1]
    **Output:** true
    **Explanation:** A valid original array that gives derived is [0,1].
    derived[0] = original[0] ⊕ original[1] = 1
    derived[1] = original[1] ⊕ original[0] = 1
    

**Example 3:**
    
    
    **Input:** derived = [1,0]
    **Output:** false
    **Explanation:** There is no valid original array that gives derived.
    

**Constraints:**

  * `n == derived.length`
  * `1 <= n <= 10^5`
  * The values in `derived` are either **0's** or **1's**

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2683_NeighboringBitwiseXor_Approach1.java`](./Solution2683_NeighboringBitwiseXor_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

orginal: `A[0], A[1], .... A[n-1]`
derived: `A[0]^A[1], A[1]^A[2] .... A[n-1]^A[0]`

`xor(derived) = (A[0]^A[1])^(A[1]^A[2])^ .... ^(A[n-1]^A[0]) = 0`

The necessary and suffisant condition for `derived` to have an `original` is
`xor(derived) == 0`

Whend `original` and `derived` is binary sequence,
this equals to `sum(derived) % 2 == 0`.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/neighboring-bitwise-xor/solutions/3522095/)_

```java
import java.util.*;

public class Solution2683_NeighboringBitwiseXor_Approach1 {

    public boolean doesValidArrayExist(int[] derived) {
        // Create an original array initialized with 0.
        int[] original = new int[derived.length + 1];
        original[0] = 0;
        for (int i = 0; i < derived.length; i++) {
            original[i + 1] = derived[i] ^ original[i];
        }
        // Store the validation results in checkForZero and checkForOne respectively.
        boolean checkForZero = (original[0] == original[original.length - 1]);

        original[0] = 1;
        for (int i = 0; i < derived.length; i++) {
            original[i + 1] = derived[i] ^ original[i];
        }
        boolean checkForOne = (original[0] == original[original.length - 1]);

        return checkForZero || checkForOne;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2683_NeighboringBitwiseXor_Approach2.java`](./Solution2683_NeighboringBitwiseXor_Approach2.java)

```java
import java.util.*;

public class Solution2683_NeighboringBitwiseXor_Approach2 {

    public boolean doesValidArrayExist(int[] derived) {
        // Initialize the original array with 0 as the first element.
        List<Integer> original = new ArrayList<>();
        original.add(0);

        // Generate the original array based on derived and original[0] = 0.
        for (int i = 0; i < derived.length; i++) {
            original.add(derived[i] ^ original.get(i));
        }

        // Check if the array is valid by comparing the first and last elements.
        return original.get(0).equals(original.get(original.size() - 1));
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2683_NeighboringBitwiseXor_Approach3.java`](./Solution2683_NeighboringBitwiseXor_Approach3.java)

```java
import java.util.*;

public class Solution2683_NeighboringBitwiseXor_Approach3 {

    public boolean doesValidArrayExist(int[] derived) {
        int XOR = 0;
        for (int element : derived) {
            XOR = XOR ^ element;
        }
        return XOR == 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2683_NeighboringBitwiseXor_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2683_neighboring_bitwise_xor/java/Solution2683_NeighboringBitwiseXor_Approach1Test.java)
- [`Solution2683_NeighboringBitwiseXor_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2683_neighboring_bitwise_xor/java/Solution2683_NeighboringBitwiseXor_Approach2Test.java)
- [`Solution2683_NeighboringBitwiseXor_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2683_neighboring_bitwise_xor/java/Solution2683_NeighboringBitwiseXor_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
