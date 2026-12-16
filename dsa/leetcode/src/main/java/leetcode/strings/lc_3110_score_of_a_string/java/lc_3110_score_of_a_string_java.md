<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3110 — Score of a String

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3110** | 🟢 Easy | String | [`Solution3110_ScoreOfAString_Approach1.java`](./Solution3110_ScoreOfAString_Approach1.java) · [`Solution3110_ScoreOfAString_Approach2.java`](./Solution3110_ScoreOfAString_Approach2.java) | [Open Problem](https://leetcode.com/problems/score-of-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`. The **score** of a string is defined as the sum of the absolute difference between the **ASCII** values of adjacent characters.

Return the **score** of __`s`.

**Example 1:**

**Input:** s = "hello"

**Output:** 13

**Explanation:**

The **ASCII** values of the characters in `s` are: `'h' = 104`, `'e' = 101`, `'l' = 108`, `'o' = 111`. So, the score of `s` would be `|104 - 101| + |101 - 108| + |108 - 108| + |108 - 111| = 3 + 7 + 0 + 3 = 13`.

**Example 2:**

**Input:** s = "zaz"

**Output:** 50

**Explanation:**

The **ASCII** values of the characters in `s` are: `'z' = 122`, `'a' = 97`. So, the score of `s` would be `|122 - 97| + |97 - 122| = 25 + 25 = 50`.

**Constraints:**

  * `2 <= s.length <= 100`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3110_ScoreOfAString_Approach1.java`](./Solution3110_ScoreOfAString_Approach1.java)

```java
import java.util.*;

public class Solution3110_ScoreOfAString_Approach1 {
    public int scoreOfString(String s) {
        int score = 0;
        // Iterate over all indices from 0 to the second-to-last index
        // Calculate and accumulate the absolute difference of ASCII values
        // between adjacent characters
        for (int i = 0; i < s.length() - 1; i++) {
            score += Math.abs(s.charAt(i) - s.charAt(i + 1));
        }
        return score;
    }
}
```

### 💡 Approach 2: ✅Detailed Explanation💯Beginner Friendly🔥Simple and Easy🔥Strings🔥 — [`Solution3110_ScoreOfAString_Approach2.java`](./Solution3110_ScoreOfAString_Approach2.java)

#### 📝 Explanation

**Submission Link:** [Python-96.79%](https://leetcode.com/problems/score-of-a-string/submissions/1273707818?envType=daily-question&envId=2024-06-01), [Java-99.87%](https://leetcode.com/problems/score-of-a-string/submissions/1273713616?envType=daily-question&envId=2024-06-01), [C++ - 100%](https://leetcode.com/problems/score-of-a-string/submissions/1273715136?envType=daily-question&envId=2024-06-01)

**🎯 Problem Explanation**

We are given a string `s` and we need to calculate the score of this string.
The score is defined as the sum of the absolute differences between the ASCII values of each pair of adjacent/side-by-side characters in the string. Essentially, for each pair of characters next to each other, we find the difference in their ASCII values, take the absolute value of that difference, and sum all these values to get the final score.

**🤔 Intuition**

The intuition is straightforward: iterate through the string from index 0 to n-2(last 2nd character) and compute the absolute difference between each consecutive pair of characters.
**What do you need to know before?**

- Absolute difference is modules/positive difference between two numbers.
  - We perform this |a-b| with `abs()` or `Math.abs()` method according to language.
- ASCII values are the numerical representations of characters in the ASCII (American Standard Code for Information Interchange) encoding system, where each character is assigned a unique integer between **0** and **127**.
    - Lower case alphabets starts from `97`(a) to `122`(z).
    - In some languages like Java & C++ we can directly subtract string, internally ASCII values are subtracted.
    - For other languages which doesn't support operation between character, first we have to get ASCII values then subtract. We can use `ord()` method to get character's ASCII value.
> We can use `chr()` function to do the reverse. ASCII value to character.

**⚙️ Dry Run**

Input: s = "hello"
Initialize: res = 0
|Iteration|s[i]|s[i+1]|┃s[i] - s[i+1]┃|res|
|:-:|:------:|:------:|:--:|:----:|
| 0 | h->104 | e->101 | 3 | 3 (+3) |
| 1 | e->101 | l->108 | -7 | 10 (+7) |
| 2 | l->108 | l->108 | 0 | 10 (+0) |
| 3 | l->108 | o->111 | -3 | 13 (+3) |

**🧠 Approach**

1. **Initialize a Variable for the Score**:
   - Start with a variable `res` initialized to 0 to keep track of the total score.
2. **Iterate Through the String**:
   - Use a loop to go through each character in the string except the last one.
   - For each character, calculate the absolute difference between its ASCII value and the ASCII value of the next character.
   - Add this difference to `res`.
3. **Return the Result**:
   - After processing all the characters, return the total score stored in `res`.

**📒 Complexity**

- ⏰ Time complexity: $$O(n)$$. We iterate through the string once, so the time complexity is linear.
- 🧺 Space complexity: $$O(1)$$. We only use a few extra variables for the computation, so the space complexity is constant.

**🧑‍💻 Code**

---

**🎓 Bonus Pro level Python Code**

---
**Please consider giving me an Upvote!**

_Explanation source: [original post](https://leetcode.com/problems/score-of-a-string/solutions/5237642/)_

```java
import java.util.*;

public class Solution3110_ScoreOfAString_Approach2 {
    public int scoreOfString(String s) {
        int res = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            res += Math.abs(s.charAt(i) - s.charAt(i + 1));
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3110_ScoreOfAString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3110_score_of_a_string/java/Solution3110_ScoreOfAString_Approach1Test.java)
- [`Solution3110_ScoreOfAString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3110_score_of_a_string/java/Solution3110_ScoreOfAString_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
