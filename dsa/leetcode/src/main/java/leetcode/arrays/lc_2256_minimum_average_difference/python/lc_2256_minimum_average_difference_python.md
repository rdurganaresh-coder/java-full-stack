[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2256 — Minimum Average Difference (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of length `n`.

The **average difference** of the index `i` is the **absolute** **difference** between the average of the **first** `i + 1` elements of `nums` and the average of the **last** `n - i - 1` elements. Both averages should be **rounded down** to the nearest integer.

Return _the index with the**minimum average difference**_. If there are multiple such indices, return the **smallest** one.

**Note:**

  * The **absolute difference** of two numbers is the absolute value of their difference.
  * The **average** of `n` elements is the **sum** of the `n` elements divided (**integer division**) by `n`.
  * The average of `0` elements is considered to be `0`.



**Example 1:**
    
    
    **Input:** nums = [2,5,3,9,5,3]
    **Output:** 3
    **Explanation:**
    - The average difference of index 0 is: |2 / 1 - (5 + 3 + 9 + 5 + 3) / 5| = |2 / 1 - 25 / 5| = |2 - 5| = 3.
    - The average difference of index 1 is: |(2 + 5) / 2 - (3 + 9 + 5 + 3) / 4| = |7 / 2 - 20 / 4| = |3 - 5| = 2.
    - The average difference of index 2 is: |(2 + 5 + 3) / 3 - (9 + 5 + 3) / 3| = |10 / 3 - 17 / 3| = |3 - 5| = 2.
    - The average difference of index 3 is: |(2 + 5 + 3 + 9) / 4 - (5 + 3) / 2| = |19 / 4 - 8 / 2| = |4 - 4| = 0.
    - The average difference of index 4 is: |(2 + 5 + 3 + 9 + 5) / 5 - 3 / 1| = |24 / 5 - 3 / 1| = |4 - 3| = 1.
    - The average difference of index 5 is: |(2 + 5 + 3 + 9 + 5 + 3) / 6 - 0| = |27 / 6 - 0| = |4 - 0| = 4.
    The average difference of index 3 is the minimum average difference so return 3.
    

**Example 2:**
    
    
    **Input:** nums = [0]
    **Output:** 0
    **Explanation:**
    The only index is 0 so return 0.
    The average difference of index 0 is: |0 / 1 - 0| = |0 - 0| = 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2256_MinimumAverageDifference_Approach1_test.py`](../../../../../../test/python/arrays/lc_2256_minimum_average_difference/Solution2256_MinimumAverageDifference_Approach1_test.py) · [`Solution2256_MinimumAverageDifference_Approach2_test.py`](../../../../../../test/python/arrays/lc_2256_minimum_average_difference/Solution2256_MinimumAverageDifference_Approach2_test.py) · [`Solution2256_MinimumAverageDifference_Approach3_test.py`](../../../../../../test/python/arrays/lc_2256_minimum_average_difference/Solution2256_MinimumAverageDifference_Approach3_test.py)

### 🐍 Python 1: ⚖️ Sliding Balance: Easy Explanation 📷 | Prefix Suffix — [`Solution2256_MinimumAverageDifference_Approach1.py`](./Solution2256_MinimumAverageDifference_Approach1.py)

#### 📝 Explanation

**Why recompute range totals when the pivot slides?** — Each index $i$ partitions elements into a prefix of size $i + 1$ and a suffix of size $n - 1 - i$. Instead of recalculating sums repeatedly, tracking the global sum lets elements migrate from suffix to prefix in $O(1)$ time.

**How do running sums yield each average difference?**

Initialize `right_sum` to the total sum and `left_sum` to $0$. As index $i$ advances, add `nums[i]` to `left_sum` and subtract it from `right_sum`:

$$\text{diff} = \left| \lfloor \text{left\_sum} / (i + 1) \rfloor - \begin{cases} \lfloor \text{right\_sum} / (n - 1 - i) \rfloor & i < n - 1 \\ 0 & i = n - 1 \end{cases} \right|$$

Strict inequality `diff < min_diff` guarantees retaining the smallest index on ties.

*Elements transfer from right sum to left sum in O\(1\) time per step.*

**Why does strict inequality preserve the earliest tie index?**

Updating the recorded best index only when encountering a strictly smaller absolute difference guarantees the earliest candidate remains untouched.

**How does the running partition evaluate nums = [4, 2, 0, 2]?**

**Input:** `nums = [4, 2, 0, 2]`

Total sum is $8$. Start with `left_sum = 0`, `right_sum = 8`.

- $i = 0$: `left` $= 4/1 = 4$, `right` $= 4/3 = 1$; $\text{diff} = |4 - 1| = 3$; `best_index` $= 0$.
- $i = 1$: `left` $= 6/2 = 3$, `right` $= 2/2 = 1$; $\text{diff} = |3 - 1| = 2$; `best_index` $= 1$.
- $i = 2$: `left` $= 6/3 = 2$, `right` $= 2/1 = 2$; $\text{diff} = |2 - 2| = 0$; `best_index` $= 2$.
- $i = 3$: `left` $= 8/4 = 2$, `right` $= 0$; $\text{diff} = |2 - 0| = 2$.

**Output:** `2`

*Tracking min\_diff across candidate split positions.*

**Resources**

- **Time:** $O(n)$. One pass sums all elements and a second pass checks every split across the array of length n.
- **Space:** $O(1)$. Only scalar accumulators and index pointers are maintained during execution.

**Optimization**

Maintaining running prefix and suffix sums in scalar variables eliminates the O(n) auxiliary memory required by separate prefix and suffix arrays.

**Code in full**

> **What is the key takeaway of running sum partitioning?**
>
> Precomputing total sum transforms two-pass range sum queries into constant-space prefix and suffix transitions.

_Explanation source: [original post](https://leetcode.com/problems/minimum-average-difference/solutions/8638112/)_

```python
class Solution2256_MinimumAverageDifference_Approach1:
    def minimumAverageDifference(self, nums: list[int]) -> int:
        n = len(nums)
        right_sum = sum(nums)
        left_sum = 0
        min_diff = float('inf')
        best_index = 0

        for i in range(n):
            left_sum += nums[i]
            right_sum -= nums[i]

            left_avg = left_sum // (i + 1)
            right_avg = 0 if i == n - 1 else right_sum // (n - 1 - i)
            diff = abs(left_avg - right_avg)

            if diff < min_diff:
                min_diff = diff
                best_index = i

        return best_index
```

### 🐍 Python 2: ✅ One Step, One Number | Running Sum in O(1) Space | Beats 100% — [`Solution2256_MinimumAverageDifference_Approach2.py`](./Solution2256_MinimumAverageDifference_Approach2.py)

#### 📝 Explanation

The problem is pretty straightforward: just do what it says.

**Running Sum**

Summing both parts again for every index is too slow. But moving the index one step to the right only moves one number from the right part to the left part. So keep the sum of the left part, and the right part is the total minus it.

**Two Special Cases**

**Nothing on the right.**
At the last index the right part is empty, and its average must be 0. Its sum is 0 as well, so it is enough to divide by 1 instead of 0. That is what  does.

**Several minimums.**
We need the smallest index. The answer changes only when the difference is strictly smaller, so the first minimum stays.

**Complexity**

**Time** $$O(n)$$ and **Space** $$O(1)$$

**Pythonic Versions**

All differences in one comprehension, and  of the minimum is the first place where it occurs.

The answer is the index with the smallest difference, so ask  for it directly: on ties it returns the first one.

No loop at all: the averages are built from both ends the same way, and the empty right part is the 0 at the front.

**Bonus: NumPy | Beats 100%**

The same formula on whole arrays, and  also returns the first minimum.

_Explanation source: [original post](https://leetcode.com/problems/minimum-average-difference/solutions/8638165/)_

```python
class Solution2256_MinimumAverageDifference_Approach2:
    def minimumAverageDifference(self, nums: list[int]) -> int:
        n, total = len(nums), sum(nums)
        left, best, ans = 0, inf, 0
        for i, x in enumerate(nums):
            left += x
            diff = abs(left // (i + 1) - (total - left) // max(n - i - 1, 1))  # nothing on the right: 0 // 1 = 0
            if diff < best:
                best, ans = diff, i
        return ans
```

### 🐍 Python 3: God is Great 548 — [`Solution2256_MinimumAverageDifference_Approach3.py`](./Solution2256_MinimumAverageDifference_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-average-difference/solutions/8638268/)_

```python
class Solution2256_MinimumAverageDifference_Approach3:
    def minimumAverageDifference(self, nums: List[int]) -> int:

        sumEnd, sumFront, res, diff, n = 0, 0, 0, 1e9, len(nums)
        for num in nums:
            sumEnd += num

        for i in range(n):
            sumFront += nums[i]
            sumEnd -= nums[i]

            avg1 = sumEnd//(n-1-i) if i != n-1 else 0
            avg2 = sumFront//(i+1)

            if abs(avg1-avg2) < diff:
                diff = abs(avg1-avg2)
                res = i

        return res
```
