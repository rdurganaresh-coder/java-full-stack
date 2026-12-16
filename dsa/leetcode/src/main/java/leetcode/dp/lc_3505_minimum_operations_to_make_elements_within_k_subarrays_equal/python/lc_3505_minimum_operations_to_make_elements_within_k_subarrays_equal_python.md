[← Back to Dynamic Programming](../../README.md)

# 🧩 #3505 — Minimum Operations to Make Elements Within K Subarrays Equal (Python)

## 📖 Problem Statement

You are given an integer array `nums` and two integers, `x` and `k`. You can perform the following operation any number of times (**including zero**):

  * Increase or decrease any element of `nums` by 1.



Return the **minimum** number of operations needed to have **at least** `k` _non-overlapping subarrays_ of size **exactly** `x` in `nums`, where all elements within each subarray are equal.

**Example 1:**

**Input:** nums = [5,-2,1,3,7,3,6,4,-1], x = 3, k = 2

**Output:** 8

**Explanation:**

  * Use 3 operations to add 3 to `nums[1]` and use 2 operations to subtract 2 from `nums[3]`. The resulting array is `[5, 1, 1, 1, 7, 3, 6, 4, -1]`.
  * Use 1 operation to add 1 to `nums[5]` and use 2 operations to subtract 2 from `nums[6]`. The resulting array is `[5, 1, 1, 1, 7, 4, 4, 4, -1]`.
  * Now, all elements within each subarray `[1, 1, 1]` (from indices 1 to 3) and `[4, 4, 4]` (from indices 5 to 7) are equal. Since 8 total operations were used, 8 is the output.



**Example 2:**

**Input:** nums = [9,-2,-2,-2,1,5], x = 2, k = 2

**Output:** 3

**Explanation:**

  * Use 3 operations to subtract 3 from `nums[4]`. The resulting array is `[9, -2, -2, -2, -2, 5]`.
  * Now, all elements within each subarray `[-2, -2]` (from indices 1 to 2) and `[-2, -2]` (from indices 3 to 4) are equal. Since 3 operations were used, 3 is the output.



