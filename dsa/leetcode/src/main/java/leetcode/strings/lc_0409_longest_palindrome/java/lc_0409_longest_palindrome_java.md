<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #409 — Longest Palindrome

### *Strings · Hash Table, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#409** | 🟢 Easy | Hash Table, String, Greedy | [`Solution0409_LongestPalindrome_Approach1.java`](./Solution0409_LongestPalindrome_Approach1.java) · [`Solution0409_LongestPalindrome_Approach2.java`](./Solution0409_LongestPalindrome_Approach2.java) · [`Solution0409_LongestPalindrome_Approach3.java`](./Solution0409_LongestPalindrome_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-palindrome/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` which consists of lowercase or uppercase letters, return the length of the **longest palindrome** that can be built with those letters.

Letters are **case sensitive** , for example, `"Aa"` is not considered a palindrome.

**Example 1:**
    
    
    **Input:** s = "abccccdd"
    **Output:** 7
    **Explanation:** One longest palindrome that can be built is "dccaccd", whose length is 7.
    

**Example 2:**
    
    
    **Input:** s = "a"
    **Output:** 1
    **Explanation:** The longest palindrome that can be built is "a", whose length is 1.
    

**Constraints:**

  * `1 <= s.length <= 2000`
  * `s` consists of lowercase **and/or** uppercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0409_LongestPalindrome_Approach1.java`](./Solution0409_LongestPalindrome_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition of this Problem**

<!-- Describe your first thoughts on how to solve this problem. -->
**NOTE - PLEASE READ APPROACH FIRST THEN SEE THE CODE. YOU WILL DEFINITELY UNDERSTAND THE CODE LINE BY LINE AFTER SEEING THE APPROACH.**

**Approach for this Problem**

1. Initialize two variables, oddCount to store the number of characters with an odd count of occurrences and an unordered map ump to store the count of each character in the string.
2. Iterate through the string and for each character ch, increment the count of that character in the unordered map.
3. If the count of the current character ch is odd, increment oddCount. If the count is even, decrement oddCount.
4. If oddCount is greater than 1, return s.length() - oddCount + 1, which is the maximum length of a palindrome that can be formed by using all but one character with an odd count of occurrences.
5. If oddCount is not greater than 1, return s.length(), which is the length of the original string, as all characters can be used to form a palindrome.
<!-- Describe your approach to solving the problem. -->

**Humble Request**

- Please let me know in comments if there is need to do any improvement in my approach, code....anything.
- **Let\'s connect on** https://www.linkedin.com/in/abhinash-singh-1b851b188

**Time Complexity and Space Complexity**

- Time complexity: **O(n)**, where n is the length of the string s. This is because we are iterating through the string only once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(m)**, where m is the number of unique characters in the string. This is because we are using an unordered map to store the count of each character.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome/solutions/3156147/)_

```java
import java.util.*;

public class Solution0409_LongestPalindrome_Approach1 {

    public int longestPalindrome(String s) {
        // Map to store frequency of occurrence of each character
        Map<Character, Integer> frequencyMap = new HashMap<>();
        // Count frequencies
        for (char c : s.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        int res = 0;
        boolean hasOddFrequency = false;
        for (int freq : frequencyMap.values()) {
            // Check is the frequency is even
            if ((freq % 2) == 0) {
                res += freq;
            } else {
                // If the frequency is odd, one occurrence of the
                // character will remain without a match
                res += freq - 1;
                hasOddFrequency = true;
            }
        }
        // If hasOddFrequency is true, we have at least one unmatched
        // character to make the center of an odd length palindrome.
        if (hasOddFrequency) return res + 1;

        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0409_LongestPalindrome_Approach2.java`](./Solution0409_LongestPalindrome_Approach2.java)

```java
import java.util.*;

public class Solution0409_LongestPalindrome_Approach2 {

    public int longestPalindrome(String s) {
        int oddFreqCharsCount = 0;
        Map<Character, Integer> frequencyMap = new HashMap<>();

        // Loop over the string
        for (char c : s.toCharArray()) {
            // Update count of current character
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);

            // If the current freq of the character is odd,
            // increment oddCount
            if ((frequencyMap.get(c) % 2) == 1) {
                oddFreqCharsCount++;
            } else {
                oddFreqCharsCount--;
            }
        }

        // If there are characters with odd frequencies, we are
        // guaranteed to have at least one letter left unmatched,
        // which can make the center of an odd length palindrome.
        if (oddFreqCharsCount > 0) {
            return s.length() - oddFreqCharsCount + 1;
        } else {
            return s.length();
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0409_LongestPalindrome_Approach3.java`](./Solution0409_LongestPalindrome_Approach3.java)

```java
import java.util.*;

public class Solution0409_LongestPalindrome_Approach3 {

    public int longestPalindrome(String s) {
        Set<Character> characterSet = new HashSet<>();
        int res = 0;

        // Loop over characters in the string
        for (char c : s.toCharArray()) {
            // If set contains the character, match found
            if (characterSet.contains(c)) {
                characterSet.remove(c);
                // add the two occurrences to our palindrome
                res += 2;
            } else {
                // add the character to the set
                characterSet.add(c);
            }
        }

        // if any character remains, we have at least one unmatched
        // character to make the center of an odd length palindrome.
        if (!characterSet.isEmpty()) res++;

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0409_LongestPalindrome_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0409_longest_palindrome/java/Solution0409_LongestPalindrome_Approach1Test.java)
- [`Solution0409_LongestPalindrome_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0409_longest_palindrome/java/Solution0409_LongestPalindrome_Approach2Test.java)
- [`Solution0409_LongestPalindrome_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0409_longest_palindrome/java/Solution0409_LongestPalindrome_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
