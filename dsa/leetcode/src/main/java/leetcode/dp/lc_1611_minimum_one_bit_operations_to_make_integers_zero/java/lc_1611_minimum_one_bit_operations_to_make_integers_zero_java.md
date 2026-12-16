<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1611 — Minimum One Bit Operations to Make Integers Zero

### *Dynamic Programming · Math, Dynamic Programming, Bit Manipulation, Recursion, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1611** | 🔴 Hard | Math, Dynamic Programming, Bit Manipulation, Recursion, Memoization | [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1.java`](./Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1.java) · [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2.java`](./Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2.java) · [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3.java`](./Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-one-bit-operations-to-make-integers-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, you must transform it into `0` using the following operations any number of times:

  * Change the rightmost (`0^th`) bit in the binary representation of `n`.
  * Change the `i^th` bit in the binary representation of `n` if the `(i-1)^th` bit is set to `1` and the `(i-2)^th` through `0^th` bits are set to `0`.



Return _the minimum number of operations to transform_`n` _into_`0` _._

**Example 1:**
    
    
    **Input:** n = 3
    **Output:** 2
    **Explanation:** The binary representation of 3 is "11".
    "_1_ 1" -> "_0_ 1" with the 2^nd operation since the 0^th bit is 1.
    "0 _1_ " -> "0 _0_ " with the 1^st operation.
    

**Example 2:**
    
    
    **Input:** n = 6
    **Output:** 4
    **Explanation:** The binary representation of 6 is "110".
    "_1_ 10" -> "_0_ 10" with the 2^nd operation since the 1^st bit is 1 and 0^th through 0^th bits are 0.
    "01 _0_ " -> "01 _1_ " with the 1^st operation.
    "0 _1_ 1" -> "0 _0_ 1" with the 2^nd operation since the 0^th bit is 1.
    "00 _1_ " -> "00 _0_ " with the 1^st operation.
    

**Constraints:**

  * `0 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1.java`](./Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Assume a number `1101001`
Starting from left to right to save number of operations
`1000000->0` takes 2^7-1 = 127 steps
`0100000->0` takes 2^6-1 = 63 steps
`0001000->0` takes 2^4-1 = 15 steps
`0000001->0` takes 2^1-1 = 1 step

Hence Can be said
`1 -> 0` needs `1` operation,
`2 -> 0` needs `3` operations,
`4 -> 0` needs `7` operations,
`2^k` needs `2^(k+1)-1` operations.

**Approach**

`1101001` : Required steps  = 127-63+15-1 = 78

- Let steps `x` to convert `000000` to `100000`.
- But, since `1101001` already has 1 in the 5th bit from right, some steps will be saved.
- Saved steps `y = Number of steps needed to convert 000000 to 100000`
- Hence not all the `2^(6+1) - 1` steps to convert `1000000 -> 0` as `0100000` can be obtained in less number of steps.

For `0100000 -> 0`, we need to add its `2^6-1` steps
For `0001000 -> 0`, we need to add its `2^4-1` steps
For `0000001 -> 0`, we need to add its `2^1-1` steps

Result = `2^(7)-1` - `2^6-1` + `2^4-1` - `2^1-1`

**Complexity**

- Time complexity: O ( log N )
- Space complexity: O ( 1 )

_Explanation source: [original post](https://leetcode.com/problems/minimum-one-bit-operations-to-make-integers-zero/solutions/4344637/)_

```java
import java.util.*;

public class Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1 {
    public int minimumOneBitOperations(int n) {
        if (n == 0) {
            return 0;
        }
        
        int k = 0;
        int curr = 1;
        while (curr * 2 <= n) {
            curr *= 2;
            k++;
        }
        
        return (1 << (k + 1)) - 1 - minimumOneBitOperations(n ^ curr);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2.java`](./Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2.java)

```java
import java.util.*;

public class Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2 {
    public int minimumOneBitOperations(int n) {
        int ans = 0;
        int k = 0;
        int mask = 1;
        
        while (mask <= n) {
            if ((n & mask) != 0) {
                ans = (1 << (k + 1)) - 1 - ans;
            }
            
            mask <<= 1;
            k++;
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3.java`](./Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3.java)

```java
import java.util.*;

public class Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3 {
    public int minimumOneBitOperations(int n) {
        int ans = n;
        ans ^= ans >> 16;
        ans ^= ans >> 8;
        ans ^= ans >> 4;
        ans ^= ans >> 2;
        ans ^= ans >> 1;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1611_minimum_one_bit_operations_to_make_integers_zero/java/Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1Test.java)
- [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1611_minimum_one_bit_operations_to_make_integers_zero/java/Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2Test.java)
- [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1611_minimum_one_bit_operations_to_make_integers_zero/java/Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
