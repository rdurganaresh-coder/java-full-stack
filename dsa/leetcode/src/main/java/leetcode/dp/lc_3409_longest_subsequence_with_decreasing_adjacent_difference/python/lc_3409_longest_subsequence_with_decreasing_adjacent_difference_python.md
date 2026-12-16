[← Back to Dynamic Programming](../../README.md)

# 🧩 #3409 — Longest Subsequence With Decreasing Adjacent Difference (Python)

## 📖 Problem Statement

You are given an array of integers `nums`.

Your task is to find the length of the **longest** subsequence `seq` of `nums`, such that the **absolute differences** between _consecutive_ elements form a **non-increasing sequence** of integers. In other words, for a subsequence `seq_0`, `seq_1`, `seq_2`, ..., `seq_m` of `nums`, `|seq_1 - seq_0| >= |seq_2 - seq_1| >= ... >= |seq_m - seq_m - 1|`.

Return the length of such a subsequence.

**Example 1:**

**Input:** nums = [16,6,3]

**Output:** 3

**Explanation:**

The longest subsequence is `[16, 6, 3]` with the absolute adjacent differences `[10, 3]`.

**Example 2:**

**Input:** nums = [6,5,3,4,2,1]

**Output:** 4

**Explanation:**

The longest subsequence is `[6, 4, 2, 1]` with the absolute adjacent differences `[2, 2, 1]`.

**Example 3:**

**Input:** nums = [10,20,10,19,10,20]

**Output:** 5

**Explanation:**

The longest subsequence is `[10, 20, 10, 19, 10]` with the absolute adjacent differences `[10, 10, 9, 9]`.

**Constraints:**

  * `2 <= nums.length <= 10^4`
  * `1 <= nums[i] <= 300`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1_test.py`](../../../../../../test/python/dp/lc_3409_longest_subsequence_with_decreasing_adjacent_difference/Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1_test.py) · [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2_test.py`](../../../../../../test/python/dp/lc_3409_longest_subsequence_with_decreasing_adjacent_difference/Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2_test.py) · [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3_test.py`](../../../../../../test/python/dp/lc_3409_longest_subsequence_with_decreasing_adjacent_difference/Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3_test.py)

### 🐍 Python 1: (Beats 100% runtime)Python Solution. Concise and easily understandable. — [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1.py`](./Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1.py)

#### 📝 Explanation

**Intuition**

To understand this problem, let us imagine that we have already picked a few numbers(forming a valid subsequence) and currently we are picking number **num** from middle of the array(while going from left to right).
This number has a difference of **diff** from the previous element we picked.

----
This means that the previous number we picked was either num-diff or num+diff for the subsequence to be valid.
Therefore prev = num-diff or num+diff.

---

All the  differences before the current **diff** (i.e. abs(prev-num))in this valid subsequence should either be greater than or equal to **diff**.

Imagine we are storing that value in a dictionary dp[prev][diff].
What this value actually stores is:

**Equation**

This represents maximum subsequence length formed(at element prev) so far where the next difference required is **diff**.

**Why are we storing maxValue from range (diff -> 300)?**

Because the current difference from previous element **prev** is  **diff**, so the difference of **prev** element from its previous element is allowed to be >diff up to 300. And picking max would give us the longest subsequence.

Eg. 100,15,10 is a valid sequence.
In this the latest difference is 15-10=5, but the difference before that is 100-15 = 75. If the subsequence was 9,15,10, even then it would have been valid. The first number in this sequence could have been anything in range [1-10](diff >=5) and [20-300](diff >=5). We pick max to calculate  longest subsequence.

**Approach**

Given that the numbers are only in range 1-300, we can see that the differences will also be in the range(0,299). 0 in case there are same numbers at 2 different indexes.

1) For loop to pick elements from left to right. Time: O(n)
In the ith iteration of for loop we are assuming that we are definitely picking the ith element and calculating the maximum subsequence we can obtain so far.
2) The nested for loop is in decreasing order from 300 to 0 to account for
equation mentioned above. Time: O(300)

Check for max sequence we have obtained so far and return result.

**Complexity**

- Time complexity: O(300*n)

- Space complexity: O(300*n)

