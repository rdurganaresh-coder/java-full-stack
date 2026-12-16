[← Back to Stacks & Queues](../../README.md)

# 🧩 #1190 — Reverse Substrings Between Each Pair of Parentheses (Python)

## 📖 Problem Statement

You are given a string `s` that consists of lower case English letters and brackets.

Reverse the strings in each pair of matching parentheses, starting from the innermost one.

Your result should **not** contain any brackets.

**Example 1:**
    
    
    **Input:** s = "(abcd)"
    **Output:** "dcba"
    

**Example 2:**
    
    
    **Input:** s = "(u(love)i)"
    **Output:** "iloveu"
    **Explanation:** The substring "love" is reversed first, then the whole string is reversed.
    

**Example 3:**
    
    
    **Input:** s = "(ed(et(oc))el)"
    **Output:** "leetcode"
    **Explanation:** First, we reverse the substring "oc", then "etco", and finally, the whole string.
    

**Constraints:**

  * `1 <= s.length <= 2000`
  * `s` only contains lower case English characters and parentheses.
  * It is guaranteed that all parentheses are balanced.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1190_reverse_substrings_between_each_pair_of_parentheses/Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1_test.py) · [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1190_reverse_substrings_between_each_pair_of_parentheses/Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2_test.py) · [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_1190_reverse_substrings_between_each_pair_of_parentheses/Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1.py`](./Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1.py)

```python
class Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1:
    def reverseParentheses(self, s: str) -> str:
        open_parentheses_indices = deque()
        result = []

        for current_char in s:
            if current_char == "(":
                # Store the current length as the start index
                # for future reversal
                open_parentheses_indices.append(len(result))
            elif current_char == ")":
                start = open_parentheses_indices.pop()
                # Reverse the substring between the matching parentheses
                result[start:] = result[start:][::-1]
            else:
                # Append non-parenthesis characters to the processed list
                result.append(current_char)
        return "".join(result)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2.py`](./Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2.py)

```python
class Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2:
    def reverseParentheses(self, s: str) -> str:
        n = len(s)
        open_parentheses_indices = []
        pair = [0] * n

        # First pass: Pair up parentheses
        for i in range(n):
            if s[i] == "(":
                open_parentheses_indices.append(i)
            if s[i] == ")":
                j = open_parentheses_indices.pop()
                pair[i] = j
                pair[j] = i

        # Second pass: Build the result string
        result = []
        curr_index = 0
        direction = 1

        while curr_index < n:
            if s[curr_index] == "(" or s[curr_index] == ")":
                curr_index = pair[curr_index]
                direction = -direction
            else:
                result.append(s[curr_index])
            curr_index += direction

        return "".join(result)
```

### 🐍 Python 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3.py`](./Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3.py)

#### 📝 Explanation

---

**Approach**

1. First, I use a stack to find the matching position of every pair of parentheses.

2. When I find `(`, I store its index in the stack.

3. When I find `)`, I take the last opening parenthesis from the stack and store both indexes as a pair.

4. Now I start from the beginning of the string and move forward.

5. If I find a normal character, I add it to the answer.

6. If I find a parenthesis, I jump to its matching parenthesis and change the direction.

7. So, every time I enter a pair of parentheses, the direction changes. This lets me read the characters in reverse without actually reversing the substring.

8. I keep doing this until the index goes outside the string.

9. Finally, I return the characters collected in the result.

---

_Explanation source: [original post](https://leetcode.com/problems/reverse-substrings-between-each-pair-of-parentheses/solutions/8542095/)_

```python
class Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3:
    def reverseParentheses(self, s: str) -> str:
        n = len(s)
        pair = [0] * n
        st = []
        for i in range(n):
            if s[i] == '(':
                st.append(i)
            elif s[i] == ')':
                j = st.pop()
                pair[i] = j
                pair[j] = i
        res = []
        i, dir = 0, 1
        while 0 <= i < n:
            if s[i] in '()':
                i = pair[i]
                dir = -dir
            else:
                res.append(s[i])
            i += dir
        return ''.join(res)
```
