[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2333 — Minimum Sum of Squared Difference (Python)

## 📖 Problem Statement

You are given two positive **0-indexed** integer arrays `nums1` and `nums2`, both of length `n`.

The **sum of squared difference** of arrays `nums1` and `nums2` is defined as the **sum** of `(nums1[i] - nums2[i])^2` for each `0 <= i < n`.

You are also given two non-negative integers `k1` and `k2`. You can modify any of the elements of `nums1` by `+1` or `-1` at most `k1` times. Similarly, you can modify any of the elements of `nums2` by `+1` or `-1` at most `k2` times.

Return _the minimum**sum of squared difference** after modifying array _`nums1` _at most_`k1` _times and modifying array_`nums2` _at most_`k2` _times_.

**Note** : You are allowed to modify the array elements to become **negative** integers.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,3,4], nums2 = [2,10,20,19], k1 = 0, k2 = 0
    **Output:** 579
    **Explanation:** The elements in nums1 and nums2 cannot be modified because k1 = 0 and k2 = 0. 
    The sum of square difference will be: (1 - 2)^2 + (2 - 10)^2 + (3 - 20)^2 + (4 - 19)^2 = 579.
    

**Example 2:**
    
    
    **Input:** nums1 = [1,4,10,12], nums2 = [5,8,6,9], k1 = 1, k2 = 1
    **Output:** 43
    **Explanation:** One way to obtain the minimum sum of square difference is: 
    - Increase nums1[0] once.
    - Increase nums2[2] once.
    The minimum of the sum of square difference will be: 
    (2 - 5)^2 + (4 - 8)^2 + (10 - 7)^2 + (12 - 9)^2 = 43.
    Note that, there are other ways to obtain the minimum of the sum of square difference, but there is no way to obtain a sum smaller than 43.

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `1 <= n <= 10^5`
  * `0 <= nums1[i], nums2[i] <= 10^5`
  * `0 <= k1, k2 <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2333_MinimumSumOfSquaredDifference_Approach1_test.py`](../../../../../../test/python/heaps/lc_2333_minimum_sum_of_squared_difference/Solution2333_MinimumSumOfSquaredDifference_Approach1_test.py) · [`Solution2333_MinimumSumOfSquaredDifference_Approach2_test.py`](../../../../../../test/python/heaps/lc_2333_minimum_sum_of_squared_difference/Solution2333_MinimumSumOfSquaredDifference_Approach2_test.py) · [`Solution2333_MinimumSumOfSquaredDifference_Approach3_test.py`](../../../../../../test/python/heaps/lc_2333_minimum_sum_of_squared_difference/Solution2333_MinimumSumOfSquaredDifference_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2333_MinimumSumOfSquaredDifference_Approach1.py`](./Solution2333_MinimumSumOfSquaredDifference_Approach1.py)

```python
class Solution2333_MinimumSumOfSquaredDifference_Approach1:
    def minSumSquareDiff(
        self, nums1: List[int], nums2: List[int], k1: int, k2: int
    ) -> int:
        k = k1 + k2
        d = [abs(a - b) for a, b in zip(nums1, nums2)]
        if sum(d) <= k:
            return 0

        d.sort(reverse=True)
        d.append(0)
        n = len(nums1)

        for i in range(1, n + 1):
            cost = (d[i - 1] - d[i]) * i
            if cost > k:
                q, r = divmod(k, i)
                hi = d[i - 1] - q
                return (
                    hi * hi * (i - r)
                    + (hi - 1) * (hi - 1) * r
                    + sum(x * x for x in d[i:n])
                )
            k -= cost
        return 0
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2333_MinimumSumOfSquaredDifference_Approach2.py`](./Solution2333_MinimumSumOfSquaredDifference_Approach2.py)

```python
class Solution2333_MinimumSumOfSquaredDifference_Approach2:
    def minSumSquareDiff(
        self, nums1: List[int], nums2: List[int], k1: int, k2: int
    ) -> int:
        k = k1 + k2
        n = len(nums1)
        max_dif = 0
        for i in range(n):
            nums1[i] = abs(nums1[i] - nums2[i])
            max_dif = max(max_dif, nums1[i])

        l, r, res = 0, max_dif, 0
        while l <= r:
            mid = (l + r) >> 1
            if sum(num - mid for num in nums1 if num > mid) <= k:
                r = mid - 1
                res = mid
            else:
                l = mid + 1

        for num in nums1:
            if num > res:
                k -= num - res

        nums1.sort(reverse=True)
        ans = 0
        for num in nums1:
            diff = min(num, res)
            if k > 0 and diff > 0:
                diff -= 1
                k -= 1
            ans += diff * diff
        return ans
```

### 🐍 Python 3: 16ms | Beats 59.22% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2333_MinimumSumOfSquaredDifference_Approach3.py`](./Solution2333_MinimumSumOfSquaredDifference_Approach3.py)

#### 📝 Explanation

---

**Approach**

1. Create a difference array `d` using `abs(nums1[i] - nums2[i])`.
2. Combine `k1` and `k2` into one budget `k`. If the sum of all differences is at most `k`, return `0`.
3. Use binary search to find the smallest possible maximum difference. For each `mid`, calculate the operations needed to make every difference at most `mid`.
   - If the required operations are at most `k`, search for a smaller maximum.
   - Otherwise, search for a larger maximum.
4. Reduce every difference above the minimum maximum to that value and update the remaining budget.
5. Use the leftover operations to decrease the remaining maximum values by `1`.
6. Calculate and return the sum of squares of all final differences.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-sum-of-squared-difference/solutions/8565031/)_

```python
class Solution2333_MinimumSumOfSquaredDifference_Approach3:
    def minSumSquareDiff(self, nums1: list[int], nums2: list[int], k1: int, k2: int) -> int:
        n = len(nums1)
        d = [abs(a - b) for a, b in zip(nums1, nums2)]
        total = sum(d)
        k = k1 + k2
        if total <= k:
            return 0
        left, right = 0, max(d)
        while left < right:
            mid = (left + right) // 2
            need = sum(max(0, v - mid) for v in d)
            if need <= k:
                right = mid
            else:
                left = mid + 1
        for i in range(n):
            k -= max(0, d[i] - left)
            d[i] = min(d[i], left)
        for i in range(n):
            if k == 0:
                break
            if d[i] == left:
                d[i] -= 1
                k -= 1
        return sum(v * v for v in d)
```
