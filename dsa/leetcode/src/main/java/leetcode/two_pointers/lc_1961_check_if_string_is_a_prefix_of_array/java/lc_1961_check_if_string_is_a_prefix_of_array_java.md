<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1961 — Check If String Is a Prefix of Array

### *Sliding Window & Two Pointers · Array, Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1961** | 🟢 Easy | Array, Two Pointers, String | [`Solution1961_CheckIfStringIsAPrefixOfArray_Approach1.java`](./Solution1961_CheckIfStringIsAPrefixOfArray_Approach1.java) · [`Solution1961_CheckIfStringIsAPrefixOfArray_Approach2.java`](./Solution1961_CheckIfStringIsAPrefixOfArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and an array of strings `words`, determine whether `s` is a **prefix string** of `words`.

A string `s` is a **prefix string** of `words` if `s` can be made by concatenating the first `k` strings in `words` for some **positive** `k` no larger than `words.length`.

Return `true` _if_`s` _is a**prefix string** of _`words` _, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** s = "iloveleetcode", words = ["i","love","leetcode","apples"]
    **Output:** true
    **Explanation:**
    s can be made by concatenating "i", "love", and "leetcode" together.
    

**Example 2:**
    
    
    **Input:** s = "iloveleetcode", words = ["apples","i","love","leetcode"]
    **Output:** false
    **Explanation:**
    It is impossible to make s using a prefix of arr.

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 20`
  * `1 <= s.length <= 1000`
  * `words[i]` and `s` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1961_CheckIfStringIsAPrefixOfArray_Approach1.java`](./Solution1961_CheckIfStringIsAPrefixOfArray_Approach1.java)

```java
import java.util.*;

public class Solution1961_CheckIfStringIsAPrefixOfArray_Approach1 {

    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();
        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                if (i < n && word.charAt(j) == s.charAt(i)) {
                    ++i;
                } else {
                    // s ended early or the current character does not match
                    return false;
                }
            }
            if (i == n) {
                // The prefix condition is satisfied
                return true;
            }
        }
        // s still has characters left after all words have been traversed
        return false;
    }
}
```

### 💡 Approach 2: 🔥Most Optimized | Java |🧑‍💻 BEGINNER FRIENDLY — [`Solution1961_CheckIfStringIsAPrefixOfArray_Approach2.java`](./Solution1961_CheckIfStringIsAPrefixOfArray_Approach2.java)

#### 📝 Explanation

---

**👉 Intuition 💡**

We are given a string `s` and an array of strings `words`.
The task is to determine whether `s` can be formed by concatenating the first few strings in `words`, in order.
If at any point the concatenated string equals `s`, we return `true`.
If the concatenated string becomes longer than `s`, we can safely return `false` early.

---

**👉 Approach 🧠**

- Use a `StringBuilder` to build the prefix incrementally.
- Iterate through each word in `words`:
  - Append the word to the `StringBuilder`.
  - If the current string equals `s`, return `true`.
  - If the current string becomes longer than `s`, return `false` early to avoid unnecessary work.
- If the loop completes without a match, return `false`.

---

**👉 Dry Run**

**Input:** `s = "iloveleetcode"`, `words = ["i","love","leetcode","apples"]`
**Output:** `true`

- Step 1: Append `"i"` → `"i"` ≠ `s`
- Step 2: Append `"love"` → `"ilove"` ≠ `s`
- Step 3: Append `"leetcode"` → `"iloveleetcode"` = `s` ✅ return `true`

---

**⏳ Complexity Analysis**

- **Time complexity:** O(n) — where *n* is the length of `s`. Each character is appended and compared at most once.
- **Space complexity:** O(n) — for the `StringBuilder`.

---

**💻 Code Implementation**

_Explanation source: [original post](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/solutions/6912307/)_

```java
import java.util.*;

public class Solution1961_CheckIfStringIsAPrefixOfArray_Approach2 {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            sb.append(word);
            if (sb.toString().equals(s))
                return true;
            if (sb.length() > s.length())
                return false;
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1961_CheckIfStringIsAPrefixOfArray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1961_check_if_string_is_a_prefix_of_array/java/Solution1961_CheckIfStringIsAPrefixOfArray_Approach1Test.java)
- [`Solution1961_CheckIfStringIsAPrefixOfArray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1961_check_if_string_is_a_prefix_of_array/java/Solution1961_CheckIfStringIsAPrefixOfArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
