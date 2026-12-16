[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2938 — Separate Black and White Balls (Python)

## 📖 Problem Statement

There are `n` balls on a table, each ball has a color black or white.

You are given a **0-indexed** binary string `s` of length `n`, where `1` and `0` represent black and white balls, respectively.

In each step, you can choose two adjacent balls and swap them.

Return _the**minimum** number of steps to group all the black balls to the right and all the white balls to the left_.

**Example 1:**
    
    
    **Input:** s = "101"
    **Output:** 1
    **Explanation:** We can group all the black balls to the right in the following way:
    - Swap s[0] and s[1], s = "011".
    Initially, 1s are not grouped together, requiring at least 1 step to group them to the right.

**Example 2:**
    
    
    **Input:** s = "100"
    **Output:** 2
    **Explanation:** We can group all the black balls to the right in the following way:
    - Swap s[0] and s[1], s = "010".
    - Swap s[1] and s[2], s = "001".
    It can be proven that the minimum number of steps needed is 2.
    

**Example 3:**
    
    
    **Input:** s = "0111"
    **Output:** 0
    **Explanation:** All the black balls are already grouped to the right.
    

**Constraints:**

  * `1 <= n == s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2938_SeparateBlackAndWhiteBalls_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2938_separate_black_and_white_balls/Solution2938_SeparateBlackAndWhiteBalls_Approach1_test.py) · [`Solution2938_SeparateBlackAndWhiteBalls_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2938_separate_black_and_white_balls/Solution2938_SeparateBlackAndWhiteBalls_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2938_SeparateBlackAndWhiteBalls_Approach1.py`](./Solution2938_SeparateBlackAndWhiteBalls_Approach1.py)

```python
class Solution2938_SeparateBlackAndWhiteBalls_Approach1:
    def minimumSteps(self, s: str) -> int:
        white_position = 0
        total_swaps = 0

        # Iterate through each ball in the string
        for current_pos, char in enumerate(s):
            if char == "0":
                # Calculate the number of swaps needed
                total_swaps += current_pos - white_position

                # Move the next available position for a white ball one step to the right
                white_position += 1

        return total_swaps
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2938_SeparateBlackAndWhiteBalls_Approach2.py`](./Solution2938_SeparateBlackAndWhiteBalls_Approach2.py)

```python
class Solution2938_SeparateBlackAndWhiteBalls_Approach2:
    def minimumSteps(self, s: str) -> int:
        total_swaps = 0
        black_ball_count = 0

        # Iterate through each ball in the string
        for char in s:
            if char == "0":
                total_swaps += black_ball_count
            else:
                black_ball_count += 1

        return total_swaps
```
