[← Back to Dynamic Programming](../../README.md)

# 🧩 #32 — Longest Valid Parentheses (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0032_LongestValidParentheses_Approach1_test.py`](../../../../../../test/python/dp/lc_0032_longest_valid_parentheses/Solution0032_LongestValidParentheses_Approach1_test.py) · [`Solution0032_LongestValidParentheses_Approach2_test.py`](../../../../../../test/python/dp/lc_0032_longest_valid_parentheses/Solution0032_LongestValidParentheses_Approach2_test.py)

### 🐍 Python 1: Stack Solution - Video Explanation — [`Solution0032_LongestValidParentheses_Approach1.py`](./Solution0032_LongestValidParentheses_Approach1.py)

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

```python
class Solution0032_LongestValidParentheses_Approach1:
    def longestValidParentheses(self, s: str) -> int:
        stack = [-1]
        max_len = 0

        for i in range(len(s)):
            if s[i] == "(":
                stack.append(i)
            else:
                stack.pop()
                if len(stack) == 0:
                    stack.append(i)
                else:
                    max_len = max(max_len, i - stack[-1])

        return max_len
```

### 🐍 Python 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0032_LongestValidParentheses_Approach2.py`](./Solution0032_LongestValidParentheses_Approach2.py)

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

```python
class Solution0032_LongestValidParentheses_Approach2:
    def longestValidParentheses(self, s: str) -> int:
        stack = [-1]  # Base index
        max_length = 0

        for i, char in enumerate(s):
            if char == '(':
                stack.append(i)
            else:
                stack.pop()
                if not stack:
                    stack.append(i)
                else:
                    max_length = max(max_length, i - stack[-1])

        return max_length
```
