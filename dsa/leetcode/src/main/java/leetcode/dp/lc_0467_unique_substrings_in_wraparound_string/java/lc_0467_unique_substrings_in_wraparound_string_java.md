<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #467 — Unique Substrings in Wraparound String

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#467** | 🟡 Medium | String, Dynamic Programming | [`Solution0467_UniqueSubstringsInWraparoundString_Approach1.java`](./Solution0467_UniqueSubstringsInWraparoundString_Approach1.java) · [`Solution0467_UniqueSubstringsInWraparoundString_Approach2.java`](./Solution0467_UniqueSubstringsInWraparoundString_Approach2.java) | [Open Problem](https://leetcode.com/problems/unique-substrings-in-wraparound-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We define the string `base` to be the infinite wraparound string of `"abcdefghijklmnopqrstuvwxyz"`, so `base` will look like this:

  * `"...zabcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcd...."`.



Given a string `s`, return _the number of**unique non-empty substrings** of _`s` _are present in_`base`.

**Example 1:**
    
    
    **Input:** s = "a"
    **Output:** 1
    **Explanation:** Only the substring "a" of s is in base.
    

**Example 2:**
    
    
    **Input:** s = "cac"
    **Output:** 2
    **Explanation:** There are two substrings ("a", "c") of s in base.
    

**Example 3:**
    
    
    **Input:** s = "zab"
    **Output:** 6
    **Explanation:** There are six substrings ("z", "a", "b", "za", "ab", and "zab") of s in base.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Wraparound Substring Contribution Tracker | Beats 100% ✅ — [`Solution0467_UniqueSubstringsInWraparoundString_Approach1.java`](./Solution0467_UniqueSubstringsInWraparoundString_Approach1.java)

#### 📝 Explanation

**💡 **Intuition**

The goal is to count distinct non-empty substrings of `p` that appear in the infinite wraparound string `"abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz..."`.

Checking every substring would be inefficient. Instead, observe that every valid substring is determined by its ending character and its length.

For each letter, store the **maximum length of a valid wraparound substring ending at that letter**. If the maximum length ending at `'c'` is `3`, for example, the valid suffixes `"c"`, `"bc"`, and `"abc"` contribute three distinct substrings.

Whenever a longer valid substring is found for a character, only the increase in its maximum length contributes new distinct substrings. Summing these increases gives the answer without storing individual substrings.

**🚀 **Approach**

- Initialize a `count` array of size `26` to track the maximum valid substring length ending at each letter.
- Traverse `p` once, converting each character into an index from `0` to `25`.
- Extend the current sequence if the character follows the previous character alphabetically or wraps from `'z'` to `'a'`; otherwise, reset the length to `1`.
- Compare the current length with `count[c]` to determine whether this character has a new maximum.
- If the maximum increases, add only the difference to `sum` and update `count[c]`.
- Update the previous character and continue until the string ends.
- Return `sum`, which represents the total number of distinct valid substrings.

**⚙️ **Complexity**

- **Time complexity:** **O(n)** — each character is processed once.
- **Space complexity:** **O(1)** — the `count` array always contains exactly 26 entries, regardless of the input length.

_Explanation source: [original post](https://leetcode.com/problems/unique-substrings-in-wraparound-string/solutions/8588441/)_

```java
import java.util.*;

public class Solution0467_UniqueSubstringsInWraparoundString_Approach1 {
    public int findSubstringInWraproundString(String p) {
        int[] count = new int[26];
        int len = 0, sum = 0, prev = -2;

        // Track the longest wraparound substring ending at each letter.
        for (int i = 0, n = p.length(); i < n; i++) {
            int c = p.charAt(i) - 'a';

            // Extend only for consecutive letters, including z -> a.
            len = (c == prev + 1 || prev == 25 && c == 0) ? len + 1 : 1;

            // Add only the increase in the maximum for this letter.
            if (len > count[c]) {
                sum += len - count[c];
                count[c] = len;
            }
            prev = c;
        }
        return sum;
    }
}
```

### 💡 Approach 2: java code — [`Solution0467_UniqueSubstringsInWraparoundString_Approach2.java`](./Solution0467_UniqueSubstringsInWraparoundString_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/unique-substrings-in-wraparound-string/solutions/7422122/)_

```java
import java.util.*;

public class Solution0467_UniqueSubstringsInWraparoundString_Approach2 {
    public int findSubstringInWraproundString(String s) {
   int[] dp = new int[26];
        int currLen = 0;

        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && 
               (s.charAt(i) - s.charAt(i - 1) == 1 ||
                s.charAt(i - 1) == 'z' && s.charAt(i) == 'a')) {
                currLen++;
            } else {
                currLen = 1;
            }

            int idx = s.charAt(i) - 'a';
            dp[idx] = Math.max(dp[idx], currLen);
        }

        int result = 0;
        for (int val : dp) result += val;
        return result;     
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0467_UniqueSubstringsInWraparoundString_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0467_unique_substrings_in_wraparound_string/java/Solution0467_UniqueSubstringsInWraparoundString_Approach1Test.java)
- [`Solution0467_UniqueSubstringsInWraparoundString_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0467_unique_substrings_in_wraparound_string/java/Solution0467_UniqueSubstringsInWraparoundString_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
