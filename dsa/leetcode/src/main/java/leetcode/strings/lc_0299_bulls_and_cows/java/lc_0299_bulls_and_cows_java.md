<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #299 — Bulls and Cows

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#299** | 🟡 Medium | Hash Table, String, Counting | [`Solution0299_BullsAndCows.java`](./Solution0299_BullsAndCows.java) | [Open Problem](https://leetcode.com/problems/bulls-and-cows/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are playing the **[Bulls and Cows](https://en.wikipedia.org/wiki/Bulls_and_Cows)** game with your friend.

You write down a secret number and ask your friend to guess what the number is. When your friend makes a guess, you provide a hint with the following info:

  * The number of "bulls", which are digits in the guess that are in the correct position.
  * The number of "cows", which are digits in the guess that are in your secret number but are located in the wrong position. Specifically, the non-bull digits in the guess that could be rearranged such that they become bulls.



Given the secret number `secret` and your friend's guess `guess`, return _the hint for your friend's guess_.

The hint should be formatted as `"xAyB"`, where `x` is the number of bulls and `y` is the number of cows. Note that both `secret` and `guess` may contain duplicate digits.

**Example 1:**
    
    
    **Input:** secret = "1807", guess = "7810"
    **Output:** "1A3B"
    **Explanation:** Bulls are connected with a '|' and cows are underlined:
    "1807"
      |
    "_7_ 8 _10_ "

**Example 2:**
    
    
    **Input:** secret = "1123", guess = "0111"
    **Output:** "1A1B"
    **Explanation:** Bulls are connected with a '|' and cows are underlined:
    "1123"        "1123"
      |      or     |
    "01 _1_ 1"        "011 _1_ "
    Note that only one of the two unmatched 1s is counted as a cow since the non-bull digits can only be rearranged to allow one 1 to be a bull.
    

**Constraints:**

  * `1 <= secret.length, guess.length <= 1000`
  * `secret.length == guess.length`
  * `secret` and `guess` consist of digits only.

---

## ☕ Java Solutions

### 💡 Approach 1: CpP / JavA ||🫅Counting ||😊100% beats ||👍easy to understand — [`Solution0299_BullsAndCows.java`](./Solution0299_BullsAndCows.java)

#### 📝 Explanation

**Intuition**

The problem is to determine how many characters in the `guess` match exactly in both value and position (bulls) and how many match in value but not position (cows). A map can help track unmatched characters in the `secret` and check against unmatched characters in the `guess`.

---
**Approach**

1. Traverse the strings and count bulls where characters match in the same position.
2. For non-matching characters, store the frequency of `secret` characters in a map.
3. Traverse non-bull positions again, and if a `guess` character is present in the map, it is a cow. Decrease its count.

---
**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

---

---

_Explanation source: [original post](https://leetcode.com/problems/bulls-and-cows/solutions/6765279/)_

```java
import java.util.*;

public class Solution0299_BullsAndCows {
    public String getHint(String secret, String guess) {
        int bulls = 0;
        int cows = 0;
        int[] secretCount = new int[10];
        int[] guessCount = new int[10];

        for (int i = 0; i < secret.length(); i++) {
            char s = secret.charAt(i);
            char g = guess.charAt(i);
            if (s == g) {
                bulls++;
            } else {
                secretCount[s - '0']++;
                guessCount[g - '0']++;
            }
        }

        for (int i = 0; i < 10; i++) {
            cows += Math.min(secretCount[i], guessCount[i]);
        }

        return bulls + "A" + cows + "B";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0299_BullsAndCowsTest.java`](../../../../../../test/java/leetcode/strings/lc_0299_bulls_and_cows/java/Solution0299_BullsAndCowsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
