[← Back to Trees & Tries](../../README.md)

# 🧩 #2916 — Subarrays Distinct Element Sum of Squares II (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

The **distinct count** of a subarray of `nums` is defined as:

  * Let `nums[i..j]` be a subarray of `nums` consisting of all the indices from `i` to `j` such that `0 <= i <= j < nums.length`. Then the number of distinct values in `nums[i..j]` is called the distinct count of `nums[i..j]`.



Return _the sum of the**squares** of **distinct counts** of all subarrays of _`nums`.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,2,1]
    **Output:** 15
    **Explanation:** Six possible subarrays are:
    [1]: 1 distinct value
    [2]: 1 distinct value
    [1]: 1 distinct value
    [1,2]: 2 distinct values
    [2,1]: 2 distinct values
    [1,2,1]: 2 distinct values
    The sum of the squares of the distinct counts in all subarrays is equal to 1^2 + 1^2 + 1^2 + 2^2 + 2^2 + 2^2 = 15.
    

**Example 2:**
    
    
    **Input:** nums = [2,2]
    **Output:** 3
    **Explanation:** Three possible subarrays are:
    [2]: 1 distinct value
    [2]: 1 distinct value
    [2,2]: 1 distinct value
    The sum of the squares of the distinct counts in all subarrays is equal to 1^2 + 1^2 + 1^2 = 3.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1_test.py`](../../../../../../test/python/trees/lc_2916_subarrays_distinct_element_sum_of_squares_ii/Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1_test.py) · [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2_test.py`](../../../../../../test/python/trees/lc_2916_subarrays_distinct_element_sum_of_squares_ii/Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2_test.py) · [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3_test.py`](../../../../../../test/python/trees/lc_2916_subarrays_distinct_element_sum_of_squares_ii/Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1.py`](./Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1.py)

```python
class BIT:
    def __init__(self, n: int):
        self.size = n
        self._tree1 = defaultdict(int)
        self._tree2 = defaultdict(int)

    def _lowbit(self, index: int) -> int:
        return index & -index

    def add(self, left: int, right: int, delta: int) -> None:
        self._add(left, delta)
        self._add(right + 1, -delta)

    def query(self, left: int, right: int) -> int:
        return self._query(right) - self._query(left - 1)

    def _add(self, index: int, delta: int) -> None:
        index += 1
        rawIndex = index
        while index <= self.size:
            self._tree1[index] += delta
            self._tree2[index] += (rawIndex - 1) * delta
            index += self._lowbit(index)

    def _query(self, index: int) -> int:
        index += 1
        if index > self.size:
            index = self.size

        rawIndex = index
        res = 0
        while index > 0:
            res += rawIndex * self._tree1[index] - self._tree2[index]
            index -= self._lowbit(index)
        return res


class Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1:
    def sumCounts(self, A: List[int]) -> int:
        n = len(A)
        res = cur = 0
        bit = BIT(n + 10)
        seen = {}
        mod = 10**9 + 7
        for i, a in enumerate(A):
            j = seen.get(a, -1) + 1
            cur = (cur + bit.query(j, i) * 2 + i - j + 1) % mod
            res = (res + cur) % mod
            bit.add(j, i, 1)
            seen[a] = i
        return res
```

### 🐍 Python 2: ✅ Snowball Subarrays II | Fenwick Tree | O(nlogn) Explained | Beats 100% — [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2.py`](./Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2.py)

#### 📝 Explanation

[Part I](https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-i/solutions/8573352/snowball-subarrays-grow-right-square-the-gh7k/)

**Intuition**

With $n = 10^5$ there are $5 \cdot 10^9$ subarrays, so we can't visit them one by one. Instead, fix the end  and let $S(R)$ be the sum of $d^2$ over all subarrays ending at . The answer is $S(0) + S(1) + \dots + S(n - 1)$, and each $S$ is the previous one plus a small gain, like a snowball.

