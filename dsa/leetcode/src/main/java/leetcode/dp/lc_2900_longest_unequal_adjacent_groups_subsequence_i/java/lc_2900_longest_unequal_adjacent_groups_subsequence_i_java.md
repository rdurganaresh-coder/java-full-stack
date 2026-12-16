<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2900 — Longest Unequal Adjacent Groups Subsequence I

### *Dynamic Programming · Array, String, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2900** | 🟢 Easy | Array, String, Dynamic Programming, Greedy | [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1.java`](./Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1.java) · [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2.java`](./Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2.java) · [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3.java`](./Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string array `words` and a **binary** array `groups` both of length `n`.

A subsequence of `words` is **alternating** if for any two _consecutive_ strings in the sequence, their corresponding elements at the _same_ indices in `groups` are **different** (that is, there _cannot_ be consecutive 0 or 1).

Your task is to select the **longest alternating** subsequence from `words`.

Return _the selected subsequence. If there are multiple answers, return**any** of them._

**Note:** The elements in `words` are distinct.

**Example 1:**

**Input:** words = ["e","a","b"], groups = [0,0,1]

**Output:** ["e","b"]

**Explanation:** A subsequence that can be selected is `["e","b"]` because `groups[0] != groups[2]`. Another subsequence that can be selected is `["a","b"]` because `groups[1] != groups[2]`. It can be demonstrated that the length of the longest subsequence of indices that satisfies the condition is `2`.

**Example 2:**

**Input:** words = ["a","b","c","d"], groups = [1,0,1,1]

**Output:** ["a","b","c"]

**Explanation:** A subsequence that can be selected is `["a","b","c"]` because `groups[0] != groups[1]` and `groups[1] != groups[2]`. Another subsequence that can be selected is `["a","b","d"]` because `groups[0] != groups[1]` and `groups[1] != groups[3]`. It can be shown that the length of the longest subsequence of indices that satisfies the condition is `3`.

**Constraints:**

  * `1 <= n == words.length == groups.length <= 100`
  * `1 <= words[i].length <= 10`
  * `groups[i]` is either `0` or `1.`
  * `words` consists of **distinct** strings.
  * `words[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1.java`](./Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1.java)

```java
import java.util.*;

public class Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1 {

    public List<String> getLongestSubsequence(String[] words, int[] groups) {
        int n = words.length;
        int[] dp = new int[n];
        int[] prev = new int[n];
        int maxLen = 1, endIndex = 0;

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            prev[i] = -1;
        }
        for (int i = 1; i < n; i++) {
            int bestLen = 1;
            int bestPrev = -1;
            for (int j = i - 1; j >= 0; j--) {
                if (groups[i] != groups[j] && dp[j] + 1 > bestLen) {
                    bestLen = dp[j] + 1;
                    bestPrev = j;
                }
            }
            dp[i] = bestLen;
            prev[i] = bestPrev;
            if (dp[i] > maxLen) {
                maxLen = dp[i];
                endIndex = i;
            }
        }

        List<String> res = new ArrayList<>();
        for (int i = endIndex; i != -1; i = prev[i]) {
            res.add(words[i]);
        }
        Collections.reverse(res);
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2.java`](./Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2.java)

```java
import java.util.*;

public class Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2 {
    public List<String> getLongestSubsequence(String[] words, int[] groups) {
        List<String> ans = new ArrayList<>();
        int n = words.length;
        for (int i = 0; i < n; i++) {
            if (i == 0 || groups[i] != groups[i - 1]) {
                ans.add(words[i]);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3.java`](./Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3.java)

#### 📝 Explanation

---
---

**💡 Intuition**

We want to build the **longest subsequence** from the `words` list such that **no two consecutive words** in the result belong to the **same group**.

---

**🧠 Approach**

1. Initialize an empty list `ans` to store the final result.
2. Iterate over the `words` and their corresponding `groups`.
3. Track the `last` group added to `ans`.
4. If the current group is different from `last`, add the word to `ans` and update `last`.
5. Return the result list.

This is a simple greedy algorithm — always include a word if it belongs to a different group than the previous one in the result.

---

**📊 Complexity**

* **Time Complexity**: $O(n)$, where *n* is the number of words (one pass through the list).
* **Space Complexity**: $O(n)$ in the worst case (if all groups are different).

----

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-i/solutions/6745784/)_

```java
import java.util.*;

public class Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3 {
    public List<String> getLongestSubsequence(String[] words, int[] groups) {
        List<String> result = new ArrayList<>();
        int last = -1;
        for (int i = 0; i < words.length; i++) {
            if (groups[i] != last) {
                result.add(words[i]);
                last = groups[i];
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2900_longest_unequal_adjacent_groups_subsequence_i/java/Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1Test.java)
- [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2900_longest_unequal_adjacent_groups_subsequence_i/java/Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2Test.java)
- [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2900_longest_unequal_adjacent_groups_subsequence_i/java/Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
