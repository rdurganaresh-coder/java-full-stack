[← Back to Stacks & Queues](../../README.md)

# 🧩 #1963 — Minimum Number of Swaps to Make the String Balanced (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `s` of **even** length `n`. The string consists of **exactly** `n / 2` opening brackets `'['` and `n / 2` closing brackets `']'`.

A string is called **balanced** if and only if:

  * It is the empty string, or
  * It can be written as `AB`, where both `A` and `B` are **balanced** strings, or
  * It can be written as `[C]`, where `C` is a **balanced** string.



You may swap the brackets at **any** two indices **any** number of times.

Return _the**minimum** number of swaps to make _`s` _**balanced**_.

**Example 1:**
    
    
    **Input:** s = "][]["
    **Output:** 1
    **Explanation:** You can make the string balanced by swapping index 0 with index 3.
    The resulting string is "[[]]".
    

**Example 2:**
    
    
    **Input:** s = "]]][[["
    **Output:** 2
    **Explanation:** You can do the following to make the string balanced:
    - Swap index 0 with index 4. s = "[]][][".
    - Swap index 1 with index 5. s = "[[][]]".
    The resulting string is "[[][]]".
    

**Example 3:**
    
    
    **Input:** s = "[]"
    **Output:** 0
    **Explanation:** The string is already balanced.
    

**Constraints:**

  * `n == s.length`
  * `2 <= n <= 10^6`
  * `n` is even.
  * `s[i]` is either `'[' `or `']'`.
  * The number of opening brackets `'['` equals `n / 2`, and the number of closing brackets `']'` equals `n / 2`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1963_minimum_number_of_swaps_to_make_the_string_balanced/Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1_test.py) · [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1963_minimum_number_of_swaps_to_make_the_string_balanced/Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2_test.py) · [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_1963_minimum_number_of_swaps_to_make_the_string_balanced/Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1.py`](./Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1.py)

```python
class Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1:
    def minSwaps(self, s: str) -> int:
        stack = deque()
        unbalanced = 0
        for ch in s:
            # If an opening bracket is encountered, push it in the deque.
            if ch == "[":
                stack.append(ch)
            else:
                # If the deque is not empty, pop it.
                if stack:
                    stack.pop()
                # Otherwise increase the count of unbalanced brackets.
                else:
                    unbalanced += 1
        return (unbalanced + 1) // 2
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2.py`](./Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2.py)

```python
class Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2:
    def minSwaps(self, s: str) -> int:
        stack_size = 0
        for ch in s:
            # If character is opening bracket, increment the stack size.
            if ch == "[":
                stack_size += 1
            else:
                # If the character is closing bracket, and we have an opening bracket, decrease
                # the stack size.
                if stack_size > 0:
                    stack_size -= 1
        return (stack_size + 1) // 2
```

### 🐍 Python 3: NeetCode Python — [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3.py`](./Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3.py)

```python
class Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3:
    def minSwaps(self, s: str) -> int:
        extraClose, maxClose = 0, 0

        for c in s:
            if c == "[":
                extraClose -= 1
            else:
                extraClose += 1

            maxClose = max(maxClose, extraClose)

        return (maxClose + 1) // 2  # Or math.ceil(maxClose / 2)
```
