<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2825 — Make String a Subsequence Using Cyclic Increments

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2825** | 🟡 Medium | Two Pointers, String | [`Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1.java`](./Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1.java) · [`Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2.java`](./Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2.java) | [Open Problem](https://leetcode.com/problems/make-string-a-subsequence-using-cyclic-increments/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** strings `str1` and `str2`.

In an operation, you select a **set** of indices in `str1`, and for each index `i` in the set, increment `str1[i]` to the next character **cyclically**. That is `'a'` becomes `'b'`, `'b'` becomes `'c'`, and so on, and `'z'` becomes `'a'`.

Return `true` _if it is possible to make_`str2` _a subsequence of_`str1` _by performing the operation**at most once**_ , _and_ `false` _otherwise_.

**Note:** A subsequence of a string is a new string that is formed from the original string by deleting some (possibly none) of the characters without disturbing the relative positions of the remaining characters.

**Example 1:**
    
    
    **Input:** str1 = "abc", str2 = "ad"
    **Output:** true
    **Explanation:** Select index 2 in str1.
    Increment str1[2] to become 'd'. 
    Hence, str1 becomes "abd" and str2 is now a subsequence. Therefore, true is returned.

**Example 2:**
    
    
    **Input:** str1 = "zc", str2 = "ad"
    **Output:** true
    **Explanation:** Select indices 0 and 1 in str1. 
    Increment str1[0] to become 'a'. 
    Increment str1[1] to become 'd'. 
    Hence, str1 becomes "ad" and str2 is now a subsequence. Therefore, true is returned.

**Example 3:**
    
    
    **Input:** str1 = "ab", str2 = "d"
    **Output:** false
    **Explanation:** In this example, it can be shown that it is impossible to make str2 a subsequence of str1 using the operation at most once. 
    Therefore, false is returned.

**Constraints:**

  * `1 <= str1.length <= 10^5`
  * `1 <= str2.length <= 10^5`
  * `str1` and `str2` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1.java`](./Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**1 Greedy Two Pointers (Rust,Ruby,Swift,C# - 100% Py - 97% )**

- Complexity - Time O(n) & Space O(1)

**2 Edit: better way, not mine (inspired [An-Wen Deng solution](https://leetcode.com/problems/make-string-a-subsequence-using-cyclic-increments/solutions/6110652/1-pass-2-pointers-beats-100), If you like UpVote in that link)**

- Complexity - Time O(n) & Space O(1)

**3 Greedy Two Pointers (Java,Rust - 100%)**

- Complexity - Time O(n) & Space O(1)

**Explanation**

---

**Intuition**

**Approach #1**

- `targetIdx` - Cur position in target string
- `targetLen` - length of target string

**Main Loop - Comparison Character**

- for Current Charater in source string...

`ord(currChar)` - Get ASCII value of current source character
`ord(target[targetIdx])`- Get ASCII value of cur target char
`-`(subtraction) and `< 2` - Subtracting the numbers tells us the difference in the alphabet between the characters ( **if** 0 = same, **if** 1 = one move , more? not good)
`% 26` -  handles alphabet wrapped (z -> a)

Done.

---

**Most common String Interview Problems**

List based on my research (interviews, reddit, github) Probably not 100% accurate but very close to my recruitments. Leetcode Premium is probably more accurate [I don\'t have]

**Easy:** [[20. Valid Parentheses]](https://leetcode.com/problems/valid-parentheses/solutions/6013115/solution) [[28. Find the Index of the First Occurrence in a String]](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string) [[13. Roman to Integer]](https://leetcode.com/problems/roman-to-integer/solutions/6021029/beats-100-explained-step-by-step-list-most-common-string-interview-problems/) [[125. Valid Palindrome]](https://leetcode.com/problems/valid-palindrome) [[680. Valid Palindrome II]](https://leetcode.com/problems/valid-palindrome-ii) [[67. Add Binary]](https://leetcode.com/problems/add-binary)

**Medium/Hard:** [[8. String to Integer (atoi)]](https://leetcode.com/problems/string-to-integer-atoi/solutions/6013112/solution/) [[3. Longest Substring Without Repeating Characters]](https://leetcode.com/problems/longest-substring-without-repeating-characters/solutions/6013106/solutions/) [[5. Longest Palindromic Substring]](https://leetcode.com/problems/longest-palindromic-substring/solutions/6013111/solution/) [[937. Reorder Data in Log Files]](https://leetcode.com/problems/reorder-data-in-log-files) [[68. Text Justification]](https://leetcode.com/problems/text-justification) [[32. Longest Valid Parentheses]](https://leetcode.com/problems/longest-valid-parentheses) [[12. Integer to Roman]](https://leetcode.com/problems/integer-to-roman/solutions/6023402/solutions) [[22. Generate Parentheses]](https://leetcode.com/problems/generate-parentheses) [[65. Valid Number]](https://leetcode.com/problems/valid-number) [[49. Group Anagrams]](https://leetcode.com/problems/group-anagrams)

**[Interview Questions and Answers Repository](https://github.com/RooTinfinite/Interview-questions-and-answers)**

_Explanation source: [original post](https://leetcode.com/problems/make-string-a-subsequence-using-cyclic-increments/solutions/6110638/)_

```java
import java.util.*;

public class Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1 {

    public boolean canMakeSubsequence(String str1, String str2) {
        int lengthStr1 = str1.length();

        // Try all possible combinations of character increments
        for (int mask = 0; mask < (1 << lengthStr1); mask++) {
            StringBuilder temp = new StringBuilder(str1);

            // Apply increments based on current mask
            for (int str1Index = 0; str1Index < lengthStr1; str1Index++) {
                if ((mask & (1 << str1Index)) != 0) {
                    temp.setCharAt(
                        str1Index,
                        getNextChar(temp.charAt(str1Index))
                    );
                }
            }

            // Check if str2 is a subsequence of the modified string
            if (isSubsequence(temp.toString(), str2)) {
                return true;
            }
        }

        return false;
    }

    // Helper function to get the next character cyclically
    private char getNextChar(char str1Char) {
        return str1Char == 'z' ? 'a' : (char) (str1Char + 1);
    }

    // Helper function to check if str2 is a subsequence of str1
    private boolean isSubsequence(String str1, String str2) {
        int str1Index = 0, str2Index = 0;
        int lengthStr1 = str1.length(), lengthStr2 = str2.length();

        // Traverse through both strings using a while loop
        while (str1Index < lengthStr1 && str2Index < lengthStr2) {
            if (str1.charAt(str1Index) == str2.charAt(str2Index)) {
                str2Index++;
            }
            str1Index++;
        }
        // Check if all characters in str2 were matched
        return str2Index == lengthStr2;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2.java`](./Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2.java)

```java
import java.util.*;

public class Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2 {

    public boolean canMakeSubsequence(String str1, String str2) {
        int str2Index = 0;
        int lengthStr1 = str1.length(), lengthStr2 = str2.length();

        // Traverse through both strings using a for loop
        for (
            int str1Index = 0;
            str1Index < lengthStr1 && str2Index < lengthStr2;
            ++str1Index
        ) {
            // Check if characters match, or if str1[str1Index] can be incremented to str2[str2Index]
            if (
                str1.charAt(str1Index) == str2.charAt(str2Index) ||
                (str1.charAt(str1Index) + 1 == str2.charAt(str2Index)) ||
                (str1.charAt(str1Index) - 25 == str2.charAt(str2Index))
            ) {
                // If match found, move to next character in str2
                str2Index++;
            }
        }
        // Check if all characters in str2 were matched
        return str2Index == lengthStr2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2825_make_string_a_subsequence_using_cyclic_increments/java/Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1Test.java)
- [`Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2825_make_string_a_subsequence_using_cyclic_increments/java/Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
