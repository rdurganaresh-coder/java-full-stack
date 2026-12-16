[← Back to Trees & Tries](../../README.md)

# 🧩 #3410 — Maximize Subarray Sum After Removing All Occurrences of One Element (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

You can do the following operation on the array **at most** once:

  * Choose **any** integer `x` such that `nums` remains **non-empty** on removing all occurrences of `x`.
  * Remove **all** occurrences of `x` from the array.



Return the **maximum** subarray sum across **all** possible resulting arrays.

**Example 1:**

**Input:** nums = [-3,2,-2,-1,3,-2,3]

**Output:** 7

**Explanation:**

We can have the following arrays after at most one operation:

  * The original array is `nums = [-3, 2, -2, -1, _**3, -2, 3**_]`. The maximum subarray sum is `3 + (-2) + 3 = 4`.
  * Deleting all occurences of `x = -3` results in `nums = [2, -2, -1, **_3, -2, 3_**]`. The maximum subarray sum is `3 + (-2) + 3 = 4`.
  * Deleting all occurences of `x = -2` results in `nums = [-3, **_2, -1, 3, 3_**]`. The maximum subarray sum is `2 + (-1) + 3 + 3 = 7`.
  * Deleting all occurences of `x = -1` results in `nums = [-3, 2, -2, **_3, -2, 3_**]`. The maximum subarray sum is `3 + (-2) + 3 = 4`.
  * Deleting all occurences of `x = 3` results in `nums = [-3, _**2**_ , -2, -1, -2]`. The maximum subarray sum is 2.



The output is `max(4, 4, 7, 4, 2) = 7`.

**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** 10

**Explanation:**

It is optimal to not perform any operations.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^6 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1_test.py`](../../../../../../test/python/trees/lc_3410_maximize_subarray_sum_after_removing_all_occurrences_of_one_el/Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1_test.py) · [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2_test.py`](../../../../../../test/python/trees/lc_3410_maximize_subarray_sum_after_removing_all_occurrences_of_one_el/Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2_test.py) · [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3_test.py`](../../../../../../test/python/trees/lc_3410_maximize_subarray_sum_after_removing_all_occurrences_of_one_el/Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3_test.py)

### 🐍 Python 1: py solution - beats 100% using dict,  by far the shortest solution — [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1.py`](./Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-subarray-sum-after-removing-all-occurrences-of-one-element/solutions/6234254/)_

```python
class Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1:
    def maxSubarraySum(self, nums: List[int]) -> int:
        prefix_sums = collections.defaultdict(lambda: 0)
        prefix_sums[0] = 0

        res = float('-inf') 
        pre_sum = 0
        lowest = 0

        for num in nums:
            pre_sum += num
            res = max(res, pre_sum - lowest)

            if num < 0:
                prefix_sums[num] = num + min(prefix_sums.get(num, 0), prefix_sums[0])
                lowest = min(lowest, prefix_sums[num])

            neg_pre_sum = prefix_sums[0]
            prefix_sums[0] = min(neg_pre_sum, pre_sum)
            lowest = min(lowest, neg_pre_sum)

        return res
```

### 🐍 Python 2: Python3 | logically explained — [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2.py`](./Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
first you need to know there are variations of kadens algo.
one we are interested here is

at position `i` we want to know lowest prefix with lets say number `n` removed.
but if we remove n, prefix at `i` also changes by -`n*(count of n upto i)`.

so the after removing the `n` our curr max would be
prefix - lowest prefix after removal of n - n*(count of n upto i).

subarray sum at i = prefix - `(F[n] - L[n])`.

we want to calculate min of all `(F[n] - L[n])` to get the result.

now calculating `L[n]` is tricky.
at any position removing all n will increase the lowest. but if we want to increase as little as possible. this will happen when n is reducing to lowest the least.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximize-subarray-sum-after-removing-all-occurrences-of-one-element/solutions/6584277/)_

```python
class Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2:
    def maxSubarraySum(self, nums: List[int]) -> int:
        if all([n<=0 for n in nums]): 
            return max(nums)

        ans = -inf
        prefix = 0
        lowest = inf

        F = defaultdict(int)
        # lowest prefix sum with one element removal
        L = defaultdict(int)

        # max effect of removing one element removal
        mx = 0

        for i, n in enumerate(nums):
            prefix += n

            # find minimum prefix sum with one element removal
            if n<0:
                L[n] = min(L[n], lowest-F[n])
                F[n] += n

                # we want to minimize F[n]+L[n] because if we remove all n
                # the max range sum at current pos will be `prefix - (F[n] + L[n])`
                mx = min(mx, F[n]+L[n])

            lowest = min(lowest, prefix)

            ans = max(ans, prefix-mx)

        return ans
```

### 🐍 Python 3: Merge gaps created by removal using Segment Tree — [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3.py`](./Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3.py)

```python
class SegmentTree:
    def __init__(self, data):
        self._len = len(data)
        self._size = _size = 1 << (self._len - 1).bit_length()
        default = (0, float('-inf'), float('-inf'), float('-inf'))
        self.data = [default] * (2 * _size)
        for i in range(self._len):
            val = data[i]
            self.data[_size + i] = (val, val, val, val)
        for i in reversed(range(_size)):
            self.data[i] = self._merge(self.data[2 * i], self.data[2 * i + 1])

    def _merge(self, left, right):
        total_sum = left[0] + right[0]
        max_prefix = max(left[1], left[0] + right[1])
        max_suffix = max(right[2], right[0] + left[2])
        max_subarray_sum = max(left[3], right[3], left[2] + right[1])
        return (total_sum, max_prefix, max_suffix, max_subarray_sum)

    def __getitem__(self, idx):
        return self.data[idx + self._size]

    def __setitem__(self, idx, value):
        idx += self._size
        self.data[idx] = (value, value, value, value)
        idx >>= 1
        while idx:
            self.data[idx] = self._merge(self.data[2 * idx], self.data[2 * idx + 1])
            idx >>= 1

    def query(self, start, stop):
        start += self._size
        stop += self._size
        left_result = (0, float('-inf'), float('-inf'), float('-inf'))
        right_result = (0, float('-inf'), float('-inf'), float('-inf'))
        while start < stop:
            if start & 1:
                left_result = self._merge(left_result, self.data[start])
                start += 1
            if stop & 1:
                stop -= 1
                right_result = self._merge(self.data[stop], right_result)
            start >>= 1
            stop >>= 1
        return self._merge(left_result, right_result)

class Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3:
    def maxSubarraySum(self, nums: List[int]) -> int:
        n = len(nums)
        segtree = SegmentTree(nums[:])
        pos = {}
        for i in range(n):
            if nums[i] not in pos:
                pos[nums[i]] = [-1]
            pos[nums[i]].append(i)
        for el in list(pos):
            pos[el].append(n)
        res = segtree.query(0, n)[3]
        for el in pos:
            poses = pos[el]
            curr = (0, float('-inf'), float('-inf'), float('-inf'))
            for i in range(len(poses) - 1):
                x = poses[i] + 1
                y = poses[i + 1] - 1
                curr = segtree._merge(curr, segtree.query(x, y + 1))
            res = max(res, curr[3])
        return res
```
