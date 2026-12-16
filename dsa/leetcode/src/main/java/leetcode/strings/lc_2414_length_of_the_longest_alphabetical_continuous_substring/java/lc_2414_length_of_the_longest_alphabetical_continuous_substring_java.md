<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2414 — Length of the Longest Alphabetical Continuous Substring

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2414** | 🟡 Medium | String | [`Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1.java`](./Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1.java) · [`Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2.java`](./Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2.java) | [Open Problem](https://leetcode.com/problems/length-of-the-longest-alphabetical-continuous-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An **alphabetical continuous string** is a string consisting of consecutive letters in the alphabet. In other words, it is any substring of the string `"abcdefghijklmnopqrstuvwxyz"`.

  * For example, `"abc"` is an alphabetical continuous string, while `"acb"` and `"za"` are not.



Given a string `s` consisting of lowercase letters only, return the _length of the**longest** alphabetical continuous substring._

**Example 1:**
    
    
    **Input:** s = "abacaba"
    **Output:** 2
    **Explanation:** There are 4 distinct continuous substrings: "a", "b", "c" and "ab".
    "ab" is the longest continuous substring.
    

**Example 2:**
    
    
    **Input:** s = "abcde"
    **Output:** 5
    **Explanation:** "abcde" is the longest continuous substring.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only English lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Solution for Beginners – Longest Continuous Substring — [`Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1.java`](./Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is to find the longest substring in which the characters are continuous in the alphabet (e.g., "abcde").
The key insight is that if two consecutive characters differ by exactly 1 in their ASCII/Unicode values, then they are consecutive letters
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize two counters:

* count =  length of the current continuous substring.

* ans  = maximum length found so far.

2. Traverse the string character by character.

* If s[i+1] - s[i] == 1, increment count and update ans.

* Otherwise, reset count = 1 because continuity breaks.

3. At the end, return ans.
**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/length-of-the-longest-alphabetical-continuous-substring/solutions/7143997/)_

```java
import java.util.*;

public class Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1 {
    public int longestContinuousSubstring(String s) {
            int ans = 1 , count = 1;
            for(int i = 0; i< s.length() - 1 ; i++){
                if(s.charAt(i + 1) - s.charAt(i) == 1){ 
                    count++;
                    ans = Math.max(ans,count);
                }
                else count = 1;
            }

            return ans;
    }
}
```

### 💡 Approach 2: 2414. Length of the Longest Alphabetical Continuous Substring — [`Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2.java`](./Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2.java)

#### 📝 Explanation

**Approach**

- Just do what the question says.
- Don't overthink.

_Explanation source: [original post](https://leetcode.com/problems/length-of-the-longest-alphabetical-continuous-substring/solutions/7866284/)_

```java
import java.util.*;

public class Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2 {
    public int longestContinuousSubstring(String s) {
        int longestString = 1;
        int subLen = 1;
        for(int i = 0; i < s.length() - 1; i++){
            char char1 = s.charAt(i);
            char char2 = s.charAt(i+1);
            if(char1 == char2 - 1){
                subLen++;
                longestString = Math.max(longestString, subLen);
            } else {
                subLen = 1;
            }
        }
        return longestString;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2414_length_of_the_longest_alphabetical_continuous_substring/java/Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1Test.java)
- [`Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2414_length_of_the_longest_alphabetical_continuous_substring/java/Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
