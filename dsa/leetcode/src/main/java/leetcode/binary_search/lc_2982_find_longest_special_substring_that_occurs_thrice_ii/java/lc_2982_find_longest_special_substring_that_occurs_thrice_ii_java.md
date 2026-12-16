<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2982 — Find Longest Special Substring That Occurs Thrice II

### *Binary Search · Hash Table, String, Binary Search, Sliding Window, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2982** | 🟡 Medium | Hash Table, String, Binary Search, Sliding Window, Counting | [`Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1.java`](./Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1.java) · [`Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2.java`](./Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-longest-special-substring-that-occurs-thrice-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` that consists of lowercase English letters.

A string is called **special** if it is made up of only a single character. For example, the string `"abc"` is not special, whereas the strings `"ddd"`, `"zz"`, and `"f"` are special.

Return _the length of the**longest special substring** of _`s` _which occurs**at least thrice**_ , _or_`-1` _if no special substring occurs at least thrice_.

A **substring** is a contiguous **non-empty** sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "aaaa"
    **Output:** 2
    **Explanation:** The longest special substring which occurs thrice is "aa": substrings "_**aa**_ aa", "a _**aa**_ a", and "aa _**aa**_ ".
    It can be shown that the maximum length achievable is 2.
    

**Example 2:**
    
    
    **Input:** s = "abcdef"
    **Output:** -1
    **Explanation:** There exists no special substring which occurs at least thrice. Hence return -1.
    

**Example 3:**
    
    
    **Input:** s = "abcaba"
    **Output:** 1
    **Explanation:** The longest special substring which occurs thrice is "a": substrings "_**a**_ bcaba", "abc _**a**_ ba", and "abcab _**a**_ ".
    It can be shown that the maximum length achievable is 1.
    

**Constraints:**

  * `3 <= s.length <= 5 * 10^5`
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1.java`](./Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The algorithm traverses the input string, keeping track of the frequency of special substrings for each character and their lengths. The nested loops then search for special substrings that occur at least thrice, updating the maximum length accordingly. The final result is the length of the longest special substring that occurs at least thrice, or -1 if no such substring is found.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Approach**

1) Initialization:
n = len(s): Get the length of the input string s.
freq = [[0] * (n + 1) for _ in range(26)]: Initialize a 2D array freq to store the frequency of characters. The rows represent characters (\'a\' to \'z\'), and columns represent the length of special substrings. freq[i][j] stores the count of special substrings of length j ending with the character at index i.
Loop through the string:

2. pre = s[0]: Initialize the previous character as the first character of the string.
len_val = 1: Initialize the length of the current special substring as 1.
freq[ord(pre) - ord(\'a\')][1] = 1: Increment the count of special substrings of length 1 ending with the initial character.
Iterate through the string:

3. Loop from index 1 to n-1.
If the current character (cur) is the same as the previous character (pre), increment the length of the current special substring (len_val) and update the frequency count.
If the characters are different, reset the length to 1 and update the frequency count for the new character.
Calculate the answer:

4. Loop through the frequency array.
For each character, traverse the frequencies in reverse order.
If the cumulative frequency (pre_sum) is greater than or equal to 3, update the answer with the maximum length found.
Return the answer:

5. Return the maximum length of a special substring that occurs at least thrice, or -1 if no such substring is found.
<!-- Describe your approach to solving the problem. -->

<!-- Describe your first thoughts on how to solve this problem. -->

_Explanation source: [original post](https://leetcode.com/problems/find-longest-special-substring-that-occurs-thrice-ii/solutions/4481019/)_

```java
import java.util.*;

public class Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1 {

    public int maximumLength(String s) {
        int[][] frequency = new int[26][s.length() + 1];
        char previousCharacter = s.charAt(0);
        int substringLength = 1;

        frequency[s.charAt(0) - 'a'][1] = 1;
        int ans = -1;

        for (int charIdx = 1; charIdx < s.length(); charIdx++) {
            char currentCharacter = s.charAt(charIdx);
            // If the current character is equal to the previous character, add it to the
            // mapping and increment the substring length.
            if (currentCharacter == previousCharacter) {
                substringLength++;
                int count = 1;
                frequency[currentCharacter - 'a'][substringLength] += 1;
            } else {
                // Otherwise, reset substring length to 1.
                previousCharacter = currentCharacter;
                substringLength = 1;
                frequency[currentCharacter - 'a'][1] += 1;
            }
        }

        // Calculate the cumulative sum from the end for every character and find the
        // maximum possible answer.
        for (int charIdx = 0; charIdx < 26; charIdx++) {
            for (int len = s.length() - 1; len >= 1; len--) {
                frequency[charIdx][len] += frequency[charIdx][len + 1];
                if (frequency[charIdx][len] >= 3) {
                    ans = Math.max(ans, len);
                    break;
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2.java`](./Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2.java)

```java
import java.util.*;

public class Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2 {

    // Method to return the minimum of three values
    public int min(int a, int b, int c) {
        return a < Math.min(b, c) ? a : Math.min(b, c);
    }

    public int maximumLength(String s) {
        int substringLength = 0, ans = -1;
        char previousCharacter = '\0';
        int[][] substringLengths = new int[26][3];

        // Initialize the substringLengths array to -1
        for (int charIdx = 0; charIdx < 26; charIdx++) {
            for (int lenIdx = 0; lenIdx < 3; lenIdx++) {
                substringLengths[charIdx][lenIdx] = -1;
            }
        }

        for (char character : s.toCharArray()) {
            if (character == previousCharacter) {
                substringLength++;
            } else {
                substringLength = 1;
                previousCharacter = character;
            }

            // Replace the minimum frequency with the current length if it is greater
            int index = character - 'a';
            int minLength = min(
                substringLengths[index][0],
                substringLengths[index][1],
                substringLengths[index][2]
            );
            if (substringLength > minLength) {
                if (substringLengths[index][0] == minLength) {
                    substringLengths[index][0] = substringLength;
                } else if (substringLengths[index][1] == minLength) {
                    substringLengths[index][1] = substringLength;
                } else {
                    substringLengths[index][2] = substringLength;
                }
            }
        }

        // Find the character with the maximum value of its minimum frequency
        for (int charIdx = 0; charIdx < 26; charIdx++) {
            ans = Math.max(
                ans,
                min(
                    substringLengths[charIdx][0],
                    substringLengths[charIdx][1],
                    substringLengths[charIdx][2]
                )
            );
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2982_find_longest_special_substring_that_occurs_thrice_ii/java/Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1Test.java)
- [`Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2982_find_longest_special_substring_that_occurs_thrice_ii/java/Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
