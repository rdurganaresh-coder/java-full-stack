[← Back to Dynamic Programming](../../README.md)

# 🧩 #2464 — Minimum Subarrays in a Valid Split (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/minimum-subarrays-in-a-valid-split/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2464_MinimumSubarraysInAValidSplit_test.py`](../../../../../../test/python/dp/lc_2464_minimum_subarrays_in_a_valid_split/Solution2464_MinimumSubarraysInAValidSplit_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2464_MinimumSubarraysInAValidSplit.py`](./Solution2464_MinimumSubarraysInAValidSplit.py)

```python
class Solution2464_MinimumSubarraysInAValidSplit:
    def validSubarraySplit(self, nums: List[int]) -> int:
        n = len(nums)
        dp = [inf] * (n + 1)
        dp[0] = 0
        for i in range(1, n + 1):
            for j in range(1, i + 1):
                if math.gcd(nums[i - 1], nums[j - 1]) > 1:
                    dp[i] = min(dp[i], dp[j - 1] + 1)
        return -1 if dp[n] == inf else dp[n]
```
