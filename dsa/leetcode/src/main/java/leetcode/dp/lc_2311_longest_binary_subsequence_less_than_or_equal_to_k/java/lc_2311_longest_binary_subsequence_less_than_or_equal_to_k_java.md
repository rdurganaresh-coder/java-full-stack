<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2311 — Longest Binary Subsequence Less Than or Equal to K

### *Dynamic Programming · String, Dynamic Programming, Greedy, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2311** | 🟡 Medium | String, Dynamic Programming, Greedy, Memoization | [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1.java`](./Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1.java) · [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2.java`](./Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2.java) | [Open Problem](https://leetcode.com/problems/longest-binary-subsequence-less-than-or-equal-to-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `s` and a positive integer `k`.

Return _the length of the**longest** subsequence of _`s` _that makes up a**binary** number less than or equal to_ `k`.

Note:

  * The subsequence can contain **leading zeroes**.
  * The empty string is considered to be equal to `0`.
  * A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.



**Example 1:**
    
    
    **Input:** s = "1001010", k = 5
    **Output:** 5
    **Explanation:** The longest subsequence of s that makes up a binary number less than or equal to 5 is "00010", as this number is equal to 2 in decimal.
    Note that "00100" and "00101" are also possible, which are equal to 4 and 5 in decimal, respectively.
    The length of this subsequence is 5, so 5 is returned.
    

**Example 2:**
    
    
    **Input:** s = "00101001", k = 1
    **Output:** 6
    **Explanation:** "000001" is the longest subsequence of s that makes up a binary number less than or equal to 1, as this number is equal to 1 in decimal.
    The length of this subsequence is 6, so 6 is returned.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'0'` or `'1'`.
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1.java`](./Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1.java)

```java
import java.util.*;

public class Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1 {

    public int longestSubsequence(String s, int k) {
        int sm = 0;
        int cnt = 0;
        int bits = (int) (Math.log(k) / Math.log(2)) + 1;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(s.length() - 1 - i);
            if (ch == '1') {
                if (i < bits && sm + (1 << i) <= k) {
                    sm += 1 << i;
                    cnt++;
                }
            } else {
                cnt++;
            }
        }
        return cnt;
    }
}
```

### 💡 Approach 2: CPP / JAVA / PYTHON / GO ||🫅Greedy ||👍100% beats ||😊easy to understand — [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2.java`](./Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

We are given a binary string `s` and an integer `k`. The goal is to find the length of the longest subsequence of `s` (not necessarily contiguous) which, when converted to a decimal number, is less than or equal to `k`.

The optimal idea is to include as many `'0'`s as possible because they contribute nothing to the value but increase the length. For `'1'`, we include it only if its contribution (based on its position from the end) keeps the total value within `k`.

---

**🚀 Approach**

1. Traverse the string from the **rightmost (least significant bit)** to the left.
2. Keep track of:
   - `power`: The power of 2 corresponding to each `'1'` bit.
   - `val`: The decimal value of the selected bits.
   - `count`: The length of the valid subsequence.
3. Always include `'0'` bits (as they don't increase the value).
4. Include `'1'` bits only if the resulting value is still ≤ `k`.

We also limit the power to 31 or 32 to avoid overflow on 32-bit or 64-bit integers.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n)$$
- **Space complexity:** $$O(1)$$

---

**✅ Code**

**🔹 C++**

**🔸 Java**

**🐍 Python**

**🟦 Go**

_Explanation source: [original post](https://leetcode.com/problems/longest-binary-subsequence-less-than-or-equal-to-k/solutions/6886617/)_

```java
import java.util.*;

public class Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2 {
    public int longestSubsequence(String s, int k) {
        int power = 0;
        int count = 0;
        long val = 0;
        int n = s.length();

        for (int i = n - 1; i >= 0; i--) {
            char c = s.charAt(i);
            if (c == '0') {
                count++;
            } else {
                if (power < 32) {
                    val += (1L << power);
                    if (val <= k) count++;
                }
            }
            power++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2311_longest_binary_subsequence_less_than_or_equal_to_k/java/Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1Test.java)
- [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2311_longest_binary_subsequence_less_than_or_equal_to_k/java/Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
