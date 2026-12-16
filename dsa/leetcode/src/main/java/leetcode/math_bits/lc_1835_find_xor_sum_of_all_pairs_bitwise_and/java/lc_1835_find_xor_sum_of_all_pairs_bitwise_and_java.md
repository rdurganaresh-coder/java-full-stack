<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1835 — Find XOR Sum of All Pairs Bitwise AND

### *Bit Manipulation & Math · Array, Math, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1835** | 🔴 Hard | Array, Math, Bit Manipulation | [`Solution1835_FindXorSumOfAllPairsBitwiseAnd.java`](./Solution1835_FindXorSumOfAllPairsBitwiseAnd.java) | [Open Problem](https://leetcode.com/problems/find-xor-sum-of-all-pairs-bitwise-and/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **XOR sum** of a list is the bitwise `XOR` of all its elements. If the list only contains one element, then its **XOR sum** will be equal to this element.

  * For example, the **XOR sum** of `[1,2,3,4]` is equal to `1 XOR 2 XOR 3 XOR 4 = 4`, and the **XOR sum** of `[3]` is equal to `3`.



You are given two **0-indexed** arrays `arr1` and `arr2` that consist only of non-negative integers.

Consider the list containing the result of `arr1[i] AND arr2[j]` (bitwise `AND`) for every `(i, j)` pair where `0 <= i < arr1.length` and `0 <= j < arr2.length`.

Return _the**XOR sum** of the aforementioned list_.

**Example 1:**
    
    
    **Input:** arr1 = [1,2,3], arr2 = [6,5]
    **Output:** 0
    **Explanation:** The list = [1 AND 6, 1 AND 5, 2 AND 6, 2 AND 5, 3 AND 6, 3 AND 5] = [0,1,2,0,2,1].
    The XOR sum = 0 XOR 1 XOR 2 XOR 0 XOR 2 XOR 1 = 0.
    

**Example 2:**
    
    
    **Input:** arr1 = [12], arr2 = [4]
    **Output:** 4
    **Explanation:** The list = [12 AND 4] = [4]. The XOR sum = 4.
    

**Constraints:**

  * `1 <= arr1.length, arr2.length <= 10^5`
  * `0 <= arr1[i], arr2[j] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 100 Beats... Best approach...  — [`Solution1835_FindXorSumOfAllPairsBitwiseAnd.java`](./Solution1835_FindXorSumOfAllPairsBitwiseAnd.java)

#### 📝 Explanation

**Approach**

(a&b)^(a&c)= a&(b^c)

**Complexity**

- Time complexity:
O(n)

- Space complexity:
- O(1)

_Explanation source: [original post](https://leetcode.com/problems/find-xor-sum-of-all-pairs-bitwise-and/solutions/6367261/)_

```java
import java.util.*;

public class Solution1835_FindXorSumOfAllPairsBitwiseAnd {
    public int getXORSum(int[] arr1, int[] arr2) {
  int xor1=0;
  int xor2=0;
  for(int i=0;i<arr1.length;i++){
    xor1=xor1^arr1[i];
  }
   for(int j=0;j<arr2.length;j++){
    xor2=xor2^arr2[j];
  }
       return xor1&xor2;
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1835_FindXorSumOfAllPairsBitwiseAndTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1835_find_xor_sum_of_all_pairs_bitwise_and/java/Solution1835_FindXorSumOfAllPairsBitwiseAndTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
