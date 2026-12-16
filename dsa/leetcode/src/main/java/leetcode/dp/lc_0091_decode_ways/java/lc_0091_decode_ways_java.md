<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #91 — Decode Ways

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#91** | 🟡 Medium | String, Dynamic Programming | [`Solution0091_DecodeWays_Approach1.java`](./Solution0091_DecodeWays_Approach1.java) · [`Solution0091_DecodeWays_Approach2.java`](./Solution0091_DecodeWays_Approach2.java) | [Open Problem](https://leetcode.com/problems/decode-ways/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have intercepted a secret message encoded as a string of numbers. The message is **decoded** via the following mapping:

`"1" -> 'A'  
"2" -> 'B'  
...  
"25" -> 'Y'  
"26" -> 'Z'`

However, while decoding the message, you realize that there are many different ways you can decode the message because some codes are contained in other codes (`"2"` and `"5"` vs `"25"`).

For example, `"11106"` can be decoded into:

  * `"AAJF"` with the grouping `(1, 1, 10, 6)`
  * `"KJF"` with the grouping `(11, 10, 6)`
  * The grouping `(1, 11, 06)` is invalid because `"06"` is not a valid code (only `"6"` is valid).



Note: there may be strings that are impossible to decode.  
  
Given a string s containing only digits, return the **number of ways** to **decode** it. If the entire string cannot be decoded in any valid way, return `0`.

The test cases are generated so that the answer fits in a **32-bit** integer.

**Example 1:**

**Input:** s = "12"

**Output:** 2

**Explanation:**

"12" could be decoded as "AB" (1 2) or "L" (12).

**Example 2:**

**Input:** s = "226"

**Output:** 3

**Explanation:**

"226" could be decoded as "BZ" (2 26), "VF" (22 6), or "BBF" (2 2 6).

**Example 3:**

**Input:** s = "06"

**Output:** 0

**Explanation:**

"06" cannot be mapped to "F" because of the leading zero ("6" is different from "06"). In this case, the string is not a valid encoding, so return 0.

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` contains only digits and may contain leading zero(s).

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Give me 10 minutes - How we think about a solution — [`Solution0091_DecodeWays_Approach1.java`](./Solution0091_DecodeWays_Approach1.java)

#### 📝 Explanation

**Intuition**

Use dynamic programming

---

**Solution Video**

■ Timeline of the video

`0:04` Explain how we solve this question
`9:20` Coding
`11:59` Time Complexity and Space Complexity
`12:11` Step by step algorithm

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**How we think about a solution**

We need to count number ways to decode input string with one digit or two digits little by little. That's why I felt like I need memo to keep results and I started to think about dynamic programming.

First of all, we initialize array for dynamic programming with length of input string + 1. The array is used to count decode ways from beginning to current character.

And update index 0 and index 1 with 1.

Index 0 is for empty string. That is one pattern.
Index 1 is for the first character(= 2). That is one pattern, because we cannot create two digits.

So, we start from index 2. And somebody is wondering we don't check the second "2" at index 1 in the input string yet. But If we are at index 2, it's easy to get one digit and two digits. just subtract 1 from current index for one digits and get characters between current index - 2 and current index for two digits.

In Python code

Now, we are at index 2.

In this case, let's consider input string as "22". We can create one digit and two digits whicha are "2" and "22".

"2" is coming from index 1 in the input string. We can create a combination with "2" at index 0 in the input string. Update index 2 in dp array with index 1 in dp array. Because "2" at index 1 is only one pattern.

We have two digits(= "22"). In this case, we use the first two characters, so combination should be ("22"). That is kind of empty and "22" combination, so add index 0 in dp to index 2. This is a reason why we add + 1 when we create dp array.

---

⭐️ Points

One more important thing is that valid range from "1" to "26". If the one digit and two digits are in the range, we can add ways.

---

Go next. Let's consider input string as "221". We will create  "1" and "21".

---

⭐️ Points

As you can see, possible combination with one digit should be current index - 1, because we only use current character for one digit, so all previous combinations will be possible combinations.

possible combination with two digit should be current index - 2, because we use the latest two characters for two digits, so combinations before current index - 2 will be possible combinations.

---

Go next. Let's consider input string as "2215". We will create  "5" and "15".

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by step algorithm**

**Input Validation**

- **Explanation:** Checks if the first character of the string is '0'. If it is, there's no valid decoding, and the function returns 0.

**Initialization**

- **Explanation:** Initializes an array `dp` of size `n + 1` to store the number of decodings for each position. Sets base cases: an empty string and a single character both have one decoding.

**Iteration**

- **Explanation:** The loop starts from the third character and goes up to the end of the string.

**Extract Digits**

- **Explanation:** Extracts one-digit (`one`) and two-digit (`two`) integers from the string.

**Count Ways for One-Digit**

- **Explanation:** If `one` is between 1 and 9, adds the number of ways to decode one-digit to `dp[i]`.

**Count Ways for Two-Digits**

- **Explanation:** If `two` is between 10 and 26, adds the number of ways to decode two-digits to `dp[i]`.

**Final Result**

- **Explanation:** The final result is the number of ways to decode the entire string, which is stored in `dp[n]`.

---

Thank you for reading my post.

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/minimum-time-to-make-rope-colorful/solutions/4467083/video-give-me-5-minutes-how-we-think-about-a-solution/

video

■ Timeline of the video

`0:05` Explain the first key point
`2:44` Explain the second key point
`4:37` Coding
`6:11` Time Complexity and Space Complexity
`6:23` Step by step algorithm

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/minimum-changes-to-make-alternating-binary-string/solutions/4452843/video-give-me-5-minutes-how-we-think-about-a-solution/

video

■ Timeline of the video

`0:06` Explain difficulty of the question
`1:18` Think about starting with "1"
`3:27` Think about starting with "0"
`7:25` Think about "10010100"
`8:39` Coding
`9:36` Time Complexity and Space Complexity
`9:49` Step by step algorithm

_Explanation source: [original post](https://leetcode.com/problems/decode-ways/solutions/6744144/)_

```java
import java.util.*;

