<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1903 — Largest Odd Number in String

### *Bit Manipulation & Math · Math, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1903** | 🟢 Easy | Math, String, Greedy | [`Solution1903_LargestOddNumberInString_Approach1.java`](./Solution1903_LargestOddNumberInString_Approach1.java) · [`Solution1903_LargestOddNumberInString_Approach2.java`](./Solution1903_LargestOddNumberInString_Approach2.java) | [Open Problem](https://leetcode.com/problems/largest-odd-number-in-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `num`, representing a large integer. Return _the**largest-valued odd** integer (as a string) that is a **non-empty substring** of _`num` _, or an empty string_`""`_if no odd integer exists_.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** num = "52"
    **Output:** "5"
    **Explanation:** The only non-empty substrings are "5", "2", and "52". "5" is the only odd number.
    

**Example 2:**
    
    
    **Input:** num = "4206"
    **Output:** ""
    **Explanation:** There are no odd numbers in "4206".
    

**Example 3:**
    
    
    **Input:** num = "35427"
    **Output:** "35427"
    **Explanation:** "35427" is already an odd number.
    

**Constraints:**

  * `1 <= num.length <= 10^5`
  * `num` only consists of digits and does not contain any leading zeros.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1903_LargestOddNumberInString_Approach1.java`](./Solution1903_LargestOddNumberInString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Iterate through from the last

---

**Solution Video**

\u25A0 Timeline of the video

`0:04` Coding
`1:18` Time Complexity and Space Complexity
`1:31` Step by step algorithm with my solution code

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

Thank you for your support!

---

**Approach**

**How we think about a solution**

Simply, in determining whether a digit is even or odd, it is determined by the least significant digit\'s value, so we iterate from the least significant digit.

We start iteration from the last.

Convert string `2` to integer `2` then

Move next

Convert string `5` to integer `5` then

Now we found the odd number in the least significant digit.

Let\'s see a real algorithm!

---

1. **Iteration through Digits:**

   - The loop iterates through each character in the input string `num` in reverse order, starting from the least significant digit (`len(num) - 1`) and going up to the most significant digit (`-1`) with a step of `-1`.

2. **Check for Odd Digit:**

   - For each digit at the current index `i`, it converts the character to an integer and checks if it\'s an odd number (`% 2 == 1`).

3. **Return the Largest Odd Number:**

   - If an odd digit is found, it returns the substring of the input string from the beginning up to the current index (inclusive). This substring represents the largest odd number.

4. **Return Empty String if No Odd Digit:**

   - If no odd digit is found in the entire string, the function returns an empty string.

This algorithm efficiently identifies and returns the largest odd number by iterating through the digits in reverse order. The process stops as soon as an odd digit is encountered, ensuring that the result is the largest possible odd number.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

\u25A0 Twitter
https://twitter.com/CodingNinjaAZ

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/construct-string-from-binary-tree/solutions/4376889/video-give-me-7-minutes-how-we-think-about-a-solution/

video

\u25A0 Timeline of the video

`0:05` How we create an output string
`2:07` Coding
`4:30` Time Complexity and Space Complexity
`4:49` Step by step of recursion process
`7:27` Step by step algorithm with my solution code

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/calculate-money-in-leetcode-bank/solutions/4368080/video-give-me-10-minutes-how-we-think-about-a-solution/

video

\u25A0 Timeline of the video
`0:06` Understand the description and think about key points
`1:56` How to calculate weekly base and days within the week
`4:35` Coding
`5:15` Time Complexity and Space Complexity
`5:35` Think about another idea with O(1) time
`10:22` Coding
`12:04` Time Complexity and Space Complexity

_Explanation source: [original post](https://leetcode.com/problems/largest-odd-number-in-string/solutions/6097961/)_

```java
import java.util.*;

public class Solution1903_LargestOddNumberInString_Approach1 {
    public String largestOddNumber(String num) {
        for (int i = num.length() - 1; i >= 0; i--) {
            if (Character.getNumericValue(num.charAt(i)) % 2 != 0) {
                return num.substring(0, i + 1);
            }
        }
        
        return "";
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1903_LargestOddNumberInString_Approach2.java`](./Solution1903_LargestOddNumberInString_Approach2.java)

```java
import java.util.*;

public class Solution1903_LargestOddNumberInString_Approach2 {
    public String largestOddNumber(String num) {
        String res = "";
        for(int i = num.length()-1; i >= 0; i--){
            if(num.charAt(i) % 2 != 0){
                res = num.substring(0, i+1);
                break;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1903_LargestOddNumberInString_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1903_largest_odd_number_in_string/java/Solution1903_LargestOddNumberInString_Approach1Test.java)
- [`Solution1903_LargestOddNumberInString_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1903_largest_odd_number_in_string/java/Solution1903_LargestOddNumberInString_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
