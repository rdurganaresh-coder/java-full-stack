<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1830 — Minimum Number of Operations to Make String Sorted

### *Bit Manipulation & Math · Hash Table, Math, String, Combinatorics, Counting, Fermat's Little Theorem*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1830** | 🔴 Hard | Hash Table, Math, String, Combinatorics, Counting, Fermat's Little Theorem | [`Solution1830_MinimumNumberOfOperationsToMakeStringSorted.java`](./Solution1830_MinimumNumberOfOperationsToMakeStringSorted.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-make-string-sorted/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` (**0-indexed**)​​​​​​. You are asked to perform the following operation on `s`​​​​​​ until you get a sorted string:

  1. Find **the largest index** `i` such that `1 <= i < s.length` and `s[i] < s[i - 1]`.
  2. Find **the largest index** `j` such that `i <= j < s.length` and `s[k] < s[i - 1]` for all the possible values of `k` in the range `[i, j]` inclusive.
  3. Swap the two characters at indices `i - 1`​​​​ and `j`​​​​​.
  4. Reverse the suffix starting at index `i`​​​​​​.



Return _the number of operations needed to make the string sorted._ Since the answer can be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** s = "cba"
    **Output:** 5
    **Explanation:** The simulation goes as follows:
    Operation 1: i=2, j=2. Swap s[1] and s[2] to get s="cab", then reverse the suffix starting at 2. Now, s="cab".
    Operation 2: i=1, j=2. Swap s[0] and s[2] to get s="bac", then reverse the suffix starting at 1. Now, s="bca".
    Operation 3: i=2, j=2. Swap s[1] and s[2] to get s="bac", then reverse the suffix starting at 2. Now, s="bac".
    Operation 4: i=1, j=1. Swap s[0] and s[1] to get s="abc", then reverse the suffix starting at 1. Now, s="acb".
    Operation 5: i=2, j=2. Swap s[1] and s[2] to get s="abc", then reverse the suffix starting at 2. Now, s="abc".
    

**Example 2:**
    
    
    **Input:** s = "aabaa"
    **Output:** 2
    **Explanation:** The simulation goes as follows:
    Operation 1: i=3, j=4. Swap s[2] and s[4] to get s="aaaab", then reverse the substring starting at 3. Now, s="aaaba".
    Operation 2: i=4, j=4. Swap s[3] and s[4] to get s="aaaab", then reverse the substring starting at 4. Now, s="aaaab".
    

**Constraints:**

  * `1 <= s.length <= 3000`
  * `s`​​​​​​ consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Inverse of next_permutation | O(n) | Combinatorics |  — [`Solution1830_MinimumNumberOfOperationsToMakeStringSorted.java`](./Solution1830_MinimumNumberOfOperationsToMakeStringSorted.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**[The steps described in the question are the reverse of next_permutation.](https://leetcode.com/problems/next-permutation/description/)**

- After each step, we are apply prev_permutation.
- The first word in the dictionary is always in sorted order.
- We need to find the rank of the given word in the dictionary.

**Approach**

<!-- Describe your approach to solving the problem. -->
To find the rank of a word in a dictionary, we can follow this algorithm:

- For each character in the word, count how many smaller characters appear to its right.
- Use this count to determine how many words can be formed with those smaller characters.
- Sum these counts to get the word’s position (rank) in the dictionary.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
> $$O(n)$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
> $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-string-sorted/solutions/7060704/)_

```java
import java.util.*;

public class Solution1830_MinimumNumberOfOperationsToMakeStringSorted {
    long MOD = 1000000007L;

    public int makeStringSorted(String s) {
        int n = s.length();
        long[] fac = new long[n + 1];
        long[] invFac = new long[n + 1];

        // initialize factorial and inverse factorial arrays
        for (int i = 0; i <= n; i++) {
            fac[i] = 1;
            invFac[i] = 1;
        }
        fillFactorial(fac, invFac, n);

        int[] freq = new int[26];
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        long ans = 0;
        for (int i = 0; i < n; i++) {
            int smallRight = 0;
            for (int j = 0; j < s.charAt(i) - 'a'; j++) {
                smallRight += freq[j] % MOD;
            }

            int rem = n - i - 1;
            long temp = 1;
            temp = (temp * fac[rem]) % MOD;
            temp = (temp * smallRight) % MOD;

            for (int x : freq) {
                if (x > 1) {
                    temp = (temp * invFac[x]) % MOD;
                }
            }

            freq[s.charAt(i) - 'a']--;
            ans = (ans + temp) % MOD;
        }

        return (int) (ans % MOD);
    }

    long modPow(long x, long n) {
        if (x == 1 || n == 0) return 1;
        if (n == 1) return x % MOD;

        if (n % 2 == 1) {
            return (x * modPow((x * x) % MOD, n / 2)) % MOD;
        }
        return modPow((x * x) % MOD, n / 2) % MOD;
    }

    void fillFactorial(long[] fac, long[] invFac, int n) {
        for (int i = 1; i <= n; i++) {
            fac[i] = (fac[i - 1] * i) % MOD;
        }
        invFac[n] = modPow(fac[n], MOD - 2);
        for (int i = n; i >= 1; i--) {
            invFac[i - 1] = (invFac[i] * i) % MOD;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1830_MinimumNumberOfOperationsToMakeStringSortedTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1830_minimum_number_of_operations_to_make_string_sorted/java/Solution1830_MinimumNumberOfOperationsToMakeStringSortedTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
