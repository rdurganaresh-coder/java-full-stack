<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2486 — Append Characters to String to Make Subsequence

### *Sliding Window & Two Pointers · Two Pointers, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2486** | 🟡 Medium | Two Pointers, String, Greedy | [`Solution2486_AppendCharactersToStringToMakeSubsequence_Approach1.java`](./Solution2486_AppendCharactersToStringToMakeSubsequence_Approach1.java) · [`Solution2486_AppendCharactersToStringToMakeSubsequence_Approach2.java`](./Solution2486_AppendCharactersToStringToMakeSubsequence_Approach2.java) | [Open Problem](https://leetcode.com/problems/append-characters-to-string-to-make-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s` and `t` consisting of only lowercase English letters.

Return _the minimum number of characters that need to be appended to the end of_`s` _so that_`t` _becomes a**subsequence** of _`s`.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.

**Example 1:**
    
    
    **Input:** s = "coaching", t = "coding"
    **Output:** 4
    **Explanation:** Append the characters "ding" to the end of s so that s = "coachingding".
    Now, t is a subsequence of s ("_**co**_ aching _**ding**_ ").
    It can be shown that appending any 3 characters to the end of s will never make t a subsequence.
    

**Example 2:**
    
    
    **Input:** s = "abcde", t = "a"
    **Output:** 0
    **Explanation:** t is already a subsequence of s ("_**a**_ bcde").
    

**Example 3:**
    
    
    **Input:** s = "z", t = "abcde"
    **Output:** 5
    **Explanation:** Append the characters "abcde" to the end of s so that s = "zabcde".
    Now, t is a subsequence of s ("z _**abcde**_ ").
    It can be shown that appending any 4 characters to the end of s will never make t a subsequence.
    

