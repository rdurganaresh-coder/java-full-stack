[← Back to Dynamic Programming](../../README.md)

# 🧩 #300 — Longest Increasing Subsequence (Python)

## 📖 Problem Statement

Given an integer array `nums`, return _the length of the longest**strictly increasing**_ _**subsequence**_.

**Example 1:**
    
    
    **Input:** nums = [10,9,2,5,3,7,101,18]
    **Output:** 4
    **Explanation:** The longest increasing subsequence is [2,3,7,101], therefore the length is 4.
    

**Example 2:**
    
    
    **Input:** nums = [0,1,0,3,2,3]
    **Output:** 4
    

**Example 3:**
    
    
    **Input:** nums = [7,7,7,7,7,7,7]
    **Output:** 1
    

**Constraints:**

  * `1 <= nums.length <= 2500`
  * `-10^4 <= nums[i] <= 10^4`



**Follow up:** Can you come up with an algorithm that runs in `O(n log(n))` time complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0300_LongestIncreasingSubsequence_Approach1_test.py`](../../../../../../test/python/dp/lc_0300_longest_increasing_subsequence/Solution0300_LongestIncreasingSubsequence_Approach1_test.py) · [`Solution0300_LongestIncreasingSubsequence_Approach2_test.py`](../../../../../../test/python/dp/lc_0300_longest_increasing_subsequence/Solution0300_LongestIncreasingSubsequence_Approach2_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution0300_LongestIncreasingSubsequence_Approach1.py`](./Solution0300_LongestIncreasingSubsequence_Approach1.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

**Code #1 - The Most Concise**

Time complexity: technically it is $$O(n^2)$$ because of list concatenation, but it runs as fast as $$O(n*log(n))$$ solutions. Space complexity: $$O(n)$$.

**Code #2 - Quite Short**

Time complexity: $$O(n*log(n))$$. Space complexity: $$O(n)$$.

**Code #3 - Simple and Straightforward**

Time complexity: $$O(n*log(n))$$. Space complexity: $$O(n)$$.

**Code #4 - No Extra Space, from [namanr17](/namanr17)**

Time complexity: $$O(n*log(n))$$. Space complexity: $$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/longest-increasing-subsequence/solutions/4511395/)_

```python
class Solution0300_LongestIncreasingSubsequence_Approach1:
    def lengthOfLIS(self, a: List[int]) -> int:
        return len(reduce(lambda l,v:l[:(i:=bisect_left(l,v))]+[v]+l[i+1:],a,[]))
```

### 🐍 Python 2: NeetCode Python — [`Solution0300_LongestIncreasingSubsequence_Approach2.py`](./Solution0300_LongestIncreasingSubsequence_Approach2.py)

```python
class Solution0300_LongestIncreasingSubsequence_Approach2:
    def lengthOfLIS(self, nums: List[int]) -> int:
        LIS = [1] * len(nums)

        for i in range(len(nums) - 1, -1, -1):
            for j in range(i + 1, len(nums)):
                if nums[i] < nums[j]:
                    LIS[i] = max(LIS[i], 1 + LIS[j])
        return max(LIS)
```
