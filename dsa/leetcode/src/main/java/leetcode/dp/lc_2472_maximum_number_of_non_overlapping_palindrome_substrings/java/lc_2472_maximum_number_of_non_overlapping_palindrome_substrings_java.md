<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2472 — Maximum Number of Non-overlapping Palindrome Substrings

### *Dynamic Programming · Two Pointers, String, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2472** | 🔴 Hard | Two Pointers, String, Dynamic Programming, Greedy | [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1.java`](./Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1.java) · [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2.java`](./Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2.java) · [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3.java`](./Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-non-overlapping-palindrome-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and a **positive** integer `k`.

Select a set of **non-overlapping** substrings from the string `s` that satisfy the following conditions:

  * The **length** of each substring is **at least** `k`.
  * Each substring is a **palindrome**.



Return _the**maximum** number of substrings in an optimal selection_.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "abaccdbbd", k = 3
    **Output:** 2
    **Explanation:** We can select the substrings underlined in s = "_**aba**_ cc _**dbbd**_ ". Both "aba" and "dbbd" are palindromes and have a length of at least k = 3.
    It can be shown that we cannot find a selection with more than two valid substrings.
    

**Example 2:**
    
    
    **Input:** s = "adbcda", k = 2
    **Output:** 0
    **Explanation:** There is no palindrome substring of length at least 2 in the string.
    

**Constraints:**

  * `1 <= k <= s.length <= 2000`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1.java`](./Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1.java)

```java
import java.util.*;

public class Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1 {

    public int maxPalindromes(String s, int k) {
        int n = s.length();
        boolean[][] isPalindrome = new boolean[n][n];

        for (int len = 1; len <= n; ++len) {
            for (int left = 0; left + len <= n; ++left) {
                int right = left + len - 1;
                isPalindrome[left][right] =
                    s.charAt(left) == s.charAt(right) &&
                    (len <= 2 || isPalindrome[left + 1][right - 1]);
            }
        }

        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; ++i) {
            dp[i] = dp[i - 1];
            for (int j = 0; j + k <= i; ++j) {
                if (isPalindrome[j][i - 1]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }

        return dp[n];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2.java`](./Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2.java)

```java
import java.util.*;

public class Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2 {

    public int maxPalindromes(String s, int k) {
        int n = s.length();
        int ans = 0,
            start = 0;

        for (int r = k - 1; r < n; ++r) {
            int l = r - k + 1;
            if (l >= start && check(s, l, r)) {
                ++ans;
                start = r + 1;
                continue;
            }

            l = r - k;
            if (l >= start && check(s, l, r)) {
                ++ans;
                start = r + 1;
            }
        }

        return ans;
    }

    private boolean check(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 3: Greedy | Sliding Window | Two-Pointers | Palindrome Core | Beats 100% — [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3.java`](./Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3.java)

#### 📝 Explanation

**Intuition**

Suppose we find a $palindromic~substring$ with length at least $k$.

{:align=center}

To select as many $non–overlapping$ palindromes as possible, after selecting a valid substring, the next one must start after its last index.

---

Here, the next palindrome has length $5$, which satisfies $k\ge3$.

{:align=center}

However, choosing all $5$ characters may block other potential palindrome.

---

If we take the $minimum~allowed$ length $k$ instead, the palindrome ends earlier, which gives enough characters for possibly another  palindrome.

{:align=center}

---

**Greedy Approach**

Essentially, we can choose the smallest possible palindromic substring with length $k$, as the $“core”$.

- The $core$ can be $virtually~expanded$ to a larger palindrome (before it overlaps).

{:align=center}

- Since the palindromes can be either $even$ or $odd$ in length:
  - Thus, if the next palindromic substring of length $k$ does not exists, we try the next smallest one, $k+1$.

---

**Note**

If we skip the current $core$, the extra space we gain is only its length, which is $k$ or $k+1$.
- Since every $core$ has length at least $k$, that space can fit at most one replacement $core$.
- Therefore, skipping the current $core$ can never increase the total number of palindromes.

---

**Algorithm**

We $repeat$ this process for the remaining suffix of the string:
- If the $current~index$ starts a valid core, we move the $current~index$ to the position immediately after the core to avoid overlap.
- Otherwise, we move to the next $index$.
- Finally, we $return$ the total number of selected cores.

---

**Time Complexity:** $O(k(n-k))$
**Space Complexity:** $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-non-overlapping-palindrome-substrings/solutions/8521949/)_

```java
import java.util.*;

public class Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3 {
    public int maxPalindromes(String s, int k) {
        int n = s.length();
        if (k == 1)
            return n;

        int res = 0;

        for (int i = 0; i <= n - k; i++) {
            if (check(s, i, i + k - 1)) {
                res++;
                i += k - 1;
            } else if (i < n - k && check(s, i, i + k)) {
                res++;
                i += k;
            }
        }

        return res;
    }

    boolean check(String s, int l, int r) {
        for (; l < r; l++, r--)
            if (s.charAt(l) != s.charAt(r))
                return false;
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2472_maximum_number_of_non_overlapping_palindrome_substrings/java/Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1Test.java)
- [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2472_maximum_number_of_non_overlapping_palindrome_substrings/java/Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2Test.java)
- [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2472_maximum_number_of_non_overlapping_palindrome_substrings/java/Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
