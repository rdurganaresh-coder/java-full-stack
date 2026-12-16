<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1358 — Number of Substrings Containing All Three Characters

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1358** | 🟡 Medium | Hash Table, String, Sliding Window | [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1.java`](./Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1.java) · [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2.java`](./Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2.java) · [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3.java`](./Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` consisting only of characters _a_ , _b_ and _c_.

Return the number of substrings containing **at least** one occurrence of all these characters _a_ , _b_ and _c_.

**Example 1:**
    
    
    **Input:** s = "abcabc"
    **Output:** 10
    **Explanation:** The substrings containing at least one occurrence of the characters  _a_ ,  _b_ and  _c are "_ abc _", "_ abca _", "_ abcab _", "_ abcabc _", "_ bca _", "_ bcab _", "_ bcabc _", "_ cab _", "_ cabc _"_ and _"_ abc _"_(**again**)_._
    

**Example 2:**
    
    
    **Input:** s = "aaacb"
    **Output:** 3
    **Explanation:** The substrings containing at least one occurrence of the characters  _a_ ,  _b_ and  _c are "_ aaacb _", "_ aacb _"_ and _"_ acb _".___
    

**Example 3:**
    
    
    **Input:** s = "abc"
    **Output:** 1
    

**Constraints:**

  * `3 <= s.length <= 5 x 10^4`
  * `s` only consists of `'a'`, `'b'` or `'c'` characters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1.java`](./Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1.java)

```java
import java.util.*;

public class Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1 {

    public int numberOfSubstrings(String s) {
        int len = s.length();
        int left = 0, right = 0;
        // Track frequency of a, b, c
        int[] freq = new int[3];
        int total = 0;

        while (right < len) {
            // Add character at right pointer to frequency array
            char curr = s.charAt(right);
            freq[curr - 'a']++;

            // While we have all required characters
            while (hasAllChars(freq)) {
                // All substrings from current window to end are valid
                // Add count of these substrings to result
                total += len - right;

                // Remove leftmost character and move left pointer
                char leftChar = s.charAt(left);
                freq[leftChar - 'a']--;
                left++;
            }

            right++;
        }

        return total;
    }

    private boolean hasAllChars(int[] freq) {
        // Check if we have at least one of each character
        return freq[0] > 0 && freq[1] > 0 && freq[2] > 0;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2.java`](./Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2.java)

```java
import java.util.*;

public class Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2 {

    public int numberOfSubstrings(String s) {
        int len = s.length();
        // Track last position of a, b, c
        int[] lastPos = { -1, -1, -1 };
        int total = 0;

        for (int pos = 0; pos < len; pos++) {
            // Update last position of current character
            lastPos[s.charAt(pos) - 'a'] = pos;

            // Add count of valid substrings ending at current position
            // If any character is missing, min will be -1
            // Else min gives leftmost required character position
            total += 1 + Math.min(lastPos[0], Math.min(lastPos[1], lastPos[2]));
        }

        return total;
    }
}
```

### 💡 Approach 3: ✔️ Sliding Window | Python | C++ | Java | JS | C# | Go | Rust | Swift | Kotlin — [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3.java`](./Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3.java)

#### 📝 Explanation

**Intuition**

We need to count all substrings that contain at least one occurrence of `'a'`, `'b'`, and `'c'`. My first thought was to use a **sliding window** approach, as it's well-suited for finding substrings with specific character constraints.

**Approach**

The key insight is using a sliding window with two pointers (`left` and `right`) to efficiently find all valid substrings:
  1. Maintain a sliding window and a **hash map** (dictionary) to count occurrences of `'a'`, `'b'`, and `'c'`.
  2. Expand the window by moving the `right` pointer and incrementing the count of the character at that position.
  3. When the window contains at least one of each required character, we have a valid window.
  4. For each valid window from `[left, right]`, all substrings that start at position `left` and end at or after position `right` will also be valid. There are `len(s) - right` such substrings.
  5. Contract the window from the `left` by incrementing the `left `pointer and decrementing the character count, until the window is no longer valid.
  6. Repeat this process until the `right` pointer reaches the end of the string.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/solutions/6522736/)_

```java
import java.util.*;

public class Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3 {
    public int numberOfSubstrings(String s) {
        int count = 0;
        int left = 0;
        int[] charCount = new int[3];

        for (int right = 0; right < s.length(); right++) {
            charCount[s.charAt(right) - 'a']++;

            while (charCount[0] > 0 && charCount[1] > 0 && charCount[2] > 0) {
                count += s.length() - right;
                charCount[s.charAt(left) - 'a']--;
                left++;
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1358_number_of_substrings_containing_all_three_characters/java/Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1Test.java)
- [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1358_number_of_substrings_containing_all_three_characters/java/Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2Test.java)
- [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1358_number_of_substrings_containing_all_three_characters/java/Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
