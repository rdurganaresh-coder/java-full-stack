<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2384 — Largest Palindromic Number

### *Strings · Hash Table, String, Greedy, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2384** | 🟡 Medium | Hash Table, String, Greedy, Counting | [`Solution2384_LargestPalindromicNumber.java`](./Solution2384_LargestPalindromicNumber.java) | [Open Problem](https://leetcode.com/problems/largest-palindromic-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `num` consisting of digits only.

Return _the**largest palindromic** integer (in the form of a string) that can be formed using digits taken from _`num`. It should not contain **leading zeroes**.

**Notes:**

  * You do **not** need to use all the digits of `num`, but you must use **at least** one digit.
  * The digits can be reordered.



**Example 1:**
    
    
    **Input:** num = "444947137"
    **Output:** "7449447"
    **Explanation:** 
    Use the digits "4449477" from "_**44494**_ _**7**_ 13 _**7**_ " to form the palindromic integer "7449447".
    It can be shown that "7449447" is the largest palindromic integer that can be formed.
    

**Example 2:**
    
    
    **Input:** num = "00009"
    **Output:** "9"
    **Explanation:** 
    It can be shown that "9" is the largest palindromic integer that can be formed.
    Note that the integer returned should not contain leading zeroes.
    

**Constraints:**

  * `1 <= num.length <= 10^5`
  * `num` consists of digits.

---

## ☕ Java Solutions

### 💡 Approach 1: 💥 Build the biggest palindrome using high digits first — mirror it smartly! 🔁🔥 — [`Solution2384_LargestPalindromicNumber.java`](./Solution2384_LargestPalindromicNumber.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To form the largest palindromic number from given digits, we need the highest digits at the ends and at most one odd frequency digit in the center.
-Count the frequency of each digit.
-From highest to lowest digit:
-Build the first half using floor(freq / 2).
-Keep track of the largest odd-count digit for the middle.
-Mirror the first half to complete the palindrome.
-Avoid leading zeros unless the whole result is "0".

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(NlogN)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/largest-palindromic-number/solutions/6625476/)_

```java
import java.util.*;

public class Solution2384_LargestPalindromicNumber {
    public String largestPalindromic(String num) {
        TreeMap<Character, Integer> map = new TreeMap<>(Collections.reverseOrder());
        for (char c : num.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        StringBuilder sb = new StringBuilder();
        boolean b = false;
        char c = '0';
        for (char k : map.keySet()) { 
            int freq = map.get(k);
            if (freq % 2 == 0) {
                for (int i = 0; i < freq / 2; i++) {
                    if (sb.length() > 0 || k != '0')
                        sb.append(k);
                }
            } else {
                for (int i = 0; i < freq / 2; i++) {
                    if (sb.length() > 0 || k != '0')
                        sb.append(k);
                }
                if (!b || k > c) { 
                    c = k;
                }
                b = true;
            }
        }
        String s = sb.toString();
        StringBuilder result = new StringBuilder(s);
        if (b) result.append(c);
        result.append(new StringBuilder(s).reverse());
        return result.length() == 0 ? "0" : result.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2384_LargestPalindromicNumberTest.java`](../../../../../../test/java/leetcode/strings/lc_2384_largest_palindromic_number/java/Solution2384_LargestPalindromicNumberTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
