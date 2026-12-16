<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2317 — Maximum XOR After Operations

### *Bit Manipulation & Math · Array, Math, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2317** | 🟡 Medium | Array, Math, Bit Manipulation | [`Solution2317_MaximumXorAfterOperations.java`](./Solution2317_MaximumXorAfterOperations.java) | [Open Problem](https://leetcode.com/problems/maximum-xor-after-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. In one operation, select **any** non-negative integer `x` and an index `i`, then **update** `nums[i]` to be equal to `nums[i] AND (nums[i] XOR x)`.

Note that `AND` is the bitwise AND operation and `XOR` is the bitwise XOR operation.

Return _the**maximum** possible bitwise XOR of all elements of _`nums` _after applying the operation**any number** of times_.

**Example 1:**
    
    
    **Input:** nums = [3,2,4,6]
    **Output:** 7
    **Explanation:** Apply the operation with x = 4 and i = 3, num[3] = 6 AND (6 XOR 4) = 6 AND 2 = 2.
    Now, nums = [3, 2, 4, 2] and the bitwise XOR of all the elements = 3 XOR 2 XOR 4 XOR 2 = 7.
    It can be shown that 7 is the maximum possible bitwise XOR.
    Note that other operations may be used to achieve a bitwise XOR of 7.

**Example 2:**
    
    
    **Input:** nums = [1,2,3,9,2]
    **Output:** 11
    **Explanation:** Apply the operation zero times.
    The bitwise XOR of all the elements = 1 XOR 2 XOR 3 XOR 9 XOR 2 = 11.
    It can be shown that 11 is the maximum possible bitwise XOR.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2317_MaximumXorAfterOperations.java`](./Solution2317_MaximumXorAfterOperations.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

The maximum possible result is `res = A[0] || A[1] || A[2] ... ` and it\'s realisiable.

**Prove**

Now we approve it\'s realisiable.
Assume result is `best = XOR(A[i])` and `best < res` above.
There is at least one bit difference between `best` and `res`, assume it\'s `x = 1 << k`.

We can find at least a `A[i]` that `A[i] & x = x`.

we apply `x` on `A[i]`, `A[i]` is updated to `A[i] & (A[i] ^ x) = A[i] ^ x`.
We had `best = XOR(A[i])` as said above,
now we have `best2 = XOR(A[i]) ^ x`,
so we get a better `best2 > best`, where we prove by contradiction.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-after-operations/solutions/2195929/)_

```java
import java.util.*;

public class Solution2317_MaximumXorAfterOperations {
    public int maximumXOR(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2317_MaximumXorAfterOperationsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2317_maximum_xor_after_operations/java/Solution2317_MaximumXorAfterOperationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
