<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #58 — Length of Last Word

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#58** | 🟢 Easy | String | [`Solution0058_LengthOfLastWord_Approach1.java`](./Solution0058_LengthOfLastWord_Approach1.java) · [`Solution0058_LengthOfLastWord_Approach2.java`](./Solution0058_LengthOfLastWord_Approach2.java) | [Open Problem](https://leetcode.com/problems/length-of-last-word/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` consisting of words and spaces, return _the length of the**last** word in the string._

A **word** is a maximal substring consisting of non-space characters only.

**Example 1:**
    
    
    **Input:** s = "Hello World"
    **Output:** 5
    **Explanation:** The last word is "World" with length 5.
    

**Example 2:**
    
    
    **Input:** s = "   fly me   to   the moon  "
    **Output:** 4
    **Explanation:** The last word is "moon" with length 4.
    

**Example 3:**
    
    
    **Input:** s = "luffy is still joyboy"
    **Output:** 6
    **Explanation:** The last word is "joyboy" with length 6.
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists of only English letters and spaces `' '`.
  * There will be at least one word in `s`.

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100%✅| Easy & Optimized Solution🚀| JAVA/C++/Python/JS | O(n) Time & O(1) Space — [`Solution0058_LengthOfLastWord_Approach1.java`](./Solution0058_LengthOfLastWord_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

The last word is always at the end of the string, so instead of splitting the string, we can start from the end and work backwards.

First, skip any spaces at the end of the string. Then, count the characters until we reach a space or the beginning of the string.

**🚀 Approach**

1. Start from the last character using `i = s.length() - 1`.
2. Skip all trailing spaces.
3. Start counting characters of the last word.
4. Stop when we reach a space or the beginning of the string.
5. Return the count.

This avoids using `split()` and extra memory.

**⏱️ Complexity**

- Time complexity: `O(n)`
- Space complexity: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/length-of-last-word/solutions/8479439/)_

```java
import java.util.*;

public class Solution0058_LengthOfLastWord_Approach1 {
    public int lengthOfLastWord(String s) {
        int n = s.length();
        int i = n - 1;
        int len = 0;

        while(i >= 0 && s.charAt(i) == ' '){
            i--;
        }
        while(i >= 0 && s.charAt(i) != ' '){
            len++;
            i--;
        }
        return len;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0058_LengthOfLastWord_Approach2.java`](./Solution0058_LengthOfLastWord_Approach2.java)

```java
import java.util.*;

public class Solution0058_LengthOfLastWord_Approach2 {
    public int lengthOfLastWord(String s) {
       int i = s.length() - 1, length = 0;
       while (s.charAt(i) == ' ') {
           i -= 1;
       }
       while (i >= 0 && s.charAt(i) != ' ') {
           length += 1;
           i -= 1;
       } 
       return length;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0058_LengthOfLastWord_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0058_length_of_last_word/java/Solution0058_LengthOfLastWord_Approach1Test.java)
- [`Solution0058_LengthOfLastWord_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0058_length_of_last_word/java/Solution0058_LengthOfLastWord_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
