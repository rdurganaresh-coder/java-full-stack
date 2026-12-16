[← Back to Dynamic Programming](../../README.md)

# 🧩 #2318 — Number of Distinct Roll Sequences (Python)

## 📖 Problem Statement

You are given an integer `n`. You roll a fair 6-sided dice `n` times. Determine the total number of **distinct** sequences of rolls possible such that the following conditions are satisfied:

  1. The **greatest common divisor** of any **adjacent** values in the sequence is equal to `1`.
  2. There is **at least** a gap of `2` rolls between **equal** valued rolls. More formally, if the value of the `i^th` roll is **equal** to the value of the `j^th` roll, then `abs(i - j) > 2`.



Return _the**total number** of distinct sequences possible_. Since the answer may be very large, return it **modulo** `10^9 + 7`.

Two sequences are considered distinct if at least one element is different.

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** 184
    **Explanation:** Some of the possible sequences are (1, 2, 3, 4), (6, 1, 2, 3), (1, 2, 3, 1), etc.
    Some invalid sequences are (1, 2, 1, 3), (1, 2, 3, 6).
    (1, 2, 1, 3) is invalid since the first and third roll have an equal value and abs(1 - 3) = 2 (i and j are 1-indexed).
    (1, 2, 3, 6) is invalid since the greatest common divisor of 3 and 6 = 3.
    There are a total of 184 distinct sequences possible, so we return 184.

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 22
    **Explanation:** Some of the possible sequences are (1, 2), (2, 1), (3, 2).
    Some invalid sequences are (3, 6), (2, 4) since the greatest common divisor is not equal to 1.
    There are a total of 22 distinct sequences possible, so we return 22.
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2318_NumberOfDistinctRollSequences_Approach1_test.py`](../../../../../../test/python/dp/lc_2318_number_of_distinct_roll_sequences/Solution2318_NumberOfDistinctRollSequences_Approach1_test.py) · [`Solution2318_NumberOfDistinctRollSequences_Approach2_test.py`](../../../../../../test/python/dp/lc_2318_number_of_distinct_roll_sequences/Solution2318_NumberOfDistinctRollSequences_Approach2_test.py)

### 🐍 Python 1: Number of Distinct Roll Sequences — DP & State Transition Optimization for Sequence Counting. — [`Solution2318_NumberOfDistinctRollSequences_Approach1.py`](./Solution2318_NumberOfDistinctRollSequences_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-distinct-roll-sequences/solutions/8175877/)_

```python
class Solution2318_NumberOfDistinctRollSequences_Approach1:
    def __init__(self):
        # GCD graph (undirected). Shows which nodes can be visited starting from a particular node
        self.adj = {
            1: [2, 3, 4, 5, 6],
            2: [1, 3, 5],
            3: [1, 2, 4, 5],
            4: [1, 3, 5],
            5: [1, 2, 3, 4, 6],
            6: [1, 5]
        }
        self.MOD = 10**9 + 7
        self.dp = None

    def distinctSequences(self, n: int) -> int:
        # Initialize the DP table: 7 x 7 x (n + 1), filled with -1
        self.dp = [[[-1 for _ in range(n + 1)] for _ in range(7)] for _ in range(7)]
        ans = 0

        # Start sequences with each dice face
        for i in range(1, 7):
            ans = (ans + self.count(i, 0, n)) % self.MOD

        return ans

    def count(self, curr: int, prev: int, n: int) -> int:
        if n == 1:
            return 1  # Base case: only one roll left

        # If already calculated, return stored result
        if self.dp[curr][prev][n] != -1:
            return self.dp[curr][prev][n]

        ans = 0
        for next_roll in self.adj[curr]:
            if next_roll == prev:  # Skip if it violates the "gap of 2 rolls" rule
                continue
            ans = (ans + self.count(next_roll, curr, n - 1)) % self.MOD

        self.dp[curr][prev][n] = ans  # Store the result in DP table
        return ans
```

### 🐍 Python 2: Rust/Python/Go linear solution. Remember last two digits. — [`Solution2318_NumberOfDistinctRollSequences_Approach2.py`](./Solution2318_NumberOfDistinctRollSequences_Approach2.py)

#### 📝 Explanation

**Intuition**

You can easily describe the first condition. Just precompute the what numbers can you go from the current number. I store them in a mapping with offset -1. So number `n` will be `n - 1`.

Now lets look at a roll $v_1, v_2, v_3, .. v_{k - 1}, v_{k}$. We see that we do not care about most of the values in the roll and care only about last 2. So we do not need to remember them, and have only $v_{k - 1}, v_{k}$.

I store this information in 1d array. It will have 6 * 6 = 36 positions where position `i` means that the tuple is `(i // 6, i % 6)`. And value is how many rolls end with this tuple. In reality not all of them will be set (only 22), but this allows to be way faster than having dictionaries.

Now each next roll you iterate over values, find prev, curr:

Then try all values and check that they are not same as curr/prev

**Complexity**

Let $n$ be the number of times we roll, and $k$ is from k-sided die. Here `k = 6`

- Time complexity: $O(n \cdot k ^ 3) = O(n)$
- Space complexity: $O(k ^ 2) = O(1)$

_Explanation source: [original post](https://leetcode.com/problems/number-of-distinct-roll-sequences/solutions/6909918/)_

```python
class Solution2318_NumberOfDistinctRollSequences_Approach2:
  def distinctSequences(self, n: int) -> int:
    if n == 1:
      return 6

    mapping = [  # -1 offset
      [1, 2, 3, 4, 5],
      [0, 2, 4],
      [0, 1, 3, 4],
      [0, 2, 4],
      [0, 1, 2, 3, 5],
      [0, 4]
    ]

    dp, MOD = [0] * 35, 10 ** 9 + 7
    for curr in range(6):
      for nxt in mapping[curr]:
        dp[curr * 6 + nxt] = 1

    for _ in range(n - 2):
      dp_ = [0] * 35
      for i, v in enumerate(dp):
        prev, curr = i // 6, i % 6
        for nxt in mapping[curr]:
          if prev != nxt and curr != nxt:
            dp_[curr * 6 + nxt] = (dp_[curr * 6 + nxt] + v) % MOD

      dp = dp_

    return sum(dp) % MOD
```
