[← Back to Stacks & Queues](../../README.md)

# 🧩 #1021 — Remove Outermost Parentheses (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1021_RemoveOutermostParentheses_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1021_remove_outermost_parentheses/Solution1021_RemoveOutermostParentheses_Approach1_test.py) · [`Solution1021_RemoveOutermostParentheses_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1021_remove_outermost_parentheses/Solution1021_RemoveOutermostParentheses_Approach2_test.py) · [`Solution1021_RemoveOutermostParentheses_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_1021_remove_outermost_parentheses/Solution1021_RemoveOutermostParentheses_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1021_RemoveOutermostParentheses_Approach1.py`](./Solution1021_RemoveOutermostParentheses_Approach1.py)

```python
class Solution1021_RemoveOutermostParentheses_Approach1:
    def removeOuterParentheses(self, s: str) -> str:
        res, stack = [], []
        for c in s:
            if c == ")":
                stack.pop()
            if stack:
                res.append(c)
            if c == "(":
                stack.append(c)
        return "".join(res)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1021_RemoveOutermostParentheses_Approach2.py`](./Solution1021_RemoveOutermostParentheses_Approach2.py)

```python
class Solution1021_RemoveOutermostParentheses_Approach2:
    def removeOuterParentheses(self, s: str) -> str:
        res, level = [], 0
        for c in s:
            if c == ")":
                level -= 1
            if level > 0:
                res.append(c)
            if c == "(":
                level += 1
        return "".join(res)
```

### 🐍 Python 3:  [Beats 100%🔥] | Without Stack🚀 | Java, Python, C++, JavaScript — [`Solution1021_RemoveOutermostParentheses_Approach3.py`](./Solution1021_RemoveOutermostParentheses_Approach3.py)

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

```python
class Solution1021_RemoveOutermostParentheses_Approach3:
    def removeOuterParentheses(self, s: str) -> str:
        res = []
        balance = 0
        start = 0

        for i, ch in enumerate(s):
            if ch == '(':
                balance += 1
            else:
                balance -= 1
            if balance == 0:
                res.append(s[start + 1:i])
                start = i + 1
        return ''.join(res)
```
