<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2983 — Palindrome Rearrangement Queries

### *Strings · Array, Hash Table, String, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2983** | 🔴 Hard | Array, Hash Table, String, Prefix Sum | [`Solution2983_PalindromeRearrangementQueries.java`](./Solution2983_PalindromeRearrangementQueries.java) | [Open Problem](https://leetcode.com/problems/palindrome-rearrangement-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s` having an **even** length `n`.

You are also given a **0-indexed** 2D integer array, `queries`, where `queries[i] = [a_i, b_i, c_i, d_i]`.

For each query `i`, you are allowed to perform the following operations:

  * Rearrange the characters within the **substring** `s[a_i:b_i]`, where `0 <= a_i <= b_i < n / 2`.
  * Rearrange the characters within the **substring** `s[c_i:d_i]`, where `n / 2 <= c_i <= d_i < n`.



For each query, your task is to determine whether it is possible to make `s` a **palindrome** by performing the operations.

Each query is answered **independently** of the others.

Return _a**0-indexed** array _`answer` _, where_`answer[i] == true` _if it is possible to make_`s` _a palindrome by performing operations specified by the_`i^th` _query, and_`false` _otherwise._

  * A **substring** is a contiguous sequence of characters within a string.
  * `s[x:y]` represents the substring consisting of characters from the index `x` to index `y` in `s`, **both inclusive**.



**Example 1:**
    
    
    **Input:** s = "abcabc", queries = [[1,1,3,5],[0,2,5,5]]
    **Output:** [true,true]
    **Explanation:** In this example, there are two queries:
    In the first query:
    - a_0 = 1, b_0 = 1, c_0 = 3, d_0 = 5.
    - So, you are allowed to rearrange s[1:1] => a _b_ cabc and s[3:5] => abc _abc_.
    - To make s a palindrome, s[3:5] can be rearranged to become => abc _cba_.
    - Now, s is a palindrome. So, answer[0] = true.
    In the second query:
    - a_1 = 0, b_1 = 2, c_1 = 5, d_1 = 5.
    - So, you are allowed to rearrange s[0:2] => _abc_ abc and s[5:5] => abcab _c_.
    - To make s a palindrome, s[0:2] can be rearranged to become => _cba_ abc.
    - Now, s is a palindrome. So, answer[1] = true.
    

**Example 2:**
    
    
    **Input:** s = "abbcdecbba", queries = [[0,2,7,9]]
    **Output:** [false]
    **Explanation:** In this example, there is only one query.
    a_0 = 0, b_0 = 2, c_0 = 7, d_0 = 9.
    So, you are allowed to rearrange s[0:2] => _abb_ cdecbba and s[7:9] => abbcdec _bba_.
    It is not possible to make s a palindrome by rearranging these substrings because s[3:6] is not a palindrome.
    So, answer[0] = false.

**Example 3:**
    
    
    **Input:** s = "acbcab", queries = [[1,2,4,5]]
    **Output:** [true]
    **Explanation:** In this example, there is only one query.
    a_0 = 1, b_0 = 2, c_0 = 4, d_0 = 5.
    So, you are allowed to rearrange s[1:2] => a _cb_ cab and s[4:5] => acbc _ab_.
    To make s a palindrome s[1:2] can be rearranged to become a _bc_ cab.
    Then, s[4:5] can be rearranged to become abcc _ba_.
    Now, s is a palindrome. So, answer[0] = true.

**Constraints:**

  * `2 <= n == s.length <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 4`
  * `a_i == queries[i][0], b_i == queries[i][1]`
  * `c_i == queries[i][2], d_i == queries[i][3]`
  * `0 <= a_i <= b_i < n / 2`
  * `n / 2 <= c_i <= d_i < n `
  * `n` is even.
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Java Easy Solution | Java Beat 100% | Runtime 4 ms | — [`Solution2983_PalindromeRearrangementQueries.java`](./Solution2983_PalindromeRearrangementQueries.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/palindrome-rearrangement-queries/solutions/7348220/)_

