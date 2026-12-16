<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #44 — Wildcard Matching

### *Dynamic Programming · String, Dynamic Programming, Greedy, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#44** | 🔴 Hard | String, Dynamic Programming, Greedy, Recursion | [`Solution0044_WildcardMatching_Approach1.java`](./Solution0044_WildcardMatching_Approach1.java) · [`Solution0044_WildcardMatching_Approach2.java`](./Solution0044_WildcardMatching_Approach2.java) | [Open Problem](https://leetcode.com/problems/wildcard-matching/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an input string (`s`) and a pattern (`p`), implement wildcard pattern matching with support for `'?'` and `'*'` where:

  * `'?'` Matches any single character.
  * `'*'` Matches any sequence of characters (including the empty sequence).



The matching should cover the **entire** input string (not partial).

**Example 1:**
    
    
    **Input:** s = "aa", p = "a"
    **Output:** false
    **Explanation:** "a" does not match the entire string "aa".
    

**Example 2:**
    
    
    **Input:** s = "aa", p = "*"
    **Output:** true
    **Explanation:** '*' matches any sequence.
    

**Example 3:**
    
    
    **Input:** s = "cb", p = "?a"
    **Output:** false
    **Explanation:** '?' matches 'c', but the second letter is 'a', which does not match 'b'.
    

**Constraints:**

  * `0 <= s.length, p.length <= 2000`
  * `s` contains only lowercase English letters.
  * `p` contains only lowercase English letters, `'?'` or `'*'`.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅Easy and Optimal || 4 Approaches : Recursive || Memoization || Tabulation || Space Optimization — [`Solution0044_WildcardMatching_Approach1.java`](./Solution0044_WildcardMatching_Approach1.java)

#### 📝 Explanation

**Intuition and Approach**

1. Recursive Function Definition:
    Define f(i, j) to check if s[0:i] matches p[0:j]:
    i is the current index of the string s.
    j is the current index of the pattern p.
2. Handling ?:
    If p[j] == '?',it matches any single character.Move both          indices: f(i-1, j-1).

3. Handling *:
can match zero or more characters. Two possibilities:
Skip *: f(i, j-1).
Use *: f(i-1, j).

4. Base Cases:
    Both i and j are 0: Return true (both strings are exhausted).
    Only one is 0: Return false (one string is exhausted).
    If p has remaining characters, ensure they are all *.

5. Exploration:
Explore all possibilities recursively to check if s matches p.

**Approach 1 : Recursive Approach**

This approach uses recursion to check all possible matches between text and pattern. Wildcards ? match any single character, and * matches any sequence of characters. If either string is exhausted, conditions are checked recursively. This method explores all combinations, leading to exponential time complexity.

**Complexity**

- Time complexity:$$O(2^n*2^m)$$
- Space complexity:$$O(n+m)$$

**Approach 2 : Memoization Approach**

Memoization optimizes the recursive solution by storing intermediate results in a dp table. This avoids redundant computations by returning precomputed results when similar states are revisited. This approach significantly reduces the time complexity.
**Complexity**

- Time complexity:$$O(n*m)$$
- Space complexity:$$O(n+m)$$[Recursive Stack Space]+$$O(n*m)$$[Dp Array]

**Approach 3 : Tabulation Approach**

This bottom-up dynamic programming approach fills a dp table iteratively. Each cell represents whether the substring of text up to index i matches the substring of pattern up to index j. The result is stored in the last cell.
**Complexity**

- Time complexity:$$O(n*m)$$
- Space complexity:$$O(n*m)$$[Dp Array]

**Approach 4 : Space Optimization**

Space optimization reduces the dp table to two 1D arrays (prev and curr), representing the current and previous rows of the table. By overwriting results, memory usage is minimized to $$O(n)$$
**Complexity**

- Time complexity:$$O(n*m)$$
- Space complexity:$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/wildcard-matching/solutions/6214136/)_

```java
import java.util.*;

public class Solution0044_WildcardMatching_Approach1 {
    public boolean solve(int index1, int index2, String text, String pattern) {
        if (index1 < 0 && index2 < 0) return true;
        if (index2 < 0 && index1 >= 0) return false;
        if (index1 < 0 && index2 >= 0) {
            for (int i = 0; i <= index2; i++) {
                if (pattern.charAt(i) != '*') return false;
            }
            return true;
        }

        if (text.charAt(index1) == pattern.charAt(index2) || pattern.charAt(index2) == '?') {
            return solve(index1 - 1, index2 - 1, text, pattern);
        }

        if (pattern.charAt(index2) == '*') {
            return solve(index1 - 1, index2, text, pattern) || solve(index1, index2 - 1, text, pattern);
        }

        return false;
    }

    public boolean isMatch(String s, String p) {
        int n1 = s.length();
        int n2 = p.length();
        return solve(n1 - 1, n2 - 1, s, p);
    }
}
```

