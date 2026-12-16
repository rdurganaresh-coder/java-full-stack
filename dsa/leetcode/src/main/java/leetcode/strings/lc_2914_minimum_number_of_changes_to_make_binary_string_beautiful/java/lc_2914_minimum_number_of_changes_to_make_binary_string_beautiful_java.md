<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2914 — Minimum Number of Changes to Make Binary String Beautiful

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2914** | 🟡 Medium | String | [`Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1.java`](./Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1.java) · [`Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach2.java`](./Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach2.java) · [`Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach3.java`](./Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-changes-to-make-binary-string-beautiful/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** binary string `s` having an even length.

A string is **beautiful** if it's possible to partition it into one or more substrings such that:

  * Each substring has an **even length**.
  * Each substring contains **only** `1`'s or **only** `0`'s.



You can change any character in `s` to `0` or `1`.

Return _the**minimum** number of changes required to make the string _`s` _beautiful_.

**Example 1:**
    
    
    **Input:** s = "1001"
    **Output:** 2
    **Explanation:** We change s[1] to 1 and s[3] to 0 to get string "1100".
    It can be seen that the string "1100" is beautiful because we can partition it into "11|00".
    It can be proven that 2 is the minimum number of changes needed to make the string beautiful.
    

**Example 2:**
    
    
    **Input:** s = "10"
    **Output:** 1
    **Explanation:** We change s[1] to 1 to get string "11".
    It can be seen that the string "11" is beautiful because we can partition it into "11".
    It can be proven that 1 is the minimum number of changes needed to make the string beautiful.
    

**Example 3:**
    
    
    **Input:** s = "0000"
    **Output:** 0
    **Explanation:** We don't need to make any changes as the string "0000" is beautiful already.
    

**Constraints:**

  * `2 <= s.length <= 10^5`
  * `s` has an even length.
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1.java`](./Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1.java)

```java
import java.util.*;

public class Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1 {

    public int minChanges(String s) {
        // Initialize with first character of string
        char currentChar = s.charAt(0);

        int consecutiveCount = 0;
        int minChangesRequired = 0;

        // Iterate through each character in the string
        for (int i = 0; i < s.length(); i++) {
            // If current character matches the previous sequence
            if (s.charAt(i) == currentChar) {
                consecutiveCount++;
                continue;
            }

            // If we have even count of characters, start new sequence
            if (consecutiveCount % 2 == 0) {
                consecutiveCount = 1;
            }
            // If odd count, we need to change current character
            // to match previous sequence
            else {
                consecutiveCount = 0;
                minChangesRequired++;
            }

            // Update current character for next iteration
            currentChar = s.charAt(i);
        }

        return minChangesRequired;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach2.java`](./Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach2.java)

```java
import java.util.*;

public class Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach2 {

    public int minChanges(String s) {
        int minChangesRequired = 0;

        // Check pairs of characters (i, i+1) with step size 2
        for (int i = 0; i < s.length(); i += 2) {
            // If characters in current pair don't match,
            // we need one change to make them equal
            if (s.charAt(i) != s.charAt(i + 1)) {
                minChangesRequired++;
            }
        }

        return minChangesRequired;
    }
}
```

### 💡 Approach 3: ✅ Pairs, Not Runs | One XOR | Beats 100% — [`Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach3.java`](./Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach3.java)

#### 📝 Explanation

**Intuition**

**Runs start at even positions.**
Every run is even, so the first one starts at  and ends at ,  or another even position. That makes the second run start at an even position too, and so on:

**Pieces of 2 are enough.**
A piece of 4 equal letters is just two equal pieces of 2. If its letters aren't equal yet, splitting it never costs more:

So cut  into pairs and fix every pair whose letters differ, at one change each. **The answer is number of unequal pairs.**

**Complexity**

**Time** $$O(n)$$: every letter is compared once.
**Space** $$O(1)$$: the pairs come one at a time.
JavaScript and TypeScript versions build an array of $$n / 2$$ pairs and Go copies  into bytes, so those use $$O(n)$$ Space.

**Bonus: All Pairs in One XOR | Beats 100%**

[0ms](https://leetcode.com/problems/minimum-number-of-changes-to-make-binary-string-beautiful/submissions/2198262762/) vs [20ms](https://leetcode.com/problems/minimum-number-of-changes-to-make-binary-string-beautiful/submissions/2198267918/) main solution

**Two letters of every pair, two numbers.**
 holds the first letter of every pair and  the second one. Read each of them as a binary number.

**XOR marks the mixed pairs.**
A bit of the XOR is  exactly where the two letters of a pair differ, so  is the answer:

**Why it's faster.**
There are no Python-level steps per pair. The slicing, the conversion, the XOR and the bit count each run once, in C, over whole machine words. Python's limit on digits in  doesn't apply to base 2.

**Complexity**

$$O(n)$$ Time, and $$O(n)$$ Space for the two slices and the two numbers.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-changes-to-make-binary-string-beautiful/solutions/8616280/)_

```java
import java.util.*;

public class Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach3 {
    public int minChanges(String s) {
        return (int) IntStream.range(0, s.length() / 2).filter(i -> s.charAt(2 * i) != s.charAt(2 * i + 1)).count();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2914_minimum_number_of_changes_to_make_binary_string_beautiful/java/Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1Test.java)
- [`Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2914_minimum_number_of_changes_to_make_binary_string_beautiful/java/Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach2Test.java)
- [`Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2914_minimum_number_of_changes_to_make_binary_string_beautiful/java/Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
