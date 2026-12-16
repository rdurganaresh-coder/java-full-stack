[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #910 — Smallest Range II (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

For each index `i` where `0 <= i < nums.length`, change `nums[i]` to be either `nums[i] + k` or `nums[i] - k`.

The **score** of `nums` is the difference between the maximum and minimum elements in `nums`.

Return _the minimum**score** of _`nums` _after changing the values at each index_.

**Example 1:**
    
    
    **Input:** nums = [1], k = 0
    **Output:** 0
    **Explanation:** The score is max(nums) - min(nums) = 1 - 1 = 0.
    

**Example 2:**
    
    
    **Input:** nums = [0,10], k = 2
    **Output:** 6
    **Explanation:** Change nums to be [2, 8]. The score is max(nums) - min(nums) = 8 - 2 = 6.
    

**Example 3:**
    
    
    **Input:** nums = [1,3,6], k = 3
    **Output:** 3
    **Explanation:** Change nums to be [4, 6, 3]. The score is max(nums) - min(nums) = 6 - 3 = 3.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `0 <= nums[i] <= 10^4`
  * `0 <= k <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0910_SmallestRangeIi_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0910_smallest_range_ii/Solution0910_SmallestRangeIi_Approach1_test.py) · [`Solution0910_SmallestRangeIi_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0910_smallest_range_ii/Solution0910_SmallestRangeIi_Approach2_test.py) · [`Solution0910_SmallestRangeIi_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0910_smallest_range_ii/Solution0910_SmallestRangeIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0910_SmallestRangeIi_Approach1.py`](./Solution0910_SmallestRangeIi_Approach1.py)

```python
class Solution0910_SmallestRangeIi_Approach1(object):
    def smallestRangeII(self, A, K):
        A.sort()
        mi, ma = A[0], A[-1]
        ans = ma - mi
        for i in xrange(len(A) - 1):
            a, b = A[i], A[i+1]
            ans = min(ans, max(ma-K, a+K) - min(mi+K, b-K))
        return ans
```

### 🐍 Python 2: Beats 100% || MOST OPTIMAL SOLUTION || C++ || Python || JAVA — [`Solution0910_SmallestRangeIi_Approach2.py`](./Solution0910_SmallestRangeIi_Approach2.py)

#### 📝 Explanation

`Approach`:
1) `Base Case` → If `nums` has only one element, return `0` (Constraints 1 se shuru ho rahe hai).
2. sort `nums` → sorting helps in making `optimal +k and -k`.
3. `res` nikalo → The difference (`nums[n-1] - nums[0]`).
(res matlab result).
4. Iterate from `0` to `n-2`:
   - Compute the **maximum** possible value: `max(nums[n-1] - k, nums[i] + k)`.
   -  Compute the **minimum** possible value: `min(nums[0] + k, nums[i+1] - k)`.

**Time Complexity** → `O(N log N)`.

_Explanation source: [original post](https://leetcode.com/problems/smallest-range-ii/solutions/6349799/)_

```python
class Solution0910_SmallestRangeIi_Approach2:
    def smallestRangeII(self, nums: list[int], k: int) -> int:
        n = len(nums)
        if n == 1:
            return 0

        nums.sort()
        res = nums[-1] - nums[0]  # Initial max - min difference

        for i in range(n - 1):
            maxi = max(nums[-1] - k, nums[i] + k)
            mini = min(nums[0] + k, nums[i + 1] - k)
            res = min(res, maxi - mini)

        return res
```

### 🐍 Python 3: Sort + Greedy Partition | Simple Explanation | O(n log n) — [`Solution0910_SmallestRangeIi_Approach3.py`](./Solution0910_SmallestRangeIi_Approach3.py)

#### 📝 Explanation

**Intuition**

After sorting the array, the optimal solution can always be viewed as choosing a partition. All elements on the left side of the partition are increased by `k`, while all elements on the right side are decreased by `k`. Instead of exploring all `2^n` possible combinations, we only need to evaluate each possible partition between consecutive elements.

**Approach**

1. Sort the array.
2. Initialize the answer with the original range (`nums[-1] - nums[0]`).
3. Iterate through every possible partition between indices `i` and `i + 1`.
4. For each partition:

   * The maximum value after modification is `max(nums[-1] - k, nums[i] + k)`.
   * The minimum value after modification is `min(nums[0] + k, nums[i + 1] - k)`.
5. Update the answer with the minimum range obtained across all partitions.
6. Return the minimum range.

**Complexity**

* **Time Complexity:** `O(n log n)`

  * Sorting takes `O(n log n)`, and checking all partitions takes `O(n)`.

* **Space Complexity:** `O(1)`

  * Only a few extra variables are used.

_Explanation source: [original post](https://leetcode.com/problems/smallest-range-ii/solutions/8374671/)_

```python
class Solution0910_SmallestRangeIi_Approach3:
    def smallestRangeII(self, nums: List[int], k: int) -> int:
        nums.sort()
        n = len(nums)

        ans = nums[-1] - nums[0]

        for i in range(n - 1):
            high = max(nums[-1] - k, nums[i] + k)
            low = min(nums[0] + k, nums[i + 1] - k)
            ans = min(ans, high - low)

        return ans
```
