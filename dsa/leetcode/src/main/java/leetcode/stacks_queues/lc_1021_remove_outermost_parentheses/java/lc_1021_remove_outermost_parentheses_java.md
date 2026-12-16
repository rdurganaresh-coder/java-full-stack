<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1021 — Remove Outermost Parentheses

### *Stacks & Queues · String, Stack, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1021** | 🟢 Easy | String, Stack, Bracket Sequences | [`Solution1021_RemoveOutermostParentheses_Approach1.java`](./Solution1021_RemoveOutermostParentheses_Approach1.java) · [`Solution1021_RemoveOutermostParentheses_Approach2.java`](./Solution1021_RemoveOutermostParentheses_Approach2.java) · [`Solution1021_RemoveOutermostParentheses_Approach3.java`](./Solution1021_RemoveOutermostParentheses_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-outermost-parentheses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A valid parentheses string is either empty `""`, `"(" + A + ")"`, or `A + B`, where `A` and `B` are valid parentheses strings, and `+` represents string concatenation.

  * For example, `""`, `"()"`, `"(())()"`, and `"(()(()))"` are all valid parentheses strings.



A valid parentheses string `s` is primitive if it is nonempty, and there does not exist a way to split it into `s = A + B`, with `A` and `B` nonempty valid parentheses strings.

Given a valid parentheses string `s`, consider its primitive decomposition: `s = P_1 + P_2 + ... + P_k`, where `P_i` are primitive valid parentheses strings.

Return `s` _after removing the outermost parentheses of every primitive string in the primitive decomposition of_`s`.

**Example 1:**
    
    
    **Input:** s = "(()())(())"
    **Output:** "()()()"
    **Explanation:** 
    The input string is "(()())(())", with primitive decomposition "(()())" + "(())".
    After removing outer parentheses of each part, this is "()()" + "()" = "()()()".
    

**Example 2:**
    
    
    **Input:** s = "(()())(())(()(()))"
    **Output:** "()()()()(())"
    **Explanation:** 
    The input string is "(()())(())(()(()))", with primitive decomposition "(()())" + "(())" + "(()(()))".
    After removing outer parentheses of each part, this is "()()" + "()" + "()(())" = "()()()()(())".
    

**Example 3:**
    
    
    **Input:** s = "()()"
    **Output:** ""
    **Explanation:** 
    The input string is "()()", with primitive decomposition "()" + "()".
    After removing outer parentheses of each part, this is "" + "" = "".
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'('` or `')'`.
  * `s` is a valid parentheses string.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1021_RemoveOutermostParentheses_Approach1.java`](./Solution1021_RemoveOutermostParentheses_Approach1.java)

```java
import java.util.*;

public class Solution1021_RemoveOutermostParentheses_Approach1 {

    public String removeOuterParentheses(String s) {
        StringBuilder res = new StringBuilder();
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ')') {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                res.append(c);
            }
            if (c == '(') {
                stack.push(c);
            }
        }
        return res.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1021_RemoveOutermostParentheses_Approach2.java`](./Solution1021_RemoveOutermostParentheses_Approach2.java)

```java
import java.util.*;

public class Solution1021_RemoveOutermostParentheses_Approach2 {

    public String removeOuterParentheses(String s) {
        int level = 0;
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ')') {
                level--;
            }
            if (level > 0) {
                res.append(c);
            }
            if (c == '(') {
                level++;
            }
        }
        return res.toString();
    }
}
```

### 💡 Approach 3:  [Beats 100%🔥] | Without Stack🚀 | Java, Python, C++, JavaScript — [`Solution1021_RemoveOutermostParentheses_Approach3.java`](./Solution1021_RemoveOutermostParentheses_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

Each primitive valid parentheses string is fully enclosed and balanced.
We can track the depth of open `(` and close `)` using a counter.
The outermost parentheses always balance to zero. We skip them and keep the inner part.

---

**🛠️ Approach**

- Traverse the string using two pointers `start` and `end`.
- Use a counter `sum` to track the depth of parentheses.
- When `sum == 0`, it means we've reached the end of a primitive.
  - Add the inner part (excluding the outermost `()`).
  - Update `start` for the next primitive.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(n)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/remove-outermost-parentheses/solutions/6911367/)_

```java
import java.util.*;

public class Solution1021_RemoveOutermostParentheses_Approach3 {
    public String removeOuterParentheses(String s) {
        int sum = 0, start = 0, end = 0;
        StringBuilder res = new StringBuilder();

        while (end < s.length()) {
            if (s.charAt(end) == '(') sum++;
            else sum--;

            if (sum == 0) {
                res.append(s.substring(start + 1, end)); // exclude outer
                start = end + 1;
            }
            end++;
        }
        return res.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1021_RemoveOutermostParentheses_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1021_remove_outermost_parentheses/java/Solution1021_RemoveOutermostParentheses_Approach1Test.java)
- [`Solution1021_RemoveOutermostParentheses_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1021_remove_outermost_parentheses/java/Solution1021_RemoveOutermostParentheses_Approach2Test.java)
- [`Solution1021_RemoveOutermostParentheses_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1021_remove_outermost_parentheses/java/Solution1021_RemoveOutermostParentheses_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
