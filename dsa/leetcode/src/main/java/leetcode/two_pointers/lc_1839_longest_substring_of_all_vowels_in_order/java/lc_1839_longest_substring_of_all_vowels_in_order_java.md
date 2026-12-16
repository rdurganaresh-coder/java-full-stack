<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1839 — Longest Substring Of All Vowels in Order

### *Sliding Window & Two Pointers · String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1839** | 🟡 Medium | String, Sliding Window | [`Solution1839_LongestSubstringOfAllVowelsInOrder.java`](./Solution1839_LongestSubstringOfAllVowelsInOrder.java) | [Open Problem](https://leetcode.com/problems/longest-substring-of-all-vowels-in-order/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A string is considered **beautiful** if it satisfies the following conditions:

  * Each of the 5 English vowels (`'a'`, `'e'`, `'i'`, `'o'`, `'u'`) must appear **at least once** in it.
  * The letters must be sorted in **alphabetical order** (i.e. all `'a'`s before `'e'`s, all `'e'`s before `'i'`s, etc.).



For example, strings `"aeiou"` and `"aaaaaaeiiiioou"` are considered **beautiful** , but `"uaeio"`, `"aeoiu"`, and `"aaaeeeooo"` are **not beautiful**.

Given a string `word` consisting of English vowels, return _the**length of the longest beautiful substring** of _`word` _. If no such substring exists, return_`0`.

A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** word = "aeiaaio _aaaaeiiiiouuu_ ooaauuaeiu"
    **Output:** 13
    **Explanation:** The longest beautiful substring in word is "aaaaeiiiiouuu" of length 13.

**Example 2:**
    
    
    **Input:** word = "aeeeiiiioooauuu _aeiou_ "
    **Output:** 5
    **Explanation:** The longest beautiful substring in word is "aeiou" of length 5.
    

**Example 3:**
    
    
    **Input:** word = "a"
    **Output:** 0
    **Explanation:** There is no beautiful substring, so return 0.
    

**Constraints:**

  * `1 <= word.length <= 5 * 10^5`
  * `word` consists of characters `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Longest Beautiful Substring | C++ Solution | Two Pointer + Greedy | O(N) Time — [`Solution1839_LongestSubstringOfAllVowelsInOrder.java`](./Solution1839_LongestSubstringOfAllVowelsInOrder.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We’re asked to find the length of the longest "beautiful" substring—a substring that:

- Contains all 5 vowels: 'a', 'e', 'i', 'o', 'u'

- Appears in lexicographical order (i.e., 'a' before 'e', 'e' before 'i', etc.)

Instead of checking all substrings (which would be slow), we scan the string once using a greedy + two pointer approach and track progress through the vowel stages.

**Approach**

<!-- Describe your approach to solving the problem. -->
Initialize:

- vowelStage = 1: Tracks how many vowels we've encountered in correct order

- left = 0: Start of the current valid substring

- maxLength = 0: Stores the length of the longest beautiful substring

Traverse the string from index 1 to end:

- If the current character is smaller than the previous (order break):

    - Reset vowelStage = 1, and left = i to restart tracking a new possible substring

- If the current character is greater than the previous:

    - Move to the next vowel stage (vowelStage++)

- If vowelStage == 5 (all vowels in order found):

    - Update maxLength with the length of the current window

Return maxLength at the end

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(N)
Single pass through the string of length N

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(1)
No extra space used other than a few variables

_Explanation source: [original post](https://leetcode.com/problems/longest-substring-of-all-vowels-in-order/solutions/6622943/)_

```java
import java.util.*;

public class Solution1839_LongestSubstringOfAllVowelsInOrder {
public:
    int longestBeautifulSubstring(string word) {
        int maxLength = 0, left = 0, vowelStage = 1;

        for(int i=1; i<word.size(); i++)
        {
            if(word[i] < word[i-1])
            {
                vowelStage = 1;
                left = i;
            }

            else if(word[i-1] < word[i])
            {
                vowelStage++;
            }

            if(vowelStage == 5)
            {
                maxLength = max(maxLength, i - left + 1);
            }
        }
        return maxLength;
    }
};
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1839_LongestSubstringOfAllVowelsInOrderTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1839_longest_substring_of_all_vowels_in_order/java/Solution1839_LongestSubstringOfAllVowelsInOrderTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
