<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1653 — Minimum Deletions to Make String Balanced

### *Dynamic Programming · String, Dynamic Programming, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1653** | 🟡 Medium | String, Dynamic Programming, Stack | [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1.java`](./Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1.java) · [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2.java`](./Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2.java) · [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3.java`](./Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-deletions-to-make-string-balanced/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting only of characters `'a'` and `'b'`​​​​.

You can delete any number of characters in `s` to make `s` **balanced**. `s` is **balanced** if there is no pair of indices `(i,j)` such that `i < j` and `s[i] = 'b'` and `s[j]= 'a'`.

Return _the**minimum** number of deletions needed to make _`s` _**balanced**_.

**Example 1:**
    
    
    **Input:** s = "aababbab"
    **Output:** 2
    **Explanation:** You can either:
    Delete the characters at 0-indexed positions 2 and 6 ("aa _b_ abb _a_ b" -> "aaabbb"), or
    Delete the characters at 0-indexed positions 3 and 6 ("aab _a_ bb _a_ b" -> "aabbbb").
    

**Example 2:**
    
    
    **Input:** s = "bbaaaaabb"
    **Output:** 2
    **Explanation:** The only solution is to delete the first two characters.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is `'a'` or `'b'`​​.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1.java`](./Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**2-Pass | Prefix Sum**

---
**Intuition**

A balanced string has all $``a"$ characters appearing before all $``b"$ characters:

$$
\begin{aligned}
s=``aaaaabbbbbbbbb"
\end{aligned}
$$

Any balanced string can be viewed as having a boundary point where all '$a$'s are to the left and all '$b$'s are to the right.

For the string to be balanced after deletions, we must choose a $\color{yellow}position$ where:
- Everything before should be '$a$' (delete all '$b$'s)
- Everything after should be '$b$' (delete all '$a$'s)

<div align=center>

---

</div>

---

This is essentially a Brute Force approach optimized by Prefix Sum.

By trying every possible boundary position and computing the deletion cost at each point, we guarantee finding the optimal solution. The deletion cost at position $i$ is simply the sum of:
- All '$b$'s encountered so far (must delete from left side)
- All '$a$'s remaining (must delete from right side)

<div align=center>

</div>

Since we iterate through all positions, we explore all possible ways to partition the string into an 'a' section and a 'b' section, ensuring we find the minimum deletions needed.

---
**Algorithm**

We use two counters $a$ and $b$:

$$
\begin{aligned}
deletions = \overbrace{count_b}^{←} + \overbrace{count_a}^{\rightarrow}
\end{aligned}
$$

where:
- $b = \overbrace{count_b}^{←}$ is count of '$b$'s to the left of current position $i$, and
- $a=\overbrace{count_a}^{\rightarrow}$ is '$a$'s count  after the current position.
(Precomputed in the first pass).

Simply $return$ the $minimum~deletions$ as the result.

---

**Greedy | 1-pass**

**Intuition**

We process the string from $left$ to $right$, maintaining the invariant that at any point, we have made the $minimum~deletions$ necessary to keep the string balanced up to the $current~position$.

Let's recognize what causes imbalance:

- whenever we encounter an '$a$' after having seen '$b$'s, we have a violation.
(Since '$a$' must come before '$b$' in a balanced string.)

<div align = center>

</div>

---

When we encounter an '$a$' after seeing '$b$'s, we face a choice:
 - Delete the current '$a$'
- Delete one of the previous '$b$'s

Both options fix the immediate violation. The greedy decision is to always make one deletion when this situation occurs, and reduce our '$b$' count by $1$.

This is a reminiscent of a stack-based approach.

---

**Example**

The minimum deletion must be $5$, but deleting last '$b$' does not make the string balanced:
<div align = center>

</div>

Instead, we delete the last '$a$':
<div align = center>

</div>

---

This is optimal because:

- We defer the decision of which specific character to delete
- By decrementing the '$b$' counter, we effectively $cancel~out$ one '$b$' with one '$a$'
- This ensures we never delete more than necessary

The counter $b$ represents the number of '$b$'s that could potentially cause future violations.

Each time we see a problematic '$a$':
- We resolve one violation and reduce the problem size by $1$.

---

**Complexity**

Time Complexity: $O(n)$
Space Complexity: $O(1)$

---

**PLEASE UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-to-make-string-balanced/solutions/7558848/)_

```java
import java.util.*;

public class Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1 {

    public int minimumDeletions(String s) {
        int n = s.length();
        int[] countA = new int[n];
        int[] countB = new int[n];
        int bCount = 0;

        // First pass: compute count_b which stores the number of
        // 'b' characters to the left of the current position.
        for (int i = 0; i < n; i++) {
            countB[i] = bCount;
            if (s.charAt(i) == 'b') bCount++;
        }

        int aCount = 0;
        // Second pass: compute count_a which stores the number of
        // 'a' characters to the right of the current position
        for (int i = n - 1; i >= 0; i--) {
            countA[i] = aCount;
            if (s.charAt(i) == 'a') aCount++;
        }

        int minDeletions = n;
        // Third pass: iterate through the string to find the minimum deletions
        for (int i = 0; i < n; i++) {
            minDeletions = Math.min(minDeletions, countA[i] + countB[i]);
        }

        return minDeletions;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2.java`](./Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2.java)

```java
import java.util.*;

public class Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2 {

    public int minimumDeletions(String s) {
        int n = s.length();
        int[] countA = new int[n];
        int aCount = 0;

        // First pass: compute count_a which stores the number of
        // 'a' characters to the right of the current position
        for (int i = n - 1; i >= 0; i--) {
            countA[i] = aCount;
            if (s.charAt(i) == 'a') aCount++;
        }

        int minDeletions = n;
        int bCount = 0;
        // Second pass: compute minimum deletions on the fly
        for (int i = 0; i < n; i++) {
            minDeletions = Math.min(countA[i] + bCount, minDeletions);
            if (s.charAt(i) == 'b') bCount++;
        }

        return minDeletions;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3.java`](./Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3.java)

```java
import java.util.*;

public class Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3 {

    public int minimumDeletions(String s) {
        int n = s.length();
        int aCount = 0;

        // First pass: count the number of 'a's
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'a') aCount++;
        }

        int bCount = 0;
        int minDeletions = n;

        // Second pass: iterate through the string to compute minimum deletions
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'a') aCount--;
            minDeletions = Math.min(minDeletions, aCount + bCount);
            if (s.charAt(i) == 'b') bCount++;
        }

        return minDeletions;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1653_minimum_deletions_to_make_string_balanced/java/Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1Test.java)
- [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1653_minimum_deletions_to_make_string_balanced/java/Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2Test.java)
- [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1653_minimum_deletions_to_make_string_balanced/java/Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
