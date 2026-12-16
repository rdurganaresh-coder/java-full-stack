[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1589 — Maximum Sum Obtained of Any Permutation (Python)

## 📖 Problem Statement

We have an array of integers, `nums`, and an array of `requests` where `requests[i] = [start_i, end_i]`. The `i^th` request asks for the sum of `nums[start_i] + nums[start_i + 1] + ... + nums[end_i - 1] + nums[end_i]`. Both `start_i` and `end_i` are _0-indexed_.

Return _the maximum total sum of all requests**among all permutations** of_ `nums`.

Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5], requests = [[1,3],[0,1]]
    **Output:** 19
    **Explanation:** One permutation of nums is [2,1,3,4,5] with the following result: 
    requests[0] -> nums[1] + nums[2] + nums[3] = 1 + 3 + 4 = 8
    requests[1] -> nums[0] + nums[1] = 2 + 1 = 3
    Total sum: 8 + 3 = 11.
    A permutation with a higher total sum is [3,5,4,2,1] with the following result:
    requests[0] -> nums[1] + nums[2] + nums[3] = 5 + 4 + 2 = 11
    requests[1] -> nums[0] + nums[1] = 3 + 5  = 8
    Total sum: 11 + 8 = 19, which is the best that you can do.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5,6], requests = [[0,1]]
    **Output:** 11
    **Explanation:** A permutation with the max total sum is [6,5,4,3,2,1] with request sums [11].

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,5,10], requests = [[0,2],[1,3],[1,1]]
    **Output:** 47
    **Explanation:** A permutation with the max total sum is [4,10,5,3,2,1] with request sums [19,18,10].

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `1 <= requests.length <= 10^5`
  * `requests[i].length == 2`
  * `0 <= start_i <= end_i < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1589_MaximumSumObtainedOfAnyPermutation_test.py`](../../../../../../test/python/arrays/lc_1589_maximum_sum_obtained_of_any_permutation/Solution1589_MaximumSumObtainedOfAnyPermutation_test.py)

### 🐍 Python 1: Python | Greedy + Difference Array — [`Solution1589_MaximumSumObtainedOfAnyPermutation.py`](./Solution1589_MaximumSumObtainedOfAnyPermutation.py)

#### 📝 Explanation

**Intuition**

- Let $f[i]$ denote how many requests cover position $i$.
- To maximize the total sum, we should assign the largest numbers in nums to the positions with the largest $f[i]$.
- We compute $f[i]$ using a difference array and prefix sum, sort both $f$ and nums, and pair them greedily.

**Complexity**

- Time complexity: $$O(m + n\log n)$$, n is length of nums, m is length of requests
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-obtained-of-any-permutation/solutions/7407633/)_

```python
class Solution1589_MaximumSumObtainedOfAnyPermutation:
    def maxSumRangeQuery(self, nums: List[int], requests: List[List[int]]) -> int:
        # Greedy: make the max nums to be counted as much as possible
        n = len(nums)
        d = [0] * n
        for s, e in requests:
            d[s] += 1
            if e < n - 1: d[e + 1] -= 1

        ans = 0
        for delta, num in zip(sorted(list(accumulate(d))), sorted(nums)):
            ans += delta * num
        return ans % (10 ** 9 + 7)
```
