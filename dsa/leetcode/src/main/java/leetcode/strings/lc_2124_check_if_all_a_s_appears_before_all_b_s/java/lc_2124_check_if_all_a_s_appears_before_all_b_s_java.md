<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2124 — Check if All A's Appears Before All B's

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2124** | 🟢 Easy | String | [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1.java`](./Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1.java) · [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2.java`](./Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2.java) · [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3.java`](./Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` consisting of **only** the characters `'a'` and `'b'`, return `true` _if**every** _`'a'` _appears before**every** _`'b'`_in the string_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** s = "aaabbb"
    **Output:** true
    **Explanation:**
    The 'a's are at indices 0, 1, and 2, while the 'b's are at indices 3, 4, and 5.
    Hence, every 'a' appears before every 'b' and we return true.
    

**Example 2:**
    
    
    **Input:** s = "abab"
    **Output:** false
    **Explanation:**
    There is an 'a' at index 2 and a 'b' at index 1.
    Hence, not every 'a' appears before every 'b' and we return false.
    

**Example 3:**
    
    
    **Input:** s = "bbb"
    **Output:** true
    **Explanation:**
    There are no 'a's, hence, every 'a' appears before every 'b' and we return true.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s[i]` is either `'a'` or `'b'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1.java`](./Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1.java)

```java
import java.util.*;

public class Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1 {

    public boolean checkString(String s) {
        int n = s.length();
        int lasta = -1; // Index of the last occurrence of 'a'
        int firstb = n; // Index of the first occurrence of 'b'
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == 'a') {
                lasta = Math.max(lasta, i);
            } else {
                firstb = Math.min(firstb, i);
            }
        }
        return lasta < firstb;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2.java`](./Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2.java)

```java
import java.util.*;

public class Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2 {

    public boolean checkString(String s) {
        return !s.contains("ba");
    }
}
```

### 💡 Approach 3: String | Forbidden Pattern "ba" | Brute Force → Single Pass → Built-in Check | Beats 100 % | 0ms — [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3.java`](./Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3.java)

#### 📝 Explanation

**🐢 Approach 1: Brute Force (Check Every Pair)**

**⚡ Approach 2: Seen-'b' Flag (Single Pass)**

**🚀 Approach 3: Adjacent Pair Check (No Extra State)**

**🎯 Approach 4: Built-in Substring Search / Last-a vs First-b**

**Intuition**

The condition "every `'a'` appears before every `'b'`" means the string must look like this:

$$
s = \underbrace{a\,a\,\cdots\,a}_{\text{some } a\text{'s}}\ \underbrace{b\,b\,\cdots\,b}_{\text{some } b\text{'s}}
$$

Either block may be empty. So the question is only: **does the string ever switch from `b` back to `a`?**

The string is invalid exactly when some `'a'` sits to the right of some `'b'`:

$$
\boxed{\text{answer is false} \iff \exists\, i < j \ \text{ such that } s_i = \texttt{'b'} \text{ and } s_j = \texttt{'a'}}
$$

All four approaches test this same condition. They differ only in how much work they do to find such a pair.

**🔍 Key Observation**

**Approach 1: Brute force.** For every `'b'`, scan everything to its right looking for an `'a'`. This follows the definition directly and is $O(n^2)$. It is fine for $n \le 100$, but it repeats work.

**Approach 2: Seen-`'b'` flag.** We do not need to remember *where* the `'b'` was, only that one has appeared. Keep a boolean `seenB`. If we meet an `'a'` after `seenB` is true, we have found a `'b'` before an `'a'`, so return `false`. One pass, $O(1)$ space.

**Approach 3: Adjacent pair.** If any `'b'` is followed anywhere later by an `'a'`, then somewhere between them the string must contain the adjacent pair `"ba"`. Reason: look at the first `'a'` after that `'b'`. The character just before it cannot be `'a'` (it would be an earlier `'a'` after the `'b'`), so it must be `'b'`, which gives `"ba"`. Conversely, `"ba"` is itself a bad pair. So:

$$
\text{some } b \text{ before some } a \iff \text{the substring } \texttt{"ba"} \text{ appears}
$$

This lets us check only neighbours, with no state at all.

**Approach 4: Built-in check.** The same rule in one line: the answer is `true` exactly when `"ba"` is not a substring. The C version uses the equivalent position test instead, since C has no convenient substring operator for this:

$$
\text{valid} \iff \text{no } \texttt{'b'} \text{ exists, or } \text{lastA} < \text{firstB}
$$

**Edge cases.** `"bbb"` has no `'a'`, so it is valid. An all-`'a'` string is valid too. Both come out as `true` automatically in every approach.

$$
\begin{array}{|c|c|c|c|}
\hline
\textbf{Approach} & \textbf{Idea} & \textbf{Time} & \textbf{Space} \\
\hline
\text{Brute force} & \text{every } b \text{ vs every later char} & O(n^2) & O(1) \\
\hline
\text{Seen-}b\text{ flag} & \text{remember a } b \text{ was seen} & O(n) & O(1) \\
\hline
\text{Adjacent pair} & \text{look for } \texttt{"ba"} & O(n) & O(1) \\
\hline
\text{Built-in / positions} & \texttt{"ba"} \text{ not in } s & O(n) & O(1) \\
\hline
\end{array}
$$

**📊 Visual**

**💡 Approach**

1. **Brute force:** for each `'b'`, look at all later characters, and return `false` if any is `'a'`.
2. **Flag:** scan once, set `seenB` on the first `'b'`, and return `false` if an `'a'` appears while `seenB` is set.
3. **Adjacent pair:** scan neighbours and return `false` if `s[i] == 'b'` and `s[i+1] == 'a'`.
4. **Built-in:** return whether `"ba"` is absent from `s`.
5. If nothing bad is found, return `true`.

**⏱️ Complexity**

$$
\boxed{\text{Approach 1: } O(n^2) \text{ time},\ O(1) \text{ space}}
$$

$$
\boxed{\text{Approach 2: } O(n) \text{ time},\ O(1) \text{ space}}
$$

$$
\boxed{\text{Approach 3: } O(n) \text{ time},\ O(1) \text{ space}}
$$

$$
\boxed{\text{Approach 4: } O(n) \text{ time},\ O(1) \text{ space}}
$$

---

<div align="center">

</div>

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/solutions/8620861/)_

```java
import java.util.*;

public class Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3 {
    public boolean checkString(String s) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != 'b') continue;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(j) == 'a') return false;
            }
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2124_check_if_all_a_s_appears_before_all_b_s/java/Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1Test.java)
- [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2124_check_if_all_a_s_appears_before_all_b_s/java/Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2Test.java)
- [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2124_check_if_all_a_s_appears_before_all_b_s/java/Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