**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `-10^6 <= nums[i] <= 10^6`
  * `2 <= x <= nums.length`
  * `1 <= k <= 15`
  * `2 <= k * x <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1_test.py`](../../../../../../test/python/dp/lc_3505_minimum_operations_to_make_elements_within_k_subarrays_equal/Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1_test.py) · [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2_test.py`](../../../../../../test/python/dp/lc_3505_minimum_operations_to_make_elements_within_k_subarrays_equal/Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2_test.py) · [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3_test.py`](../../../../../../test/python/dp/lc_3505_minimum_operations_to_make_elements_within_k_subarrays_equal/Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1.py`](./Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1.py)

```python
class Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1:
    def minOperations(self, nums: List[int], x: int, k: int) -> int:
        n = len(nums)
        left, right = [], []
        delayed = defaultdict(int)
        left_size = right_size = 0
        sum_l = sum_r = 0
        ops = [0] * n

        def prune(h: List[int], sign: int) -> None:
            while h and delayed[sign * h[0]]:
                delayed[sign * h[0]] -= 1
                heappop(h)

        def balance() -> None:
            nonlocal left_size, right_size, sum_l, sum_r
            if left_size > right_size + 1:
                num = -heappop(left)
                heappush(right, num)
                sum_r += num
                sum_l -= num
                right_size += 1
                left_size -= 1
                prune(left, -1)
            elif right_size > left_size:
                num = heappop(right)
                heappush(left, -num)
                sum_l += num
                sum_r -= num
                left_size += 1
                right_size -= 1
                prune(right, 1)

        for i, num in enumerate(nums):
            if not left or num <= -left[0]:
                heappush(left, -num)
                left_size += 1
                sum_l += num
            else:
                heappush(right, num)
                right_size += 1
                sum_r += num
            balance()
            if i >= x:
                num = nums[i - x]
                delayed[num] += 1
                if num <= -left[0]:
                    left_size -= 1
                    sum_l -= num
                    if num == -left[0]:
                        prune(left, -1)
                else:
                    right_size -= 1
                    sum_r -= num
                    if num == right[0]:
                        prune(right, 1)
                balance()
            if i >= x - 1:
                mid = -left[0]
                ops[i] = sum_r - sum_l + mid * (left_size - right_size)

        dp = [[0] + [inf] * k for _ in range(n)]
        for j in range(1, k + 1):
            if j == 1:
                dp[x - 1][j] = ops[x - 1]
            else:
                dp[j * x - 1][j] = dp[(j - 1) * x - 1][j - 1] + ops[j * x - 1]
        for j in range(1, k + 1):
            for i in range(j * x, n):
                dp[i][j] = min(dp[i - x][j - 1] + ops[i], dp[i - 1][j])
        return dp[n - 1][k]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2.py`](./Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2.py)

```python
class Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2:
    def minOperations(self, nums: List[int], x: int, k: int) -> int:
        n = len(nums)
        left, right = SortedList(), SortedList()
        sum_l = sum_r = 0
        ops = [0] * n

        for i, value in enumerate(nums):
            if not left or value <= left[-1]:
                left.add(value)
                sum_l += value
            else:
                right.add(value)
                sum_r += value
            if i >= x:
                value = nums[i - x]
                if value in left:
                    left.remove(value)
                    sum_l -= value
                else:
                    right.remove(value)
                    sum_r -= value
            if len(left) > len(right) + 1:
                value = left.pop()
                right.add(value)
                sum_l -= value
                sum_r += value
            elif len(left) < len(right):
                value = right.pop(0)
                left.add(value)
                sum_l += value
                sum_r -= value
            if i >= x - 1:
                mid = left[-1]
                ops[i] = mid * len(left) - sum_l + sum_r - mid * len(right)

        pre = [0] * (n + 1)
        cur = [inf] * (n + 1)
        for j in range(1, k + 1):
            for i in range(n + 1):
                cur[i] = inf
            for i in range(j * x, n + 1):
                cur[i] = min(cur[i - 1], pre[i - x] + ops[i - 1])
            pre, cur = cur, pre
        return pre[n]
```

### 🐍 Python 3: ✅ The Median Strikes Back | Sliding Median + DP | Beats 100% — [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3.py`](./Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3.py)

#### 📝 Explanation

**Intuition**

Two steps: find the cost of every window of size , then pick the cheapest  that don't overlap.

**A pair costs its gap.** Making two values equal takes at least the distance between them, and any target between them reaches exactly that.

**Pair a window from the outside in.** Sort it, then pair the smallest value with the largest, the second smallest with the second largest, and so on. The median sits between every pair, so each pair pays only its gap. In an odd window the middle value is the median, so it pays nothing.

These are the two windows Example 1 picks: . Choosing the median is the result from [Part II](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/solutions/8598028/all-you-need-is-the-median-proof-sort-on-a7a3/), now inside every window.

**So a window costs its larger half minus its smaller half.**
$$\text{cost} = (\text{sum of the } h \text{ largest}) - (\text{sum of the } h \text{ smallest}), \qquad h = \lfloor x / 2 \rfloor$$

**Only the smaller half needs a sum.** Track , the sum of the  smallest values. The larger half is the window's total minus , minus the middle value when  is odd.

**Sliding changes only the boundary.** Each step right adds one value and removes one, so  changes in only two cases. With  the low half is just the smallest value.

If the new value is smaller than the largest value of the low half, it takes that value's place:

If the leaving value was in the low half, the smallest value of the high half moves down:

**Picking  windows is a DP over prefixes.** Costs are never negative, so "at least " means exactly .

Let  be the cheapest way to fit  windows into the first  elements. Either element  is left out, or a window ends there and the other  fit before it:
$$\text{best}_j[i] = \min\left(\text{best}_j[i-1],\ \text{best}_{j-1}[i-x] + \text{cost}[i-x]\right)$$

