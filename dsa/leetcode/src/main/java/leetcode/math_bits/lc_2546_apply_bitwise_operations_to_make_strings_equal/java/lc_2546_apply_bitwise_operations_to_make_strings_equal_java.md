<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2546 — Apply Bitwise Operations to Make Strings Equal

### *Bit Manipulation & Math · String, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2546** | 🟡 Medium | String, Bit Manipulation | [`Solution2546_ApplyBitwiseOperationsToMakeStringsEqual.java`](./Solution2546_ApplyBitwiseOperationsToMakeStringsEqual.java) | [Open Problem](https://leetcode.com/problems/apply-bitwise-operations-to-make-strings-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed binary** strings `s` and `target` of the same length `n`. You can do the following operation on `s` **any** number of times:

  * Choose two **different** indices `i` and `j` where `0 <= i, j < n`.
  * Simultaneously, replace `s[i]` with (`s[i]` **OR** `s[j]`) and `s[j]` with (`s[i]` **XOR** `s[j]`).



For example, if `s = "0110"`, you can choose `i = 0` and `j = 2`, then simultaneously replace `s[0]` with (`s[0]` **OR** `s[2]` = `0` **OR** `1` = `1`), and `s[2]` with (`s[0]` **XOR** `s[2]` = `0` **XOR** `1` = `1`), so we will have `s = "1110"`.

Return `true` _if you can make the string_`s` _equal to_`target` _, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** s = "1010", target = "0110"
    **Output:** true
    **Explanation:** We can do the following operations:
    - Choose i = 2 and j = 0. We have now s = "**_0_** 0** _1_** 0".
    - Choose i = 2 and j = 1. We have now s = "0** _11_** 0".
    Since we can make s equal to target, we return true.
    

**Example 2:**
    
    
    **Input:** s = "11", target = "00"
    **Output:** false
    **Explanation:** It is not possible to make s equal to target with any number of operations.
    

**Constraints:**

  * `n == s.length == target.length`
  * `2 <= n <= 10^5`
  * `s` and `target` consist of only the digits `0` and `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: 2546. Apply Bitwise Operations to Make Strings Equal — [`Solution2546_ApplyBitwiseOperationsToMakeStringsEqual.java`](./Solution2546_ApplyBitwiseOperationsToMakeStringsEqual.java)

#### 📝 Explanation

**Intuition**

- The problem asks if we can transform a binary string `s` into `target` using a specific set of bitwise operations on any pair of indices.
- By examining the allowed operations (OR and XOR) from the provided truth table, we can see how pairs transform:
  - `0` and `0` become `0` and `0` (no change).
  - `1` and `0` become `1` and `1` (an existing `1` can turn a `0` into a `1`).
  - `1` and `1` become `1` and `0` (an existing `1` can turn another `1` into a `0`).
- The critical takeaway is that as long as we have at least one `1` in our string, it acts as a "seed". We can use it to spawn more `1`s or erase other `1`s. We can shape the string into virtually any combination we want.
- The only hard limitation is an all-`0` string. If there are no `1`s, `0 | 0` and `0 ^ 0` will only ever produce more `0`s. We can never create something from nothing.
- Therefore, transformation is possible if and only if both strings have at least one `1`, or both strings have absolutely no `1`s (meaning they are already identical all-`0` strings).

**Approach**

1. Check if the initial string `s` contains the character `1` by using the built-in `s.contains("1")` method. This returns a boolean.
2. Check if the destination string `target` contains the character `1` using `target.contains("1")`.
3. Compare the two boolean values using the equality operator `==`.
4. If both strings contain at least one `1`, or if both strings lack a `1` entirely, the statement evaluates to `true`, correctly indicating a valid transformation.
5. If only one string has a `1` and the other does not, the statement evaluates to `false`, correctly indicating an impossible transformation.
6. Return the resulting boolean expression.

_Explanation source: [original post](https://leetcode.com/problems/apply-bitwise-operations-to-make-strings-equal/solutions/7745766/)_

```java
import java.util.*;

public class Solution2546_ApplyBitwiseOperationsToMakeStringsEqual {
    public boolean makeStringsEqual(String s, String target) {
        /*
                OR                      XOR
            0 || 0 -> 0             0 ^ 0 -> 0
            0 || 1 -> 1             0 ^ 1 -> 1
            1 || 0 -> 1             1 ^ 0 -> 1
            1 || 1 -> 1             1 ^ 1 -> 0             
        */
        return s.contains("1") == target.contains("1");
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2546_ApplyBitwiseOperationsToMakeStringsEqualTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2546_apply_bitwise_operations_to_make_strings_equal/java/Solution2546_ApplyBitwiseOperationsToMakeStringsEqualTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
