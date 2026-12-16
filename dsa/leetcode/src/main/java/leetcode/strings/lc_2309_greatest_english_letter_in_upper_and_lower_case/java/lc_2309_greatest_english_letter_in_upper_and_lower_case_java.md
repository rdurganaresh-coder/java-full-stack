<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2309 — Greatest English Letter in Upper and Lower Case

### *Strings · Hash Table, String, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2309** | 🟢 Easy | Hash Table, String, Enumeration | [`Solution2309_GreatestEnglishLetterInUpperAndLowerCase.java`](./Solution2309_GreatestEnglishLetterInUpperAndLowerCase.java) | [Open Problem](https://leetcode.com/problems/greatest-english-letter-in-upper-and-lower-case/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string of English letters `s`, return _the**greatest** English letter which occurs as **both** a lowercase and uppercase letter in_ `s`. The returned letter should be in **uppercase**. If no such letter exists, return _an empty string_.

An English letter `b` is **greater** than another letter `a` if `b` appears **after** `a` in the English alphabet.

**Example 1:**
    
    
    **Input:** s = "l** _Ee_** TcOd _**E**_ "
    **Output:** "E"
    **Explanation:**
    The letter 'E' is the only letter to appear in both lower and upper case.
    

**Example 2:**
    
    
    **Input:** s = "a** _rR_** AzFif"
    **Output:** "R"
    **Explanation:**
    The letter 'R' is the greatest letter to appear in both lower and upper case.
    Note that 'A' and 'F' also appear in both lower and upper case, but 'R' is greater than 'F' or 'A'.
    

**Example 3:**
    
    
    **Input:** s = "AbCdEfGhIjK"
    **Output:** ""
    **Explanation:**
    There is no letter that appears in both lower and upper case.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of lowercase and uppercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution2309_GreatestEnglishLetterInUpperAndLowerCase.java`](./Solution2309_GreatestEnglishLetterInUpperAndLowerCase.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

This solution iterates through the **English letters** in reverse order, starting from **\'z\'** and moving down to **\'a\'**. For each letter, it checks if both its lowercase and uppercase versions are present in the input string. The solution returns the first letter that satisfies this condition as the greatest letter that occurs **both in lowercase and uppercase**.

**Approach**

The approach taken by this solution is quite straightforward. It uses a loop to iterate through the English letters in reverse order. For each letter, it constructs both the `lowercase` and `uppercase` versions using `Character.toString(i)` and `Character.toString(i - 32)`, respectively. It then checks if both of these versions are present in the input string using the `contains()` method. If a letter is found that satisfies this condition, it **returns** **the** **uppercase** **version** of that letter.

**Complexity**

- Time complexity: $$O(1)$$
The time complexity of this solution depends on the number of iterations performed by the loop. Since the loop iterates over a constant number of letters (26 letters in the English alphabet), the time complexity is **O(1)**.
- Space complexity:  $$O(1)$$
The space complexity of this solution is also constant. The solution uses a constant amount of additional memory to store the lower and upper strings, and no extra data structures are used. Thus, the space complexity is **O(1)**.

_Explanation source: [original post](https://leetcode.com/problems/greatest-english-letter-in-upper-and-lower-case/solutions/3906734/)_

```java
import java.util.*;

//Contest 298 brute-force feel free to share any improvements
public class Solution2309_GreatestEnglishLetterInUpperAndLowerCase {

    public String greatestLetter(String s) {
        HashSet<Integer> set = new HashSet<>();
        int ans = -1;
        for (int i = 0; i < s.length(); i++) {
            if (
                set.contains((s.charAt(i) - 32)) ||
                set.contains((s.charAt(i) + 32))
            ) ans = Math.max(ans, (int) Character.toUpperCase(s.charAt(i)));
            set.add(0 + s.charAt(i));
        }
        return ans == -1 ? "" : (char) ans + "";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2309_GreatestEnglishLetterInUpperAndLowerCaseTest.java`](../../../../../../test/java/leetcode/strings/lc_2309_greatest_english_letter_in_upper_and_lower_case/java/Solution2309_GreatestEnglishLetterInUpperAndLowerCaseTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