Each layer is a running minimum of the previous layer shifted by  plus the costs, built  times.

**The DP keeps one layer.**  starts as zeros, for no windows yet. Each of the  passes builds  copies of , then  for every start : a window on  after the best placement inside .  turns that into a running minimum. After  passes,  is the answer.

**Approach**

There is a lot of code so I will explain it step by step following the intuition:  finds the cost of one window at a time, and the DP picks  of them.

** sorts the first window.**

 is the size of each half, and  is  when the window has a middle value.  is the sum of the low half,  the sum of the whole window. In sorted order,  is the largest value of the low half and  is the one right after it.

** reads both halves off the boundary.**

The larger half is , minus the middle value if there is one. Subtracting  once more gives the larger half minus the smaller half. For  that's .

** adds the new value first.**

If  is smaller than the largest value of the low half, it takes that value's place, so  gains  and loses . Otherwise  goes into the high half and  stays the same. In , , so  goes from  to .

**Then it removes the old value.**

If  is in the low half,  moves down to fill its place, so  loses  and gains . In , , so  moves down and  goes from  to . When  equals the boundary value, it doesn't matter which copy is removed, because the sums are the same.

Each  reads the boundary just before its own change. Then  is updated and  returns the new cost.

** finds every window's cost in one line.**

 pairs each leaving value with the entering one, so  is the cost of .

**Then DP adds one window per pass.**

-  starts as zeros, because placing no windows costs nothing.
-  places a window on  after the best placement inside . That candidate belongs at index , which is why  copies of  come first: no window fits in fewer than  elements.
-  takes a running minimum, so  can also leave element  uncovered and keep .

After  passes,  covers the whole array.

**Complexity**

**Time $$O(n \log x + nk)$$**
Each of the  slides is one add, one remove and a few lookups by position in a  of about  values,  each. The DP makes  passes over  values.

**Space $$O(n)$$**
The costs and one DP layer take , and the window holds  values.

--------

**Bonus: numpy | every window at once | Beats 100%**

**No sliding, every window at once.** numpy is fast when one step runs on all windows together, so each window is asked directly for  and its middle value.

**A wavelet matrix answers that.** Replace the values by their ranks . Then, bit by bit from the top, move the -bit values to the front, keeping their order, and store their running counts and sums.

**Each window walks down the bits.** At each bit, its -bit values are all smaller than its -bit values. If the value we want is among them, go left. Otherwise add their sum to  and go right. After the last bit, the window points at its middle value.

- Time: $$O(n \log n + nk)$$, with  vectorized passes to build and to walk, plus  for the DP
- Space: $$O(n \log n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-elements-within-k-subarrays-equal/solutions/8600940/)_

```python
class Window:
    """A sorted window that keeps the sum of its h = x // 2 smallest values."""

    def __init__(self, values):
        self.h, self.odd = len(values) // 2, len(values) & 1
        self.sorted = SortedList(values)
        self.low, self.total = sum(self.sorted[:self.h]), sum(values)

    @property
    def cost(self):  # larger half minus smaller half
        return self.total - 2 * self.low - self.odd * self.sorted[self.h]

    def slide(self, out, new):
        s, h = self.sorted, self.h
        if new < s[h - 1]:  # new joins the h smallest and pushes their largest up
            self.low += new - s[h - 1]
        s.add(new)
        if out <= s[h - 1]:  # out was among the h smallest: the next value moves down
            self.low += s[h] - out
        s.remove(out)
        self.total += new - out
        return self.cost


class Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3:
    def minOperations(self, nums: List[int], x: int, k: int) -> int:
        win = Window(nums[:x])
        cost = [win.cost] + [win.slide(out, new) for out, new in zip(nums, nums[x:])]
        best = [0] * (len(nums) + 1)  # best[i]: min ops for the windows placed so far inside nums[:i]
        for _ in range(k):
            best = list(accumulate([inf] * x + [b + c for b, c in zip(best, cost)], min))
        return best[-1]
```
