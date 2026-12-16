[← Back to Dynamic Programming](../../README.md)

# 🧩 #650 — 2 Keys Keyboard (Python)

## 📖 Problem Statement

There is only one character `'A'` on the screen of a notepad. You can perform one of two operations on this notepad for each step:

  * Copy All: You can copy all the characters present on the screen (a partial copy is not allowed).
  * Paste: You can paste the characters which are copied last time.



Given an integer `n`, return _the minimum number of operations to get the character_ `'A'` _exactly_ `n` _times on the screen_.

**Example 1:**
    
    
    **Input:** n = 3
    **Output:** 3
    **Explanation:** Initially, we have one character 'A'.
    In step 1, we use Copy All operation.
    In step 2, we use Paste operation to get 'AA'.
    In step 3, we use Paste operation to get 'AAA'.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 0
    

**Constraints:**

  * `1 <= n <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0650_Problem2KeysKeyboard_Approach1_test.py`](../../../../../../test/python/dp/lc_0650_2_keys_keyboard/Solution0650_Problem2KeysKeyboard_Approach1_test.py) · [`Solution0650_Problem2KeysKeyboard_Approach2_test.py`](../../../../../../test/python/dp/lc_0650_2_keys_keyboard/Solution0650_Problem2KeysKeyboard_Approach2_test.py) · [`Solution0650_Problem2KeysKeyboard_Approach3_test.py`](../../../../../../test/python/dp/lc_0650_2_keys_keyboard/Solution0650_Problem2KeysKeyboard_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0650_Problem2KeysKeyboard_Approach1.py`](./Solution0650_Problem2KeysKeyboard_Approach1.py)

```python
class Solution0650_Problem2KeysKeyboard_Approach1:

    def __init__(self):
        self.n = 0

    def _min_steps_helper(self, curr_len, paste_len):
        # base case: reached n A's, don't need more operations
        if curr_len == self.n:
            return 0
        # base case: exceeded n `A`s, not a valid sequence, so
        # return max value
        if curr_len > self.n:
            return 1000

        # copy all + paste
        opt1 = 2 + self._min_steps_helper(curr_len * 2, curr_len)
        # paste
        opt2 = 1 + self._min_steps_helper(curr_len + paste_len, paste_len)

        return min(opt1, opt2)

    def minSteps(self, n: int) -> int:
        if n == 1:
            return 0
        self.n = n
        # first step is always a Copy All operation
        return 1 + self._min_steps_helper(1, 1)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0650_Problem2KeysKeyboard_Approach2.py`](./Solution0650_Problem2KeysKeyboard_Approach2.py)

```python
class Solution0650_Problem2KeysKeyboard_Approach2:
    def minSteps(self, n: int) -> int:
        if n == 1:
            return 0
        self.n = n

        self.memo = [[0] * (n // 2 + 1) for _ in range(n + 1)]
        return 1 + self._min_steps_helper(1, 1)

    def _min_steps_helper(self, curr_len: int, paste_len: int) -> int:
        if curr_len == self.n:
            return 0
        if curr_len > self.n:
            return 1000

        # return result if it has been calculated already
        if self.memo[curr_len][paste_len] != 0:
            return self.memo[curr_len][paste_len]

        opt1 = 1 + self._min_steps_helper(curr_len + paste_len, paste_len)
        opt2 = 2 + self._min_steps_helper(curr_len * 2, curr_len)
        self.memo[curr_len][paste_len] = min(opt1, opt2)
        return self.memo[curr_len][paste_len]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0650_Problem2KeysKeyboard_Approach3.py`](./Solution0650_Problem2KeysKeyboard_Approach3.py)

```python
class Solution0650_Problem2KeysKeyboard_Approach3:
    def minSteps(self, n: int) -> int:
        dp = [1000] * (n + 1)

        # Base case
        dp[1] = 0
        for i in range(2, n + 1):
            for j in range(1, i // 2 + 1):
                # Copy All and Paste (i-j) / j times
                # for all valid j's
                if i % j == 0:
                    dp[i] = min(dp[i], dp[j] + i // j)

        return dp[n]
```
