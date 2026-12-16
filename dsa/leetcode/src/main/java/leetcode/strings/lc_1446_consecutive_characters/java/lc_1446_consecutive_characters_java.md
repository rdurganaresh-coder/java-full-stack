<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1446 — Consecutive Characters

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1446** | 🟢 Easy | String | [`Solution1446_ConsecutiveCharacters_Approach1.java`](./Solution1446_ConsecutiveCharacters_Approach1.java) · [`Solution1446_ConsecutiveCharacters_Approach2.java`](./Solution1446_ConsecutiveCharacters_Approach2.java) · [`Solution1446_ConsecutiveCharacters_Approach3.java`](./Solution1446_ConsecutiveCharacters_Approach3.java) | [Open Problem](https://leetcode.com/problems/consecutive-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **power** of the string is the maximum length of a non-empty substring that contains only one unique character.

Given a string `s`, return _the**power** of_ `s`.

**Example 1:**
    
    
    **Input:** s = "leetcode"
    **Output:** 2
    **Explanation:** The substring "ee" is of length 2 with the character 'e' only.
    

**Example 2:**
    
    
    **Input:** s = "abbcccddddeeeeedcba"
    **Output:** 5
    **Explanation:** The substring "eeeee" is of length 5 with the character 'e' only.
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1446_ConsecutiveCharacters_Approach1.java`](./Solution1446_ConsecutiveCharacters_Approach1.java)

```java
import java.util.*;

public class Solution1446_ConsecutiveCharacters_Approach1 {
    public int maxPower(String s) {
        int count = 0;
        int maxCount = 0;
        char previous = ' ';
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == previous) {
                // if same as previous one, increase the count
                count++;
            } else {
                // else, reset the count
                count = 1;
                previous = c;
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }
}
```

### 💡 Approach 2: JAVA || BEATS 99% || EASY SOLUTION — [`Solution1446_ConsecutiveCharacters_Approach2.java`](./Solution1446_ConsecutiveCharacters_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem can be solved by iterating through the string and keeping track of the maximum number of consecutive repeated characters.
**Approach**

<!-- Describe your approach to solving the problem. -->
The approach is to use a simple loop to iterate through the string, comparing each character with the previous one. If the characters are the same, increment a counter. If the characters are different, update the maximum count if necessary and reset the counter.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n), where n is the length of the string, since we are making a single pass through the string.
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1), since we are only using a constant amount of space to store the maximum count and the current count.

_Explanation source: [original post](https://leetcode.com/problems/consecutive-characters/solutions/6706394/)_

```java
import java.util.*;

public class Solution1446_ConsecutiveCharacters_Approach2 {
    public int maxPower(String s) {
      int max=1;
      int count=1;

      for(int i=1;i<s.length();i++) {
        char curr=s.charAt(i);
        char prev=s.charAt(i-1);

        if(curr==prev) {
            count++;
        } else {
            max=Math.max(max,count);
            count=1;
        }
      }
      max=Math.max(max,count);
      return max;
    }
}
```

### 💡 Approach 3: 😼 Easy to Understand in Java (Most optimal approach Beats 100%) — [`Solution1446_ConsecutiveCharacters_Approach3.java`](./Solution1446_ConsecutiveCharacters_Approach3.java)

#### 📝 Explanation

**Idea**

We can use a linear pass and check if the previous char is the same as the current. This way we don't need an additional data structure. We just keep track of the current "streak" and the best we've encountered so far. The hardest pitfalls from here are:

 1. We need to start at index 1 (`int i=1`) so we can check the previous char with `s.charAt(i-1)` without going out of bounds at `-1`
 2. The minimum return value will always be 1. The first char will always be unique, so we can start with `streak = 1` and `best = 1`. This negates any issues that might come from starting at `i=1`

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/consecutive-characters/solutions/8480337/)_

```java
import java.util.*;

public class Solution1446_ConsecutiveCharacters_Approach3 {
    public int maxPower(String s) {
        int best = 1;
        int streak = 1;
        for(int i = 1; i < s.length(); i++) {
            if(s.charAt(i) == s.charAt(i-1)) {
                streak++;
                best = Math.max(best,streak);
                continue;
            }
            streak = 1;
        }
        return best;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1446_ConsecutiveCharacters_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1446_consecutive_characters/java/Solution1446_ConsecutiveCharacters_Approach1Test.java)
- [`Solution1446_ConsecutiveCharacters_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1446_consecutive_characters/java/Solution1446_ConsecutiveCharacters_Approach2Test.java)
- [`Solution1446_ConsecutiveCharacters_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1446_consecutive_characters/java/Solution1446_ConsecutiveCharacters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
