<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3144 — Minimum Substring Partition of Equal Character Frequency

### *Dynamic Programming · Hash Table, String, Dynamic Programming, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3144** | 🟡 Medium | Hash Table, String, Dynamic Programming, Counting | [`Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequency.java`](./Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequency.java) | [Open Problem](https://leetcode.com/problems/minimum-substring-partition-of-equal-character-frequency/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, you need to partition it into one or more **balanced** substrings. For example, if `s == "ababcc"` then `("abab", "c", "c")`, `("ab", "abc", "c")`, and `("ababcc")` are all valid partitions, but `("a", **"bab"** , "cc")`, `(**"aba"** , "bc", "c")`, and `("ab", **"abcc"**)` are not. The unbalanced substrings are bolded.

Return the **minimum** number of substrings that you can partition `s` into.

**Note:** A **balanced** string is a string where each character in the string occurs the same number of times.

**Example 1:**

**Input:** s = "fabccddg"

**Output:** 3

**Explanation:**

We can partition the string `s` into 3 substrings in one of the following ways: `("fab, "ccdd", "g")`, or `("fabc", "cd", "dg")`.

**Example 2:**

**Input:** s = "abababaccddb"

**Output:** 2

**Explanation:**

We can partition the string `s` into 2 substrings like so: `("abab", "abaccddb")`.

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists only of English lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: How to Think | JAVA — [`Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequency.java`](./Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequency.java)

#### 📝 Explanation

**Intuition**

My first thought:
This is a **“min number of partitions where each piece satisfies a property”** type problem.
This immediately reminded me of problems like:
* Palindrome Partitioning (min cuts)
* Word Break (min number of segments)

Both are solved by:

1. Trying every possible cut position.
2. Recursing or DP’ing on the remainder.

Where I got stuck at first:
The tricky part wasn’t the partitioning — it was quickly checking **“is s\[i..j] balanced?”**. For palindromes you can precompute, but here we can’t just precompute a boolean table trivially because balance depends on equal counts of all chars present.

My initial idea was:

* For every starting index `i`, expand the substring character by character.
* Maintain a running frequency count so I can check balance in O(26) instead of recalculating from scratch.

How I decided the DP states:
I noticed this is a **suffix DP** problem:

* The subproblem naturally is “minimum partitions for substring starting at index `i`”.
* This is different from many standard DP problems like LCS where you have *two* indices (dp\[i]\[j]) because here we only care about one dimension (current starting point).

So:

We minimize over all j where s\[i..j] is balanced.

Difference from standard problems:

* In LCS/Edit Distance, dp state is 2D because two strings move independently.
* Here, 1D is enough because our “valid cut” check happens in the inner loop.
* The “balanced” condition isn’t precomputed, but dynamically maintained while looping.

---

**Final Approach**

1. **State**:
   `dp[i]` = min partitions needed for substring starting at index `i`.

2. **Transition**:
   From `i`, try every `j >= i`:

   * Maintain `freq` counts for s\[i..j].
   * If balanced, `dp[i] = min(dp[i], 1 + dp[j+1])`.

3. **Base Case**:
   `dp[n] = 0` — empty string requires no partitions.

4. **Order of computation**:

   * Recursive + memoization (top-down).
   * Or bottom-up tabulation (start from end toward start).

5. **Balanced Check**:
   O(26) check for each expansion using `min` and `max` of non-zero counts.

---

**Complexity**

* **Time Complexity**:

  * Outer loop (`i`): O(n)
  * Inner loop (`j`): O(n)
  * Balanced check: O(26) ≈ O(1)
    **Total**: O(n²)

* **Space Complexity**:

  * DP array: O(n)
  * Recursion stack (top-down): O(n)
  * Frequency array per iteration: O(26) ≈ O(1)

---

**Where beginners might get stuck**

1. **Defining the state**:
   Many will think they need `dp[i][j]` because substring problems often do, but here `dp[i]` is enough — the `j` is handled in the loop.

2. **Balanced check efficiency**:
   Recomputing counts for every substring is O(n³) — the trick is to update counts incrementally while expanding `j`.

3. **Recognizing optimal substructure**:
   You need to realize that after making a balanced cut at `j`, the remainder `s[j+1..]` is an identical subproblem.

4. **Confusion with similar problems**:
   This is closer to “min palindrome partitioning” in structure, not LCS-type problems.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-substring-partition-of-equal-character-frequency/solutions/7071056/)_

```java
import java.util.*;

public class Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequency {
    public int minimumSubstringsInPartition(String s) {
        int n = s.length();
        Integer[] memo = new Integer[n];
        return help(0, s, memo);
    }

    int help(int i, String s, Integer[] memo) {
        if (i == s.length()) return 0;
        if (memo[i] != null) return memo[i];

        int[] freq = new int[26];
        int res = Integer.MAX_VALUE;

        for (int j = i; j < s.length(); j++) {
            freq[s.charAt(j) - 'a']++;
            if (isBalanced(freq)) {
                res = Math.min(res, 1 + help(j + 1, s, memo));
            }
        }
        return memo[i] = res;
    }

    boolean isBalanced(int[] freq) {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int f : freq) {
            if (f > 0) {
                min = Math.min(min, f);
                max = Math.max(max, f);
            }
        }
        return min == max;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequencyTest.java`](../../../../../../test/java/leetcode/dp/lc_3144_minimum_substring_partition_of_equal_character_frequency/java/Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequencyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
