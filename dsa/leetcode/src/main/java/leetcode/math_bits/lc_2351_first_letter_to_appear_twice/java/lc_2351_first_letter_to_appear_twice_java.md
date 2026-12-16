<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2351 — First Letter to Appear Twice

### *Bit Manipulation & Math · Hash Table, String, Bit Manipulation, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2351** | 🟢 Easy | Hash Table, String, Bit Manipulation, Counting | [`Solution2351_FirstLetterToAppearTwice.java`](./Solution2351_FirstLetterToAppearTwice.java) | [Open Problem](https://leetcode.com/problems/first-letter-to-appear-twice/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` consisting of lowercase English letters, return _the first letter to appear**twice**_.

**Note** :

  * A letter `a` appears twice before another letter `b` if the **second** occurrence of `a` is before the **second** occurrence of `b`.
  * `s` will contain at least one letter that appears twice.



**Example 1:**
    
    
    **Input:** s = "abccbaacz"
    **Output:** "c"
    **Explanation:**
    The letter 'a' appears on the indexes 0, 5 and 6.
    The letter 'b' appears on the indexes 1 and 4.
    The letter 'c' appears on the indexes 2, 3 and 7.
    The letter 'z' appears on the index 8.
    The letter 'c' is the first letter to appear twice, because out of all the letters the index of its second occurrence is the smallest.
    

**Example 2:**
    
    
    **Input:** s = "abcdd"
    **Output:** "d"
    **Explanation:**
    The only letter that appears twice is 'd' so we return 'd'.
    

**Constraints:**

  * `2 <= s.length <= 100`
  * `s` consists of lowercase English letters.
  * `s` has at least one repeated letter.

---

## ☕ Java Solutions

### 💡 Approach 1: Java Beats 100%... Easy Than You Think — [`Solution2351_FirstLetterToAppearTwice.java`](./Solution2351_FirstLetterToAppearTwice.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

Will be using HashSet so no duplicates are stored

So the first character to be found in the HashSet during iteration is the first character that is repeated twice

As the character is returned inside the loop so we write return ' ' outside the loop which returns nothing

**Complexity**

- Time complexity:

    O(n)

- Space complexity:

    O(1)

_Explanation source: [original post](https://leetcode.com/problems/first-letter-to-appear-twice/solutions/8401247/)_

```java
import java.util.*;

public class Solution2351_FirstLetterToAppearTwice {
    public char repeatedCharacter(String s) {
        HashSet<Character> h = new HashSet<>();
        for(int i = 0; i < s.length(); i++){
            if(h.contains(s.charAt(i)))
                return s.charAt(i);
            h.add(s.charAt(i));
        }
        return ' ';
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2351_FirstLetterToAppearTwiceTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2351_first_letter_to_appear_twice/java/Solution2351_FirstLetterToAppearTwiceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