_Explanation source: [original post](https://leetcode.com/problems/longest-subsequence-with-decreasing-adjacent-difference/solutions/6239029/)_

```python
class Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1:
    def longestSubsequence(self, nums: List[int]) -> int:
        n = len(nums)
        dp ={}
        maxSoFar = 0
        for i in range(n):
            number = nums[i]
            maxSub = 1
            for diff in range(300,-1,-1):
                number1 = number-diff
                number2 = number+diff
                if(number1, diff) in dp:
                    maxSub = max(maxSub, dp[(number1, diff)]+1)
                if(number2, diff) in dp:
                    maxSub = max(maxSub, dp[(number2, diff)]+1)
                dp[(number, diff)] = maxSub
                maxSoFar = max(maxSoFar, maxSub)
        return maxSoFar
```

### 🐍 Python 2: 🔥 O(N) DP Solution for Longest Subsequence! 🚀 — [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2.py`](./Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem requires finding the **longest subsequence** in an array of integers where the **absolute difference between adjacent elements is decreasing**. This can be solved efficiently using **dynamic programming** (DP) combined with tracking values and their differences.

---

**Approach**

1. **Understanding the Problem:**
   - For each number in the sequence, consider the absolute differences with previously seen numbers.
   - Maintain a DP table that stores the longest subsequence length for each number with a specific difference.

2. **Dynamic Programming Setup:**
   - Use a 2D DP array `dp[num][diff]`:
     - `dp[num][diff]` represents the longest subsequence ending at `num` with an adjacent difference of `diff`.
   - Additionally, maintain an array `arr` to track whether a number has been processed.

3. **Iterating Through the Array:**
   - For each number, calculate the possible subsequences that can be extended:
     - Iterate through all possible previous numbers.
     - Compute the absolute difference between the current and previous numbers.
   - Update the DP values for all decreasing differences.

4. **Optimizing DP Transitions:**
   - To ensure correctness and efficiency:
     - Iterate over all possible differences and update the DP table.
     - Use a maximum-tracking mechanism to avoid redundant calculations.

5. **Result Extraction:**
   - The result is the maximum value in the DP table, representing the length of the longest valid subsequence.

---

**Complexity**

- **Time Complexity:**
  - **Outer loop:** $$O(n)$$ to process each number.
  - **Inner loop:** $$O(300)$$ for iterating over the difference table.
  - Overall: $$O(n \times 300)$$.

- **Space Complexity:**
  - $$O(300 \times 300)$$ for the DP table.
  - $$O(300)$$ for the `arr` array.

---

**Examples**

**Example 1**

**Input:**
`nums = [1, 5, 7, 9, 2, 6]`
**Execution:**
- Build subsequences like `[1, 5, 9]`, `[7, 9]`, or `[2, 6]` with decreasing adjacent differences.

**Output:**
`3`

**Example 2**

**Input:**
`nums = [10, 12, 14, 8, 6, 4]`
**Execution:**
- Longest subsequence is `[10, 8, 6, 4]`.

**Output:**
`4`

---

**Edge Cases**

1. **All Numbers are Equal:**
   - Input: `[5, 5, 5]`
   - Output: `3` (All elements form a subsequence).

3. **Single Element:**
   - Input: `[1]`
   - Output: `1`

_Explanation source: [original post](https://leetcode.com/problems/longest-subsequence-with-decreasing-adjacent-difference/solutions/6231828/)_

```python
class Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2:
    def longestSubsequence(self, nums: List[int]) -> int:
        dp = [[0] * 301 for _ in range(301)]  # DP table
        arr = [0] * 301  # Tracks seen numbers
        ans = 0

        for num in nums:
            # Update dp for all valid differences
            for i in range(300, -1, -1):
                if arr[i]:
                    diff = abs(num - i)
                    dp[num][diff] = max(dp[num][diff], dp[i][diff] + 1)

            # Ensure smaller differences are consistent
            for i in range(299, -1, -1):
                dp[num][i] = max(dp[num][i], dp[num][i + 1])

            # Update the global maximum
            ans = max(ans, dp[num][0])
            arr[num] = 1  # Mark number as processed

        return ans + 1  # Add 1 for the current number
```

### 🐍 Python 3: DP store longest sequence with difference atmost diff — [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3.py`](./Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3.py)

```python
class Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3:
    def longestSubsequence(self, nums: List[int]) -> int:
        M = max(nums) - min(nums)
        n = len(nums)
        dp = [[0] * (M + 1) for _ in range(2 * M + max(nums) + 2)]
        res = 1
        for i in range(n - 1, -1, -1):
            curr = [0] * (M + 1)
            l = 1
            for diff in range(0, M + 1):
                l = max(l, 1 + dp[nums[i] - diff][diff], 1 + dp[nums[i] + diff][diff])
                curr[diff] = l
                res = max(res, l)
            for diff in range(0, M + 1):
                dp[nums[i]][diff] = max(dp[nums[i]][diff], curr[diff])
        return res
```