```java
import java.util.*;

public class Solution2983_PalindromeRearrangementQueries {
    public boolean[] canMakePalindromeQueries(String s, int[][] queries) {
        char[] chrs = s.toCharArray();
        int[] counts = new int[26];
        int l = -1;
        int r = 0;
        int n = chrs.length / 2;
        int[] diffs = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (chrs[i] != chrs[chrs.length - 1 - i]) {
                if (l == -1)
                    l = i;
                r = i;
                diffs[i + 1] = diffs[i] + 1;
                counts[chrs[i] - 'a']++;
                counts[chrs[chrs.length - 1 - i] - 'a']--;
            }
        }
        for (int count : counts) {
            if (count != 0)
                return new boolean[queries.length];
        }
        int[] left = new int[n + 1];
        int[] right = new int[n + 1];
        int[] leftRev = new int[n + 1];
        int[] rightRev = new int[n + 1];
        int count = 0;
        int j = chrs.length - 1;
        for (int i = 0; i < n; i++) {
            if (counts[chrs[i] - 'a'] == 0)
                count++;
            counts[chrs[i] - 'a']++;
            while (count > 0) {
                if (counts[chrs[j] - 'a'] == 1)
                    count--;
                counts[chrs[j] - 'a']--;
                j--;
            }
            left[i + 1] = chrs.length - 1 - j;
        }
        j = 0;
        for (int i = chrs.length - 1; i >= n; i--) {
            if (counts[chrs[i] - 'a'] == 0)
                count++;
            counts[chrs[i] - 'a']++;
            while (count > 0) {
                if (counts[chrs[j] - 'a'] == 1)
                    count--;
                counts[chrs[j] - 'a']--;
                j++;
            }
            right[chrs.length - 1 - i + 1] = j;
        }
        j = n;
        for (int i = n - 1; i >= 0; i--) {
            if (counts[chrs[i] - 'a'] == 0)
                count++;
            counts[chrs[i] - 'a']++;
            while (count > 0) {
                if (counts[chrs[j] - 'a'] == 1)
                    count--;
                counts[chrs[j] - 'a']--;
                j++;
            }
            leftRev[i] = chrs.length - 1 - j;
        }
        j = n - 1;
        for (int i = n; i < chrs.length; i++) {
            if (counts[chrs[i] - 'a'] == 0)
                count++;
            counts[chrs[i] - 'a']++;
            while (count > 0) {
                if (counts[chrs[j] - 'a'] == 1)
                    count--;
                counts[chrs[j] - 'a']--;
                j--;
            }
            rightRev[chrs.length - 1 - i] = j;
        }
        boolean[] res = new boolean[queries.length];
        if (l == -1) {
            Arrays.fill(res, true);
            return res;
        }
        for (int i = 0; i < queries.length; i++) {
            int l1 = queries[i][0];
            int l2 = queries[i][1];
            int r1 = chrs.length - 1 - queries[i][3];
            int r2 = chrs.length - 1 - queries[i][2];
            if (Math.min(l1, r1) > l || Math.max(l2, r2) < r)
                continue;
            if ((l1 <= l && l2 >= r) || (r1 <= l && r2 >= r)) {
                res[i] = true;
                continue;
            }
            if (l2 < r1 || r2 < l1) {
                if (diffs[Math.max(l1, r1)] - diffs[Math.min(l2, r2) + 1] > 0)
                    continue;
                if (l2 < r1) {
                    if (right[l2] - 1 != l2 || leftRev[r1] + 1 != r1)
                        continue;
                } else if (left[r2] - 1 != r2 || rightRev[l1] + 1 != l1) {
                    continue;
                }
            } else if (l1 < r1) {
                if (right[r1] - 1 > l2 || leftRev[l2 + 1] + 1 < r1)
                    continue;
            } else if (left[l1] - 1 > r2 || rightRev[r2 + 1] + 1 < l1) {
                continue;
            }
            res[i] = true;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2983_PalindromeRearrangementQueriesTest.java`](../../../../../../test/java/leetcode/strings/lc_2983_palindrome_rearrangement_queries/java/Solution2983_PalindromeRearrangementQueriesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
