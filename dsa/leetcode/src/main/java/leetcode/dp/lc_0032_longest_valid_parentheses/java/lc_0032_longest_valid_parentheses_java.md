<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #32 — Longest Valid Parentheses

### *Dynamic Programming · String, Dynamic Programming, Stack, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#32** | 🔴 Hard | String, Dynamic Programming, Stack, Bracket Sequences | [`Solution0032_LongestValidParentheses_Approach1.java`](./Solution0032_LongestValidParentheses_Approach1.java) · [`Solution0032_LongestValidParentheses_Approach2.java`](./Solution0032_LongestValidParentheses_Approach2.java) | [Open Problem](https://leetcode.com/problems/longest-valid-parentheses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string containing just the characters `'('` and `')'`, return _the length of the longest valid (well-formed) parentheses_ _substring_.

**Example 1:**
    
    
    **Input:** s = "(()"
    **Output:** 2
    **Explanation:** The longest valid parentheses substring is "()".
    

**Example 2:**
    
    
    **Input:** s = ")()())"
    **Output:** 4
    **Explanation:** The longest valid parentheses substring is "()()".
    

**Example 3:**
    
    
    **Input:** s = ""
    **Output:** 0
    

**Constraints:**

  * `0 <= s.length <= 3 * 10^4`
  * `s[i]` is `'('`, or `')'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Stack Solution - Video Explanation — [`Solution0032_LongestValidParentheses_Approach1.java`](./Solution0032_LongestValidParentheses_Approach1.java)

#### 📝 Explanation

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

---

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ My recent video**

**20 Valid Parentheses**

_Explanation source: [original post](https://leetcode.com/problems/longest-valid-parentheses/solutions/5373015/)_

```java
import java.util.*;

public class Solution0032_LongestValidParentheses_Approach1 {
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int max_len = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    max_len = Math.max(max_len, i - stack.peek());
                }
            }
        }

        return max_len;        
    }
}
```

### 💡 Approach 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0032_LongestValidParentheses_Approach2.java`](./Solution0032_LongestValidParentheses_Approach2.java)

#### 📝 Explanation

**Intuition**

To find the longest valid parentheses substring, we need to efficiently identify matching pairs of parentheses. There are several approaches to solve this, but two prominent ones are:
1. **Using a Stack**: Track unmatched opening and closing parentheses using indices.
2. **Dynamic Programming**: Use a DP array to record the length of valid substrings ending at each position.

---

**Approach 1: Stack-Based Solution**

**Idea**

- Use a stack to keep track of indices of unmatched parentheses.
- When encountering `')'`, check if the stack has an unmatched `'('`. If so, calculate the length of the valid substring.

**Algorithm**

1. Initialize a stack and push `-1` as a base index.
2. Traverse the string:
   - If `'('`, push its index onto the stack.
   - If `')'`:
     - Pop from the stack.
     - If the stack is not empty, calculate the length of the valid substring (`i - stack[-1]`).
     - If empty, push the current index.
3. Return the maximum length.

---

**C++**

**Java**

**Python**

---

**Approach 2: Dynamic Programming**

**Idea**

- Use a DP array where `dp[i]` stores the length of the longest valid parentheses substring ending at `i`.
- Update the DP array based on matching parentheses.

**Algorithm**

1. Initialize `dp` array with zeros.
2. Traverse the string:
   - If `s[i] == ')'` and `s[i-1] == '('`, update `dp[i] = dp[i-2] + 2`.
   - If `s[i] == ')'` and `s[i-1] == ')'`, check for a matching `(` at `i - dp[i-1] - 1` and update.
3. Return the maximum in `dp`.

---

**C++**

**Java**

**Python**

---

**Complexity Analysis**

**Stack-Based Solution**

- **Time Complexity**: O(n) — Each character is pushed and popped from the stack once.
- **Space Complexity**: O(n) — The stack holds indices.

**Dynamic Programming Solution**

- **Time Complexity**: O(n) — Single pass through the string.
- **Space Complexity**: O(n) — DP array of size n.
---

_Explanation source: [original post](https://leetcode.com/problems/longest-valid-parentheses/solutions/6116188/)_

```java
import java.util.*;

import java.util.Stack;

public class Solution0032_LongestValidParentheses_Approach2 {
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);  // Base index
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }
        return maxLength;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0032_LongestValidParentheses_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0032_longest_valid_parentheses/java/Solution0032_LongestValidParentheses_Approach1Test.java)
- [`Solution0032_LongestValidParentheses_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0032_longest_valid_parentheses/java/Solution0032_LongestValidParentheses_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
