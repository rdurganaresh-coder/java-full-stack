[← Back to Dynamic Programming](../../README.md)

# 🧩 #873 — Length of Longest Fibonacci Subsequence (Python)

## 📖 Problem Statement

A sequence `x_1, x_2, ..., x_n` is _Fibonacci-like_ if:

  * `n >= 3`
  * `x_i + x_i+1 == x_i+2` for all `i + 2 <= n`



Given a **strictly increasing** array `arr` of positive integers forming a sequence, return _the**length** of the longest Fibonacci-like subsequence of_ `arr`. If one does not exist, return `0`.

A **subsequence** is derived from another sequence `arr` by deleting any number of elements (including none) from `arr`, without changing the order of the remaining elements. For example, `[3, 5, 8]` is a subsequence of `[3, 4, 5, 6, 7, 8]`.

**Example 1:**
    
    
    **Input:** arr = [1,2,3,4,5,6,7,8]
    **Output:** 5
    **Explanation:** The longest subsequence that is fibonacci-like: [1,2,3,5,8].

**Example 2:**
    
    
    **Input:** arr = [1,3,7,11,12,14,18]
    **Output:** 3
    **Explanation** :**** The longest subsequence that is fibonacci-like: [1,11,12], [3,11,14] or [7,11,18].

**Constraints:**

  * `3 <= arr.length <= 1000`
  * `1 <= arr[i] < arr[i + 1] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0873_LengthOfLongestFibonacciSubsequence_Approach1_test.py`](../../../../../../test/python/dp/lc_0873_length_of_longest_fibonacci_subsequence/Solution0873_LengthOfLongestFibonacciSubsequence_Approach1_test.py) · [`Solution0873_LengthOfLongestFibonacciSubsequence_Approach2_test.py`](../../../../../../test/python/dp/lc_0873_length_of_longest_fibonacci_subsequence/Solution0873_LengthOfLongestFibonacciSubsequence_Approach2_test.py) · [`Solution0873_LengthOfLongestFibonacciSubsequence_Approach3_test.py`](../../../../../../test/python/dp/lc_0873_length_of_longest_fibonacci_subsequence/Solution0873_LengthOfLongestFibonacciSubsequence_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0873_LengthOfLongestFibonacciSubsequence_Approach1.py`](./Solution0873_LengthOfLongestFibonacciSubsequence_Approach1.py)

```python
class Solution0873_LengthOfLongestFibonacciSubsequence_Approach1:
    def lenLongestFibSubseq(self, arr: list[int]) -> int:
        # Store array elements in set for O(1) lookup
        num_set = set(arr)
        max_len = 0
        n = len(arr)

        # Try all possible first two numbers of sequence
        for start in range(n):
            for next in range(start + 1, n):
                # Start with first two numbers
                prev = arr[next]
                curr = arr[start] + arr[next]
                curr_len = 2

                # Keep finding next Fibonacci number
                while curr in num_set:
                    prev, curr = curr, curr + prev
                    curr_len += 1
                    max_len = max(max_len, curr_len)

        return max_len
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0873_LengthOfLongestFibonacciSubsequence_Approach2.py`](./Solution0873_LengthOfLongestFibonacciSubsequence_Approach2.py)

```python
class Solution0873_LengthOfLongestFibonacciSubsequence_Approach2:
    def lenLongestFibSubseq(self, arr: list[int]) -> int:
        n = len(arr)
        max_len = 0
        # dp[prev][curr] stores length of Fibonacci sequence ending at indexes prev,curr
        dp = [[0] * n for _ in range(n)]

        # Map each value to its index for O(1) lookup
        val_to_idx = {num: idx for idx, num in enumerate(arr)}

        # Fill dp array
        for curr in range(n):
            for prev in range(curr):
                # Find if there exists a previous number to form Fibonacci sequence
                diff = arr[curr] - arr[prev]
                prev_idx = val_to_idx.get(diff, -1)

                # Update dp if valid Fibonacci sequence possible
                # diff < arr[prev] ensures strictly increasing sequence
                dp[prev][curr] = (
                    dp[prev_idx][prev] + 1
                    if diff < arr[prev] and prev_idx >= 0
                    else 2
                )
                max_len = max(max_len, dp[prev][curr])

        # Return 0 if no sequence of length > 2 found
        return max_len if max_len > 2 else 0
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0873_LengthOfLongestFibonacciSubsequence_Approach3.py`](./Solution0873_LengthOfLongestFibonacciSubsequence_Approach3.py)

```python
class Solution0873_LengthOfLongestFibonacciSubsequence_Approach3:
    def lenLongestFibSubseq(self, arr: list[int]) -> int:
        n = len(arr)
        # dp[prev][curr] stores length of Fibonacci sequence ending at indexes prev,curr
        dp = [[0] * n for _ in range(n)]
        max_len = 0

        # Find all possible pairs that sum to arr[curr]
        for curr in range(2, n):
            # Use two pointers to find pairs that sum to arr[curr]
            start = 0
            end = curr - 1

            while start < end:
                pair_sum = arr[start] + arr[end]

                if pair_sum > arr[curr]:
                    end -= 1
                elif pair_sum < arr[curr]:
                    start += 1
                else:
                    # Found a valid pair, update dp
                    dp[end][curr] = dp[start][end] + 1
                    max_len = max(dp[end][curr], max_len)
                    end -= 1
                    start += 1

        # Add 2 to include first two numbers, or return 0 if no sequence found
        return max_len + 2 if max_len else 0
```
