[← Back to Trees & Tries](../../README.md)

# 🧩 #673 — Number of Longest Increasing Subsequence (Python)

## 📖 Problem Statement

Given an integer array `nums`, return _the number of longest increasing subsequences._

**Notice** that the sequence has to be **strictly** increasing.

**Example 1:**
    
    
    **Input:** nums = [1,3,5,4,7]
    **Output:** 2
    **Explanation:** The two longest increasing subsequences are [1, 3, 4, 7] and [1, 3, 5, 7].
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,2]
    **Output:** 5
    **Explanation:** The length of the longest increasing subsequence is 1, and there are 5 increasing subsequences of length 1, so output 5.
    

**Constraints:**

  * `1 <= nums.length <= 2000`
  * `-10^6 <= nums[i] <= 10^6`
  * The answer is guaranteed to fit inside a 32-bit integer.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach1_test.py`](../../../../../../test/python/trees/lc_0673_number_of_longest_increasing_subsequence/Solution0673_NumberOfLongestIncreasingSubsequence_Approach1_test.py) · [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach2_test.py`](../../../../../../test/python/trees/lc_0673_number_of_longest_increasing_subsequence/Solution0673_NumberOfLongestIncreasingSubsequence_Approach2_test.py) · [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach3_test.py`](../../../../../../test/python/trees/lc_0673_number_of_longest_increasing_subsequence/Solution0673_NumberOfLongestIncreasingSubsequence_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach1.py`](./Solution0673_NumberOfLongestIncreasingSubsequence_Approach1.py)

```python
class Solution0673_NumberOfLongestIncreasingSubsequence_Approach1:
    def findNumberOfLIS(self, nums: List[int]) -> int:
        n = len(nums)
        length = [1] * n
        count = [1] * n

        for i in range(n):
            for j in range(i):
                if nums[j] < nums[i]:
                    if length[j] + 1 > length[i]:
                        length[i] = length[j] + 1
                        count[i] = 0
                    if length[j] + 1 == length[i]:
                        count[i] += count[j]

        max_length = max(length)
        result = 0

        for i in range(n):
            if length[i] == max_length:
                result += count[i]

        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach2.py`](./Solution0673_NumberOfLongestIncreasingSubsequence_Approach2.py)

```python
class Solution0673_NumberOfLongestIncreasingSubsequence_Approach2:
    def findNumberOfLIS(self, nums):
        n = len(nums)
        length = [0] * n
        count = [0] * n

        def calculate_dp(i):
            if length[i] != 0:
                return

            length[i] = 1
            count[i] = 1

            for j in range(i):
                if nums[j] < nums[i]:
                    calculate_dp(j)
                    if length[j] + 1 > length[i]:
                        length[i] = length[j] + 1
                        count[i] = 0
                    if length[j] + 1 == length[i]:
                        count[i] += count[j]

        max_length = 0
        result = 0
        for i in range(n):
            calculate_dp(i)
            max_length = max(max_length, length[i])

        for i in range(n):
            if length[i] == max_length:
                result += count[i]

        return result
```

### 🐍 Python 3: NeetCode Python — [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach3.py`](./Solution0673_NumberOfLongestIncreasingSubsequence_Approach3.py)

```python
class Solution0673_NumberOfLongestIncreasingSubsequence_Approach3:
    def findNumberOfLIS(self, nums: List[int]) -> int:
        # 1. O(n^2) Recursive solution with Caching

        dp = {}  # key = index, value = [length of LIS, count]
        lenLIS, res = 0, 0  # length of LIS, count of LIS

        def dfs(i):
            if i in dp:
                return dp[i]

            maxLen, maxCnt = 1, 1  # length and count of LIS
            for j in range(i + 1, len(nums)):
                if nums[j] > nums[i]:  # make sure increasing order
                    length, count = dfs(j)
                    if length + 1 > maxLen:
                        maxLen, maxCnt = length + 1, count
                    elif length + 1 == maxLen:
                        maxCnt += count
            nonlocal lenLIS, res
            if maxLen > lenLIS:
                lenLIS, res = maxLen, maxCnt
            elif maxLen == lenLIS:
                res += maxCnt
            dp[i] = [maxLen, maxCnt]
            return dp[i]

        for i in range(len(nums)):
            dfs(i)
        return res

        # 2. O(n^2) Dynamic Programming

        dp = {}  # key = index, value = [length of LIS, count]
        lenLIS, res = 0, 0  # length of LIS, count of LIS

        # i = start of subseq
        for i in range(len(nums) - 1, -1, -1):
            maxLen, maxCnt = 1, 1  # len, cnt of LIS start from i

            for j in range(i + 1, len(nums)):
                if nums[j] > nums[i]:
                    length, count = dp[j]  # len, cnt of LIS start from j
                    if length + 1 > maxLen:
                        maxLen, maxCnt = length + 1, count
                    elif length + 1 == maxLen:
                        maxCnt += count
            if maxLen > lenLIS:
                lenLIS, res = maxLen, maxCnt
            elif maxLen == lenLIS:
                res += maxCnt
            dp[i] = [maxLen, maxCnt]

        return res
```