Move the end to  and let  be the previous index of  ( if none). Starts at or before  already contain , so they don't change. Every start in  gains a new value, so its $d^2$ grows by $(d + 1)^2 - d^2 = 2d + 1$:
- With no repeats in between, those starts had $d = 0, 1, 2, \dots$, so the gain is $1 + 3 + 5 + \dots = (r - p)^2$.
- Each repeat in between whose previous copy  is also after  lowers $d$ for the $q - p$ starts in , so it takes off $2(q - p)$.
- The gain stays in $S$ for every end from  to , so it counts $n - r$ times.

$ans = \sum_r (n - r)\left[(r - p)^2 - 2\sum_{q > p}(q - p)\right]$

Example: ,
- , : gain $1^2 = 1$, counted 4 times →
- , : gain $2^2 = 4$, counted 3 times →
- , : gain $1^2 = 1$, counted 2 times →
- , : the repeated  has its previous copy at , so the gain is $3^2 - 2 \cdot (1 - 0) = 7$, counted once → . Check: starts  had $d = 1, 1, 0$, so they gain $3 + 3 + 1 = 7$.

Total:  ✅

**Approach: Fenwick Tree | O(n log n)**

The inner sum is $s - p \cdot c$, where  and  are the count and sum of the stored previous copies . Two Fenwick trees give both in $O(\log n)$:
- Cell  holds the sum of the last  boxes up to .
- A prefix sum walks , e.g. .
- An insert walks , e.g. .

Each  goes into box , so "greater than " is the prefix .  lands past the end, so it's never stored.

For each :
1. Find , the previous index of .
2. Read  and  from boxes .
3. Add $(n - r)\left[(r - p)^2 - 2(s - p \cdot c)\right]$ to the answer.
4. Insert  and save  as the last index of .

**Complexity:** $O(n \log n)$ time, $O(n)$ space.

_Explanation source: [original post](https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-ii/solutions/8574693/)_

```python
class Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2:
    def sumCounts(self, nums: List[int]) -> int:
        n = len(nums)
        cnt, tot = [0] * (n + 1), [0] * (n + 1)  # Fenwick trees over previous-copy positions, stored right to left
        last, ans = {}, 0
        for r, x in enumerate(nums):
            p = last.get(x, -1)
            c = s = 0
            i = n - p - 1  # boxes 1..n-p-1 hold the positions > p
            while i:
                c += cnt[i]
                s += tot[i]
                i -= i & -i
            ans += (n - r) * ((r - p) ** 2 - 2 * (s - p * c))
            i = n - p  # insert p; p = -1 lands past the end and is skipped
            while i <= n:
                cnt[i] += 1
                tot[i] += p
                i += i & -i
            last[x] = r
        return ans % (10**9 + 7)
```

### 🐍 Python 3: God is Great 495 — [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3.py`](./Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-ii/solutions/8574542/)_

```python
MOD = 1_000_000_007


class SegmentTreeNode:
    def __init__(self, lo, hi) -> None:
        self.lo = lo
        self.hi = hi
        self.val = 0
        self.lazy = 0
        if lo + 1 < hi:
            mid = (lo + hi) // 2
            self.left = SegmentTreeNode(lo, mid)
            self.right = SegmentTreeNode(mid, hi)

    def update(self, val):
        self.lazy += val
        self.val += val * (self.hi - self.lo)

    def query(self, lo, hi):
        if self.lo >= lo and self.hi <= hi:
            res = self.val
            self.update(1)
            return res
        mid = (self.lo + self.hi) // 2
        res = 0
        self.left.update(self.lazy)
        self.right.update(self.lazy)
        self.lazy = 0
        if lo < mid:
            res += self.left.query(lo, hi)
        if hi > mid:
            res += self.right.query(lo, hi)
        self.val = self.left.val + self.right.val
        return res


class Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3:
    def sumCounts(self, nums: list[int]) -> int:
        last_idx_dict = {}
        segment_tree = SegmentTreeNode(0, len(nums))
        res = 0
        curr_res = 0
        for i, num in enumerate(nums):
            last_idx = last_idx_dict.get(num, -1) + 1
            curr_res = (
                curr_res + i - last_idx + 1 + 2 * segment_tree.query(last_idx, i + 1)
            ) % MOD
            res += curr_res
            last_idx_dict[num] = i
        return res % MOD
```