### 💡 Approach 2: 🔥 Greedy with Backtracking | Beats 100% ✅ | O(1) Space | Java | C++ | Python | JavaScript | Go  — [`Solution0044_WildcardMatching_Approach2.java`](./Solution0044_WildcardMatching_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

The problem asks us to match a string `s` with a pattern `p` containing `?` (any single char) and `*` (any sequence).

While Dynamic Programming is a standard solution, it requires $$O(N \times M)$$ space. A more efficient approach is **Greedy matching with Backtracking**.

Think of the `*` as a checkpoint. When we encounter a `*`, we mark our position. We try to match the rest of the string. If we fail later, we "backtrack" to the `*` checkpoint, assume it consumed one more character, and try again. This allows us to solve it in **constant space**.

**🛠️ Approach**

**1. Variables**

We use four variables (pointers):
- `si`, `pi`: Current indices in string `s` and pattern `p`.
- `star`: The index of the last `*` found in `p`.
- `match`: The index in `s` that was covered when we found the `*`.

**2. Traversal**

Iterate while `si` is within the string:
1.  **Exact Match or '?':** If characters match or `p[pi]` is `?`, move both `si` and `pi`.
2.  **Wildcard '*':** If `p[pi]` is `*`, record `star = pi` and `match = si`. Advance `pi` only (assume `*` matches empty sequence).
3.  **Mismatch & Backtrack:** If characters don't match:
    - If we have seen a `*` (`star != -1`): Reset `pi` to `star + 1`, increment `match`, and reset `si` to `match`.
    - If no `*` seen: Return `false`.

**3. Cleanup**

After the loop, check if any remaining characters in `p` are `*`. If yes, advance `pi`. Finally, return `true` only if `pi` reached the end of `p`.

**📝 Dry Run**

**Input:** `s = "adceb"`, `p = "*a*b"`

1.  `si=0, pi=0`. `p[0]` is `*`. Store `star=0, match=0`. Move `pi` to 1.
2.  `si=0 ('a'), pi=1 ('a')`. Match! Move `si` to 1, `pi` to 2.
3.  `si=1 ('d'), pi=2 ('*')`. Found `*`. Store `star=2, match=1`. Move `pi` to 3.
4.  `si=1 ('d'), pi=3 ('b')`. Mismatch! Backtrack to `star=2`.
    - `match` becomes 2. Reset `pi` to 3. Reset `si` to 2.
5.  `si=2 ('c'), pi=3 ('b')`. Mismatch! Backtrack to `star=2`.
    - `match` becomes 3. Reset `pi` to 3. Reset `si` to 3.
6.  `si=3 ('e'), pi=3 ('b')`. Mismatch! Backtrack to `star=2`.
    - `match` becomes 4. Reset `pi` to 3. Reset `si` to 4.
7.  `si=4 ('b'), pi=3 ('b')`. Match! Move `si` to 5, `pi` to 4.
8.  Loop ends. `pi` is at end. Return **true**.

**Complexity**

- **⏳Time complexity:** $$O(min(S, P))$$best case,$$O(S \times P)$$ worst case (e.g., `aaaa` vs `*a`)
- **📦Space complexity:** $$O(1)$$ (only constant extra variables used)

**💻 Code**

**Please Upvote and Let me know if You have any Question 😊**

_Explanation source: [original post](https://leetcode.com/problems/wildcard-matching/solutions/7440992/)_

```java
import java.util.*;

public class Solution0044_WildcardMatching_Approach2 {
    public boolean isMatch(String s, String p) {
        int si = 0, pi = 0, match = 0, star = -1;
        int sn = s.length(), pn = p.length();
        while (si < sn) {
            if (pi < pn && (p.charAt(pi) == '?' || p.charAt(pi) == s.charAt(si))) {
                si++;
                pi++;
            } else if (pi < pn && p.charAt(pi) == '*') {
                star = pi;
                match = si;
                pi++;
            } else if (star != -1) {
                pi = star + 1;
                match++;
                si = match;
            } else {
                return false;
            }
        }
        while (pi < pn && p.charAt(pi) == '*') {
            pi++;
        }
        return pi == pn;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0044_WildcardMatching_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0044_wildcard_matching/java/Solution0044_WildcardMatching_Approach1Test.java)
- [`Solution0044_WildcardMatching_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0044_wildcard_matching/java/Solution0044_WildcardMatching_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
