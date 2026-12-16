<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3514 — Number of Unique XOR Triplets II

### *Bit Manipulation & Math · Array, Math, Bit Manipulation, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3514** | 🟡 Medium | Array, Math, Bit Manipulation, Enumeration | [`Solution3514_NumberOfUniqueXorTripletsIi_Approach1.java`](./Solution3514_NumberOfUniqueXorTripletsIi_Approach1.java) · [`Solution3514_NumberOfUniqueXorTripletsIi_Approach2.java`](./Solution3514_NumberOfUniqueXorTripletsIi_Approach2.java) · [`Solution3514_NumberOfUniqueXorTripletsIi_Approach3.java`](./Solution3514_NumberOfUniqueXorTripletsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-unique-xor-triplets-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

A **XOR triplet** is defined as the XOR of three elements `nums[i] XOR nums[j] XOR nums[k]` where `i <= j <= k`.

Return the number of **unique** XOR triplet values from all possible triplets `(i, j, k)`.

**Example 1:**

**Input:** nums = [1,3]

**Output:** 2

**Explanation:**

The possible XOR triplet values are:

  * `(0, 0, 0) → 1 XOR 1 XOR 1 = 1`
  * `(0, 0, 1) → 1 XOR 1 XOR 3 = 3`
  * `(0, 1, 1) → 1 XOR 3 XOR 3 = 1`
  * `(1, 1, 1) → 3 XOR 3 XOR 3 = 3`



The unique XOR values are `{1, 3}`. Thus, the output is 2.

**Example 2:**

**Input:** nums = [6,7,8,9]

**Output:** 4

**Explanation:**

The possible XOR triplet values are `{6, 7, 8, 9}`. Thus, the output is 4.

**Constraints:**

  * `1 <= nums.length <= 1500`
  * `1 <= nums[i] <= 1500`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3514_NumberOfUniqueXorTripletsIi_Approach1.java`](./Solution3514_NumberOfUniqueXorTripletsIi_Approach1.java)

```java
import java.util.*;

public class Solution3514_NumberOfUniqueXorTripletsIi_Approach1 {

    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;
        int m = 0;
        for (int v : nums) {
            m = Math.max(m, v);
        }
        int u = 1;
        while (u <= m) {
            u <<= 1;
        }
        boolean[] s = new boolean[u];
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                s[nums[i] ^ nums[j]] = true;
            }
        }
        boolean[] t = new boolean[u];
        for (int x = 0; x < u; x++) {
            if (!s[x]) {
                continue;
            }
            for (int v : nums) {
                t[x ^ v] = true;
            }
        }
        int ans = 0;
        for (boolean b : t) {
            if (b) {
                ans++;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3514_NumberOfUniqueXorTripletsIi_Approach2.java`](./Solution3514_NumberOfUniqueXorTripletsIi_Approach2.java)

```java
import java.util.*;

public class Solution3514_NumberOfUniqueXorTripletsIi_Approach2 {

    public int uniqueXorTriplets(int[] nums) {
        int m = 0;
        for (int v : nums) {
            m = Math.max(m, v);
        }
        int u = 1;
        while (u <= m) {
            u <<= 1;
        }
        boolean[] one = new boolean[u];
        boolean[] two = new boolean[u];
        boolean[] three = new boolean[u];
        for (int v : nums) {
            one[v] = true;
            for (int x = 0; x < u; x++) {
                if (one[x]) {
                    two[x ^ v] = true;
                }
            }
        }
        for (int v : nums) {
            for (int x = 0; x < u; x++) {
                if (two[x]) {
                    three[x ^ v] = true;
                }
            }
        }
        int ans = 0;
        for (boolean b : three) {
            if (b) {
                ans++;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: XOR State Compression  | video solution available — [`Solution3514_NumberOfUniqueXorTripletsIi_Approach3.java`](./Solution3514_NumberOfUniqueXorTripletsIi_Approach3.java)

#### 📝 Explanation

**Intuition**

**steps**

1. brute force is taking every possible triplet (i,j,k) such that i<=j<=k
- then compute the triplet xor and store in a set. then the size of the set will be the number of unique xor values.
- but total possible triplet = O(n^3) and for n<=1500, it is not possible to generate all triplets.
2. can we do it in O(n^2) ??
- yes
- a^b^c = (a^b)^c => associative property
- take every possible pair (a,b) and take xor a^b and store
but possible values of a<=1500 and b<=1500.
so total pairs = 1500 * 1500
- since nums[i]<=1500 < 2^11 (= 2048). So total possible Xor values are [0..2047] i.e. 2048 total.
- though we have 1500*1500 pairs but unique xor values are only 2048.
3. treat every pair XOR as the first two elements of the triplet.
- For every stored XOR value x, XOR it with every element in the array.
- Triplet XOR = x ^ nums[k]

**time complexity**

total pairs = O(n^2)
unique pair xor values = 2048, we xor with every array element
so it takes 2048*n

so overall = O(n^2 + 2048*n) which equals O(n^2)

_Explanation source: [original post](https://leetcode.com/problems/number-of-unique-xor-triplets-ii/solutions/8415634/)_

```java
import java.util.*;

public class Solution3514_NumberOfUniqueXorTripletsIi_Approach3 {
    public int uniqueXorTriplets(int[] nums) {
        final int MAX_XOR = 2048;

        boolean[] pairXor = new boolean[MAX_XOR];
        boolean[] tripletXor = new boolean[MAX_XOR];

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                pairXor[nums[i] ^ nums[j]] = true;
            }
        }

        for (int x = 0; x < MAX_XOR; x++) {
            if (!pairXor[x]) continue;

            for (int v : nums) {
                tripletXor[x ^ v] = true;
            }
        }

        int count = 0;
        for (boolean exists : tripletXor) {
            if (exists) count++;
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3514_NumberOfUniqueXorTripletsIi_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3514_number_of_unique_xor_triplets_ii/java/Solution3514_NumberOfUniqueXorTripletsIi_Approach1Test.java)
- [`Solution3514_NumberOfUniqueXorTripletsIi_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3514_number_of_unique_xor_triplets_ii/java/Solution3514_NumberOfUniqueXorTripletsIi_Approach2Test.java)
- [`Solution3514_NumberOfUniqueXorTripletsIi_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3514_number_of_unique_xor_triplets_ii/java/Solution3514_NumberOfUniqueXorTripletsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
