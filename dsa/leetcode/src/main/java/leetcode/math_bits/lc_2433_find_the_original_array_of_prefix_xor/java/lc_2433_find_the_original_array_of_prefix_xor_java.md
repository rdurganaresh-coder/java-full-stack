<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2433 — Find The Original Array of Prefix Xor

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2433** | 🟡 Medium | Array, Bit Manipulation | [`Solution2433_FindTheOriginalArrayOfPrefixXor_Approach1.java`](./Solution2433_FindTheOriginalArrayOfPrefixXor_Approach1.java) · [`Solution2433_FindTheOriginalArrayOfPrefixXor_Approach2.java`](./Solution2433_FindTheOriginalArrayOfPrefixXor_Approach2.java) · [`Solution2433_FindTheOriginalArrayOfPrefixXor_Approach3.java`](./Solution2433_FindTheOriginalArrayOfPrefixXor_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-original-array-of-prefix-xor/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an **integer** array `pref` of size `n`. Find and return _the array_`arr` _of size_`n` _that satisfies_ :

  * `pref[i] = arr[0] ^ arr[1] ^ ... ^ arr[i]`.



Note that `^` denotes the **bitwise-xor** operation.

It can be proven that the answer is **unique**.

**Example 1:**
    
    
    **Input:** pref = [5,2,0,3,1]
    **Output:** [5,7,2,3,2]
    **Explanation:** From the array [5,7,2,3,2] we have the following:
    - pref[0] = 5.
    - pref[1] = 5 ^ 7 = 2.
    - pref[2] = 5 ^ 7 ^ 2 = 0.
    - pref[3] = 5 ^ 7 ^ 2 ^ 3 = 3.
    - pref[4] = 5 ^ 7 ^ 2 ^ 3 ^ 2 = 1.
    

**Example 2:**
    
    
    **Input:** pref = [13]
    **Output:** [13]
    **Explanation:** We have pref[0] = arr[0] = 13.
    

**Constraints:**

  * `1 <= pref.length <= 10^5`
  * `0 <= pref[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2433_FindTheOriginalArrayOfPrefixXor_Approach1.java`](./Solution2433_FindTheOriginalArrayOfPrefixXor_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Do this first:
Given `pref`, find `arr` that
`pref[i] = arr[0] + arr[1] + ... + arr[i]`
`pref` is prefix sum of `arr`

The solution is simple:

Now we are doing something similar for this problem.
<br>

**Explanation**

Since `pref` is the prefix array,
it\'s calculated from `arr` one by one,
we can doing this process reverssely to recover the original array.

Since
`pref[i] = pref[i-1] ^ A[i]`
so we have
`pref[i] ^ pref[i-1] = A[i]`

So we simply change `-` to `^` in the intuition solution

The reverse operation of `+` is `-`
The reverse operation of `^` is still `^`
More general, we can apply this solution to prefix of any operation.
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

**Pythonic2**

_Explanation source: [original post](https://leetcode.com/problems/find-the-original-array-of-prefix-xor/solutions/2678904/)_

```java
import java.util.*;

public class Solution2433_FindTheOriginalArrayOfPrefixXor_Approach1 {
    public int[] findArray(int[] pref) {
        int n = pref.length;
        
        int[] arr = new int[n];
        arr[0] = pref[0];
        for (int i = 1; i < n; i++) {
            arr[i] = pref[i] ^ pref[i - 1];
        }
        
        return arr;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2433_FindTheOriginalArrayOfPrefixXor_Approach2.java`](./Solution2433_FindTheOriginalArrayOfPrefixXor_Approach2.java)

```java
import java.util.*;

public class Solution2433_FindTheOriginalArrayOfPrefixXor_Approach2 {
    public int[] findArray(int[] pref) {
        int n = pref.length;

        for (int i = n - 1; i > 0; i--) {
            pref[i] = pref[i] ^ pref[i - 1];
        }

        return pref;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution2433_FindTheOriginalArrayOfPrefixXor_Approach3.java`](./Solution2433_FindTheOriginalArrayOfPrefixXor_Approach3.java)

```java
import java.util.*;

public class Solution2433_FindTheOriginalArrayOfPrefixXor_Approach3 {
    public int[] findArray(int[] pref) {
        int n = pref.length;
        int[] arr = new int[n];
        arr[0] = pref[0];

        for(int i = 1; i < n; i++)
            arr[i] = pref[i]^pref[i-1];

        return arr;    
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2433_FindTheOriginalArrayOfPrefixXor_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2433_find_the_original_array_of_prefix_xor/java/Solution2433_FindTheOriginalArrayOfPrefixXor_Approach1Test.java)
- [`Solution2433_FindTheOriginalArrayOfPrefixXor_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2433_find_the_original_array_of_prefix_xor/java/Solution2433_FindTheOriginalArrayOfPrefixXor_Approach2Test.java)
- [`Solution2433_FindTheOriginalArrayOfPrefixXor_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2433_find_the_original_array_of_prefix_xor/java/Solution2433_FindTheOriginalArrayOfPrefixXor_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