**Constraints:**

  * `1 <= s.length, t.length <= 10^5`
  * `s` and `t` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2486_AppendCharactersToStringToMakeSubsequence_Approach1.java`](./Solution2486_AppendCharactersToStringToMakeSubsequence_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Intuition**

To make `t` a subsequence of `s`, we need to find the longest prefix of `t` that is already a subsequence of `s`. The remaining characters of `t` that are not part of this longest prefix will need to be appended to the end of `s`.

**Approach**

1. **Two Pointers Technique**:
   - Use two pointers, one (`i`) for `s` and one (`j`) for `t`.
   - Traverse through `s` and `t` simultaneously. If characters `s[i]` and `t[j]` match, move both pointers forward. If they don\u2019t match, move only the pointer `i` for `s`.
   - The goal is to find how many characters from `t` we can match in `s` sequentially.
2. **Remaining Characters**:
   - After the traversal, if the pointer `j` is equal to the length of `t`, it means all characters in `t` are matched in `s`, and no characters need to be appended.
   - Otherwise, the number of characters that need to be appended is the length of `t` minus the position of `j`.

**Complexity Analysis**

- **Time Complexity**: O(n + m), where `n` is the length of `s` and `m` is the length of `t`. This is because we are traversing both strings once.
- **Space Complexity**: O(1), as we are using a constant amount of space for the pointers and no additional data structures.

**Explanation with Example**

1. **Example 1**:
   - `s = "coaching"`, `t = "coding"`
   - Traverse through `s` and match characters with `t`:
     - `c` matches `c`
     - `o` matches `o`
     - `a` does not match `d`
     - `c` does not match `d`
     - `h` does not match `d`
     - `i` matches `d`
     - `n` does not match `i`
     - `g` matches `i`
   - Remaining characters in `t` after matching: "ding"
   - Append "ding" to `s`
   - Output: `4`

2. **Example 2**:
   - `s = "abcde"`, `t = "a"`
   - `t` is already a subsequence of `s`.
   - Output: `0`

3. **Example 3**:
   - `s = "z"`, `t = "abcde"`
   - No characters in `s` match with `t`.
   - Append "abcde" to `s`
   - Output: `5`

This approach ensures that we find the minimum number of characters that need to be appended to `s` so that `t` becomes a subsequence.

**Step-by-Step Explanation**

**1. Initialize Pointers and Variables**
- `s_index` for string `s` starts at 0.
- `t_index` for string `t` starts at 0.
- `s_length` is the length of `s`.
- `t_length` is the length of `t`.

**2. Traversing the Strings**

- **Table of Iteration**

| Step | `s_index` | `t_index` | `s[s_index]` | `t[t_index]` | Action                                 | Comment                                 |
|------|-----------|-----------|--------------|--------------|----------------------------------------|-----------------------------------------|
| 1    | 0         | 0         | \'c\'          | \'c\'          | Move both `s_index` and `t_index`      | Characters match                        |
| 2    | 1         | 1         | \'o\'          | \'o\'          | Move both `s_index` and `t_index`      | Characters match                        |
| 3    | 2         | 2         | \'a\'          | \'d\'          | Move `s_index`                         | Characters do not match                 |
| 4    | 3         | 2         | \'c\'          | \'d\'          | Move `s_index`                         | Characters do not match                 |
| 5    | 4         | 2         | \'h\'          | \'d\'          | Move `s_index`                         | Characters do not match                 |
| 6    | 5         | 2         | \'i\'          | \'d\'          | Move `s_index`                         | Characters do not match                 |
| 7    | 6         | 2         | \'n\'          | \'d\'          | Move `s_index`                         | Characters do not match                 |
| 8    | 7         | 2         | \'g\'          | \'d\'          | Move `s_index`                         | Characters do not match                 |
| 9    | 8         | 2         | End of `s`   | \'d\'          | End of `s`, calculate remaining `t` | Remaining `t` is "ding"                  |

- **Observation:**
  - `t_index` is at position 2.
  - Remaining characters in `t` are `t[2:] = "ding"`.

**3. Calculate the Number of Characters to Append**
- Remaining characters in `t` that need to be appended to `s` = `t_length - t_index`.
- For example, if `t` = "coding" and `t_index` is 2:
  - Remaining characters = `t[2:] = "ding"`.
  - Number of characters to append = 5 - 2 = 3.

**Final Result**

- Append "ding" to `s` to make `t` a subsequence of `s`.
- **Output**: `4`

**Summary**

- **Initialize pointers** for `s` and `t`.
- **Traverse through `s`** using a while loop.
- **Check character match** and move pointers accordingly.
- **Calculate remaining characters** of `t` and return the count.
- This approach efficiently finds the minimum number of characters to append to `s` to make `t` a subsequence of `s`.

_Explanation source: [original post](https://leetcode.com/problems/append-characters-to-string-to-make-subsequence/solutions/5249501/)_

```java
import java.util.*;

public class Solution2486_AppendCharactersToStringToMakeSubsequence_Approach1 {

    public int appendCharacters(String s, String t) {
        int first = 0, longestPrefix = 0;

        while (first < s.length() && longestPrefix < t.length()) {
            if (s.charAt(first) == t.charAt(longestPrefix)) {
                // Since at the current position both the characters are equal,
                // increment longestPrefix by 1
                longestPrefix++;
            }
            first++;
        }

        // The number of characters appended is given by the difference in
        // length of t and longestPrefix
        return t.length() - longestPrefix;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution2486_AppendCharactersToStringToMakeSubsequence_Approach2.java`](./Solution2486_AppendCharactersToStringToMakeSubsequence_Approach2.java)

```java
import java.util.*;

public class Solution2486_AppendCharactersToStringToMakeSubsequence_Approach2 {
    public int appendCharacters(String s, String t) {
        int i = 0, j = 0;
        while(i < s.length() && j < t.length()){
            if(s.charAt(i) == t.charAt(j)){
                j++;
            }
            i++;
        }
        return t.length() - j;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2486_AppendCharactersToStringToMakeSubsequence_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2486_append_characters_to_string_to_make_subsequence/java/Solution2486_AppendCharactersToStringToMakeSubsequence_Approach1Test.java)
- [`Solution2486_AppendCharactersToStringToMakeSubsequence_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2486_append_characters_to_string_to_make_subsequence/java/Solution2486_AppendCharactersToStringToMakeSubsequence_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
