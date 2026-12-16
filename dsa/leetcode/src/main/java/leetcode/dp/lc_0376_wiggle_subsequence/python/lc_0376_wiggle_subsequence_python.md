[← Back to Dynamic Programming](../../README.md)

# 🧩 #376 — Wiggle Subsequence (Python)

## 📖 Problem Statement

A **wiggle sequence** is a sequence where the differences between successive numbers strictly alternate between positive and negative. The first difference (if one exists) may be either positive or negative. A sequence with one element and a sequence with two non-equal elements are trivially wiggle sequences.

  * For example, `[1, 7, 4, 9, 2, 5]` is a **wiggle sequence** because the differences `(6, -3, 5, -7, 3)` alternate between positive and negative.
  * In contrast, `[1, 4, 7, 2, 5]` and `[1, 7, 4, 5, 5]` are not wiggle sequences. The first is not because its first two differences are positive, and the second is not because its last difference is zero.



A **subsequence** is obtained by deleting some elements (possibly zero) from the original sequence, leaving the remaining elements in their original order.

Given an integer array `nums`, return _the length of the longest**wiggle subsequence** of _`nums`.

**Example 1:**
    
    
    **Input:** nums = [1,7,4,9,2,5]
    **Output:** 6
    **Explanation:** The entire sequence is a wiggle sequence with differences (6, -3, 5, -7, 3).
    

**Example 2:**
    
    
    **Input:** nums = [1,17,5,10,13,15,10,5,16,8]
    **Output:** 7
    **Explanation:** There are several subsequences that achieve this length.
    One is [1, 17, 10, 13, 10, 16, 8] with differences (16, -7, 3, -3, 6, -8).
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,5,6,7,8,9]
    **Output:** 2
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] <= 1000`



**Follow up:** Could you solve this in `O(n)` time?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0376_WiggleSubsequence_Approach1_test.py`](../../../../../../test/python/dp/lc_0376_wiggle_subsequence/Solution0376_WiggleSubsequence_Approach1_test.py) · [`Solution0376_WiggleSubsequence_Approach2_test.py`](../../../../../../test/python/dp/lc_0376_wiggle_subsequence/Solution0376_WiggleSubsequence_Approach2_test.py)

### 🐍 Python 1: Python3 | Greedy | Dynamic programming 🔥🔥 — [`Solution0376_WiggleSubsequence_Approach1.py`](./Solution0376_WiggleSubsequence_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I used greedy algorithm to solve this problem

We create two counters, `up_sequence` and `down_sequence`. `up_sequence` means from the first the current number is greater than the next number, and when these numbers are met, we simply add up to down. This helps maintain the interweaving values. The same logic is applied to `down_sequence`, down just means the current value is less than the next value, so then we add 1 to `up_sequence`.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**PLEASE UPVOTE IF YOU FIND THIS HELPFUL**

_Explanation source: [original post](https://leetcode.com/problems/wiggle-subsequence/solutions/7386291/)_

```python
class Solution0376_WiggleSubsequence_Approach1:
    def wiggleMaxLength(self, nums: List[int]) -> int:
        n = len(nums)
        up_sequence = 0
        down_sequence = 0
        for i in range(n-1):
            if nums[i] > nums[i+1]: 
                up_sequence = down_sequence + 1
            elif nums[i] < nums[i+1]:
                down_sequence = up_sequence + 1
        return 1 + max(up_sequence, down_sequence)
```

### 🐍 Python 2: Python 🔥 || 3D Dynamic Programming 🧠 || Wiggle Subsequence 🚀 || Beginner Friendly ⛳️ — [`Solution0376_WiggleSubsequence_Approach2.py`](./Solution0376_WiggleSubsequence_Approach2.py)

#### 📝 Explanation

**Intuition**

A "wiggle" sequence is one where the differences between successive numbers strictly alternate between positive and negative. To solve this, we need to keep track of our decisions at each step:

1.  **Which number are we looking at?** (Index)
2.  **What was the last number we picked?** (To compare for the next wiggle)
3.  **What was the direction of the last wiggle?** (Did we just go up or down?)

If the current number creates a wiggle in the **opposite** direction of the last one, we can choose to "take" it. If not, we can "skip" it. By exploring both paths and using memoization, we find the longest possible sequence.

**Approach**

1.  **State Definition:** We use a recursive function `solve(idx, prev, prev_sign)`:
      * `idx`: Current position in `nums`.
      * `prev`: Index of the last element included in the subsequence.
      * `prev_sign`: The nature of the last difference ($0$ for none/start, $1$ for positive $+$, $2$ for negative $-$).
2.  **Recursive Choices:**
      * **Skip:** Move to `idx + 1` without picking the current number.
      * **Take:**
          * If it's the first number (`prev == -1`), pick it and move on.
          * If the current difference is negative (`< 0`) and the last wasn't negative, pick it and set `prev_sign` to $2$.
          * If the current difference is positive (`> 0`) and the last wasn't positive, pick it and set `prev_sign` to $1$.
3.  **Memoization:** We use a 3D array `memo[idx][prev][prev_sign]` to store results of these states, significantly speeding up the process.
4.  **Base Case:** When we reach the end of the array (`idx == n`), we return $0$.

**Complexity**

  - Time complexity: $$O(n^2)$$
    *There are $n \times n \times 3$ states in our DP table, and each state is calculated once.*
  - Space complexity: $$O(n^2)$$
    *We store a 3D memoization table of size roughly $n \times n \times 3$.*

_Explanation source: [original post](https://leetcode.com/problems/wiggle-subsequence/solutions/7991430/)_

```python
class Solution0376_WiggleSubsequence_Approach2:
    def wiggleMaxLength(self, nums: List[int]) -> int:
        n = len(nums)
        # 3D Memoization table: [idx][prev_index][sign]
        # signs: 0 = start, 1 = positive difference, 2 = negative difference
        memo = [[[-1 for _ in range(3)] for _ in range(n + 1)] for _ in range(n + 1)]

        def solve(idx, prev, prev_sign):
            # Base case: end of array
            if idx == n:
                return 0

            # Use prev + 1 to handle the initial -1 index safely
            if memo[idx][prev + 1][prev_sign] != -1:
                return memo[idx][prev + 1][prev_sign]

            take = 0
            # Option 1: Take the current number
            if prev == -1:
                # First element in subsequence
                take = 1 + solve(idx + 1, idx, 0)
            else:
                diff = nums[idx] - nums[prev]
                # If difference is negative and previous wiggle wasn't negative
                if diff < 0 and prev_sign != 2:
                    take = 1 + solve(idx + 1, idx, 2)
                # If difference is positive and previous wiggle wasn't positive
                elif diff > 0 and prev_sign != 1:
                    take = 1 + solve(idx + 1, idx, 1)

            # Option 2: Skip the current number
            skip = solve(idx + 1, prev, prev_sign)

            # Store the max result in memo
            ans = max(take, skip)
            memo[idx][prev + 1][prev_sign] = ans

            return ans

        # Start recursion from index 0, with no previous element and no sign
        return solve(0, -1, 0)
```
