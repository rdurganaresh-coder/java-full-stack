<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2390 — Removing Stars From a String

### *Stacks & Queues · String, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2390** | 🟡 Medium | String, Stack, Simulation | [`Solution2390_RemovingStarsFromAString.java`](./Solution2390_RemovingStarsFromAString.java) | [Open Problem](https://leetcode.com/problems/removing-stars-from-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`, which contains stars `*`.

In one operation, you can:

  * Choose a star in `s`.
  * Remove the closest **non-star** character to its **left** , as well as remove the star itself.



Return _the string after**all** stars have been removed_.

**Note:**

  * The input will be generated such that the operation is always possible.
  * It can be shown that the resulting string will always be unique.



**Example 1:**
    
    
    **Input:** s = "leet**cod*e"
    **Output:** "lecoe"
    **Explanation:** Performing the removals from left to right:
    - The closest character to the 1^st star is 't' in "lee** _t_** **cod*e". s becomes "lee*cod*e".
    - The closest character to the 2^nd star is 'e' in "le** _e_** *cod*e". s becomes "lecod*e".
    - The closest character to the 3^rd star is 'd' in "leco** _d_** *e". s becomes "lecoe".
    There are no more stars, so we return "lecoe".

**Example 2:**
    
    
    **Input:** s = "erase*****"
    **Output:** ""
    **Explanation:** The entire string is removed, so we return an empty string.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters and stars `*`.
  * The operation above can be performed on `s`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution2390_RemovingStarsFromAString.java`](./Solution2390_RemovingStarsFromAString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

This code defines a function removeStars that takes a string s as input and returns a modified version of the input string with all asterisks (*) removed along with the preceding character.

Here is a step-by-step explanation of the code:
1. Initialize an empty list ans that will be used to build the modified string.
2. Loop through each character i in the input string s.
3. If the current character i is an asterisk, remove the last element from the ans list.
4. If the current character i is not an asterisk, add it to the end of the ans list.
5. Join the elements in the ans list into a string and return the result.

For example, if the input string is ``abc*d*ef*g*``, the function would first create an empty list ``ans = []``. Then, it would loop through each character in the string as follows:
- i = \'a\': append \'a\' to ans (ans = [\'a\'])
- i = \'b\': append \'b\' to ans (ans = [\'a\', \'b\'])
- i = \'c\': append \'c\' to ans (ans = [\'a\', \'b\', \'c\'])
- i = \'*\': remove the last element from ans (ans = [\'a\', \'b\'])
- i = \'d\': append \'d\' to ans (ans = [\'a\', \'b\', \'d\'])
- i = \'*\': remove the last element from ans (ans = [\'a\',\'b\'])
- i = \'e\': append \'e\' to ans (ans = [\'a\',\'b\', \'e\'])
- i = \'f\': append \'f\' to ans (ans = [\'a\',\'b\', \'e\', \'f\'])
- i = \'*\': remove the last element from ans (ans = [\'a\',\'b\', \'e\'])
- i = \'g\': append \'g\' to ans (ans = [\'a\',\'b\', \'e\', \'g\'])
- i== \'*\': remove the last element from ans (ans = [\'a\',\'b\', \'e\'])

Finally, the function would join the elements in ans into a string (\'abe\') and return the result.
**Please Upvote \uD83D\uDE07**

_Explanation source: [original post](https://leetcode.com/problems/removing-stars-from-a-string/solutions/3402366/)_

```java
import java.util.*;

public class Solution2390_RemovingStarsFromAString {
    public String removeStars(String s) {

        // Create a new stack to keep track of characters encountered so far
        Stack<Character> stk = new Stack<>();
        
        // Iterate over each character in the input string
        for (char c : s.toCharArray()) {
            // If the current character is a star,
            // remove the topmost character from the stack
            if (c == '*') {
                stk.pop();
            }
            // If the current character is not a star, add it to the stack
            else {
                stk.push(c);
            }
        }
        
        // StringBuilder to store the characters in the stack
        StringBuilder sb = new StringBuilder();
        for (char c : stk) {
            sb.append(c);
        }
        
        // Convert the StringBuilder to a string and return it as the output
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2390_RemovingStarsFromAStringTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2390_removing_stars_from_a_string/java/Solution2390_RemovingStarsFromAStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
