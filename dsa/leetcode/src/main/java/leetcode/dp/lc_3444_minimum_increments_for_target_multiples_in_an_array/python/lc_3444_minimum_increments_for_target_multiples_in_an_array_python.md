[← Back to Dynamic Programming](../../README.md)

# 🧩 #3444 — Minimum Increments for Target Multiples in an Array (Python)

## 📖 Problem Statement

You are given two arrays, `nums` and `target`.

In a single operation, you may increment any element of `nums` by 1.

Return **the minimum number** of operations required so that each element in `target` has **at least** one multiple in `nums`.

**Example 1:**

**Input:** nums = [1,2,3], target = [4]

**Output:** 1

**Explanation:**

The minimum number of operations required to satisfy the condition is 1.

  * Increment 3 to 4 with just one operation, making 4 a multiple of itself.



**Example 2:**

**Input:** nums = [8,4], target = [10,5]

**Output:** 2

**Explanation:**

The minimum number of operations required to satisfy the condition is 2.

  * Increment 8 to 10 with 2 operations, making 10 a multiple of both 5 and 10.



**Example 3:**

**Input:** nums = [7,9,10], target = [7]

**Output:** 0

**Explanation:**

Target 7 already has a multiple in nums, so no additional operations are needed.

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `1 <= target.length <= 4`
  * `target.length <= nums.length`
  * `1 <= nums[i], target[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1_test.py`](../../../../../../test/python/dp/lc_3444_minimum_increments_for_target_multiples_in_an_array/Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1_test.py) · [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2_test.py`](../../../../../../test/python/dp/lc_3444_minimum_increments_for_target_multiples_in_an_array/Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2_test.py) · [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3_test.py`](../../../../../../test/python/dp/lc_3444_minimum_increments_for_target_multiples_in_an_array/Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3_test.py)

### 🐍 Python 1: Combinations — [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1.py`](./Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1.py)

#### 📝 Explanation

**Intuition**

1. We only have (up to) 4 elements in `target`.
2. An element in `nums` could be a multiple of several elements from `target`.

**Approach**

1. Generate all combinations of target elements.
   - [4], [3, 1], [2, 2], [2, 1, 1], and [1, 1, 1, 1]
   - we can use `combinations` to do that.
2. For each combination, compute its `lcm`.
3. Identify the cheapest element to make it a multiple of `lcm`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-increments-for-target-multiples-in-an-array/solutions/6360123/)_

```python
class Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1:
    def minimumIncrements(self, nums: List[int], target: List[int]) -> int:
        def get_sum(t: set[int], idx: set[int]) -> int:
            res = inf
            for i in range(1, len(t) + 1):
                for cmb in combinations(t, i):
                    lcm_cmb, id, res1 = lcm(*cmb), 0, inf
                    for i, n in enumerate(nums):
                        if i not in idx:
                            multiple = lcm_cmb * ((n - 1) // lcm_cmb + 1)
                            if res1 > multiple - n:
                                res1 = multiple - n
                                id = i
                    res = min(res, res1 + get_sum(t - set(cmb), idx.union((id,))))
            return 0 if res == inf else res
        return get_sum(set(target), set())
```

### 🐍 Python 2: [Python3] mask dp  — [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2.py`](./Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2.py)

#### 📝 Explanation

**Intuition**

Use DP. Here, we define the states as `(i, m)` where `i` indicates the `i`th number in `nums` is being looked at and `m` is a bit mask whose set bits correspond to the numbers in `target` whose multiple is already included. Here, `dp[i][m]` is the minimum ops to make `nums[i:]` to include all multiple of targets covered by `m`.

**Approach**

To calculate `dp[i][m]` we use another mask `mm` who is a subset of `m`. From `dp[i+1][mm]` to `dp[i][m]` we need to make sure that the targets in `m` but not `mm` have multiple included post-op `nums[i]`. Namely, we need to increment `nums[i]` to the nearly multiple of the lcm of the targets in `m` but not in `mm`. Enumrating all valid `mm` results in `dp[i][m]`. Finally, `dp[0][(1<<t)-1]` gives the final answer.

**Complexity**

- Time complexity: `O(N*2^T*2^T)`
- Space complexity: `O(N*2^T)`

_Explanation source: [original post](https://leetcode.com/problems/minimum-increments-for-target-multiples-in-an-array/solutions/6359985/)_

```python
class Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2:
    def minimumIncrements(self, nums: List[int], target: List[int]) -> int:
        n = len(nums)
        t = len(target)

        @cache
        def fn(i, m): 
            """Return """
            if i == n: return 0 if m == 0 else inf 
            ans = fn(i+1, m)
            for mm in range(1<<t): 
                if m & mm == mm: 
                    cand = 1
                    for j in range(t): 
                        if (m ^ mm) & 1<<j: cand = lcm(cand, target[j])
                    r = (cand - nums[i] % cand) % cand 
                    ans = min(ans, r + fn(i+1, mm))
            return ans 

        return fn(0, (1<<t)-1)
```

### 🐍 Python 3: Scuffed solution  — [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3.py`](./Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3.py)

```python
from itertools import permutations

class Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3:
    def minimumIncrements(self, nums: List[int], target: List[int]) -> int:
        target = list(set(target))
        answer = float("inf")
        nums.sort(reverse=True)
        concretenumslist = list(nums)
        for targs in permutations(target):
            nums = list(concretenumslist)
            ans = 0
            used = set()
            for t in targs:
                curr = float('inf')
                ind = -1
                for i, num in enumerate(nums):
                    if num == t or num%t==0:
                        curr = 0
                        ind = i
                        break
                    if i in used:
                        continue
                    if num<=t:
                        if t-num<curr:
                            ind = i
                        curr = min(curr, t-num)
                    else:
                        if t-num%t<curr:
                            ind = i
                        curr = min(curr, t-num%t)
                used.add(ind)
                if nums[ind]>t:
                    nums[ind] += curr
                else:
                    nums[ind] = t
                ans += curr
            answer = min(answer, ans)
        return answer
```