public class Solution0091_DecodeWays_Approach1 {
    public int numDecodings(String s) {
        if (s.charAt(0) == '0') {
            return 0;
        }

        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            int one = Character.getNumericValue(s.charAt(i - 1));
            int two = Integer.parseInt(s.substring(i - 2, i));

            if (1 <= one && one <= 9) {
                dp[i] += dp[i - 1];
            }
            if (10 <= two && two <= 26) {
                dp[i] += dp[i - 2];
            }
        }

        return dp[n];        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0091_DecodeWays_Approach2.java`](./Solution0091_DecodeWays_Approach2.java)

```java
import java.util.*;

// Optimal
public class Solution0091_DecodeWays_Approach2 {

    public int numDecodings(String s) {
        int twoBack = 1; // empty string
        int oneBack = s.charAt(0) == '0' ? 0 : 1;
        int current = oneBack;
        for (int i = 2; i < s.length() + 1; i++) {
            current = 0;
            if (s.charAt(i - 1) != '0') {
                current += oneBack;
            }
            if (
                s.charAt(i - 2) == '1' ||
                (s.charAt(i - 2) == '2' && s.charAt(i - 1) < '7')
            ) {
                current += twoBack;
            }
            twoBack = oneBack;
            oneBack = current;
        }
        return current;
    }
}

//bottom up
class Solution {

    public int numDecodings(String s) {
        int[] dp = new int[s.length() + 1];
        dp[0] = 1; // empty string
        dp[1] = s.charAt(0) == '0' ? 0 : 1;
        for (int i = 2; i < s.length() + 1; i++) {
            if (s.charAt(i - 1) != '0') {
                dp[i] += dp[i - 1];
            }
            if (
                s.charAt(i - 2) == '1' ||
                (s.charAt(i - 2) == '2' && s.charAt(i - 1) < '7')
            ) {
                dp[i] += dp[i - 2];
            }
        }
        return dp[s.length()];
    }
}

//top down with memoization
class Solution {

    public int numDecodings(String s) {
        return numDecodings(s, 0, new Integer[s.length()]);
    }

    private int numDecodings(String s, int i, Integer[] dp) {
        if (i == s.length()) return 1;
        if (s.charAt(i) == '0') return 0;
        if (dp[i] != null) return dp[i];
        int count = 0;
        count += numDecodings(s, i + 1, dp);
        if (
            i < s.length() - 1 &&
            (s.charAt(i) == '1' || s.charAt(i) == '2' && s.charAt(i + 1) < '7')
        ) {
            count += numDecodings(s, i + 2, dp);
        }
        dp[i] = count;
        return dp[i];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0091_DecodeWays_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0091_decode_ways/java/Solution0091_DecodeWays_Approach1Test.java)
- [`Solution0091_DecodeWays_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0091_decode_ways/java/Solution0091_DecodeWays_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
