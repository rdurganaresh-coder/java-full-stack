[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3551 — Minimum Swaps to Sort by Digit Sum (Python)

## 📖 Problem Statement

You are given an array `nums` of **distinct** positive integers. You need to sort the array in **increasing** order based on the sum of the digits of each number. If two numbers have the same digit sum, the **smaller** number appears first in the sorted order.

Return the **minimum** number of swaps required to rearrange `nums` into this sorted order.

A **swap** is defined as exchanging the values at two distinct positions in the array.

**Example 1:**

**Input:** nums = [37,100]

**Output:** 1

**Explanation:**

  * Compute the digit sum for each integer: `[3 + 7 = 10, 1 + 0 + 0 = 1] → [10, 1]`
  * Sort the integers based on digit sum: `[100, 37]`. Swap `37` with `100` to obtain the sorted order.
  * Thus, the minimum number of swaps required to rearrange `nums` is 1.



**Example 2:**

**Input:** nums = [22,14,33,7]

**Output:** 0

**Explanation:**

  * Compute the digit sum for each integer: `[2 + 2 = 4, 1 + 4 = 5, 3 + 3 = 6, 7 = 7] → [4, 5, 6, 7]`
  * Sort the integers based on digit sum: `[22, 14, 33, 7]`. The array is already sorted.
  * Thus, the minimum number of swaps required to rearrange `nums` is 0.



**Example 3:**

**Input:** nums = [18,43,34,16]

**Output:** 2

**Explanation:**

  * Compute the digit sum for each integer: `[1 + 8 = 9, 4 + 3 = 7, 3 + 4 = 7, 1 + 6 = 7] → [9, 7, 7, 7]`
  * Sort the integers based on digit sum: `[16, 34, 43, 18]`. Swap `18` with `16`, and swap `43` with `34` to obtain the sorted order.
  * Thus, the minimum number of swaps required to rearrange `nums` is 2.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `nums` consists of **distinct** positive integers.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3551_MinimumSwapsToSortByDigitSum_Approach1_test.py`](../../../../../../test/python/arrays/lc_3551_minimum_swaps_to_sort_by_digit_sum/Solution3551_MinimumSwapsToSortByDigitSum_Approach1_test.py) · [`Solution3551_MinimumSwapsToSortByDigitSum_Approach2_test.py`](../../../../../../test/python/arrays/lc_3551_minimum_swaps_to_sort_by_digit_sum/Solution3551_MinimumSwapsToSortByDigitSum_Approach2_test.py) · [`Solution3551_MinimumSwapsToSortByDigitSum_Approach3_test.py`](../../../../../../test/python/arrays/lc_3551_minimum_swaps_to_sort_by_digit_sum/Solution3551_MinimumSwapsToSortByDigitSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3551_MinimumSwapsToSortByDigitSum_Approach1.py`](./Solution3551_MinimumSwapsToSortByDigitSum_Approach1.py)

```python
class Solution3551_MinimumSwapsToSortByDigitSum_Approach1:
    def minSwaps(self, nums: List[int]) -> int:
        n = len(nums)
        digitSum = [0] * n
        for i, v in enumerate(nums):
            s = 0
            while v > 0:
                s += v % 10
                v //= 10
            digitSum[i] = s

        indices = list(range(n))
        indices.sort(key=lambda i: (digitSum[i], nums[i]))

        targetPos = [0] * n
        for pos, idx in enumerate(indices):
            targetPos[idx] = pos

        visited = [False] * n
        cycles = 0
        for i in range(n):
            if not visited[i]:
                cycles += 1
                j = i
                while not visited[j]:
                    visited[j] = True
                    j = targetPos[j]

        return n - cycles
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3551_MinimumSwapsToSortByDigitSum_Approach2.py`](./Solution3551_MinimumSwapsToSortByDigitSum_Approach2.py)

```python
class Solution3551_MinimumSwapsToSortByDigitSum_Approach2:
    def minSwaps(self, nums: List[int]) -> int:
        n = len(nums)
        digitSum = [0] * n
        for i, v in enumerate(nums):
            s = 0
            while v > 0:
                s += v % 10
                v //= 10
            digitSum[i] = s

        indices = list(range(n))
        indices.sort(key=lambda i: (digitSum[i], nums[i]))

        targetPos = [0] * n
        for pos, idx in enumerate(indices):
            targetPos[idx] = pos

        parent = list(range(n))
        components = n

        def find(x):
            if parent[x] != x:
                parent[x] = find(parent[x])
            return parent[x]

        for i in range(n):
            ri = find(i)
            rj = find(targetPos[i])
            if ri != rj:
                parent[ri] = rj
                components -= 1

        return n - components
```

### 🐍 Python 3: ✅ Send Every Value Home | Sort + Cycle Decomposition | O(nlogn) | Beats 100% — [`Solution3551_MinimumSwapsToSortByDigitSum_Approach3.py`](./Solution3551_MinimumSwapsToSortByDigitSum_Approach3.py)

#### 📝 Explanation

**Intuition**

First find where every value must end up: sort by the pair (digit sum, value). The value breaks ties, and since all values are distinct, each one gets exactly one .

Now draw an arrow from every position  to . Each position sends one arrow and receives one, so the arrows split into cycles:
- A value that is already home is a cycle of length $1$ and needs no swaps.
- In a cycle of length $L$, every swap sends one value home for good, and the last swap sends two values home at once, so the cycle takes $L - 1$ swaps.
- We can't do better: each swap raises the number of cycles by at most $1$, and the sorted array has $n$ cycles. Starting from $c$ cycles, we need at least $n - c$ swaps.

So the answer is $n - c$, and "send the value at  home" achieves it.

Example:

- Digit sums are , so the sorted order is :  first by digit sum, then  by value.
- , so the cycles are  and .
- Send  home to : , 1 swap.
- Send  home to , and  lands at  too: , 2 swaps.

Total:  ✅

**Approach: Sort + Cycle Decomposition | O(n log n)**

1. Sort the values by (digit sum, value) and save each value's final position in .
2. Build , the position where the value at  must go.
3. For each , while , swap the value at  with the one at  and count the swap.

Each swap sends one value home for good, so the loop makes at most  swaps in total.

**Complexity:** $O(n \log n)$ time for the sort, $O(n)$ space.

**Bonus: NumPy | Beats 100%**

The same algorithm, with the heavy work moved into C:
- A table of digit sums for  is built once, so each digit sum is two lookups: .
-  puts the digit sum above the value: . Values are below $2^{30}$, so sorting the keys sorts by (digit sum, value).
-  lists the indices in sorted order, and a second  gives each index its position in that list: exactly .
- The swap loop stays in plain Python on a list.

About x6-7 faster than the main solution.

**Cycles in NumPy Too**

Idea by [@Stefan Pochmann](/u/StefanPochmann):
- One  is enough.  is the  arrows reversed, and reversed arrows form the same cycles.
- Pointer doubling labels every position with the smallest index on its cycle.  takes what the jump target has seen, and  doubles the jump, so $\lceil \log_2 n \rceil$ rounds cover every cycle.
- Each cycle has exactly one position with , so the answer is $n$ minus that count.

About x2 faster than the first numpy.

_Explanation source: [original post](https://leetcode.com/problems/minimum-swaps-to-sort-by-digit-sum/solutions/8575948/)_

```python
class Solution3551_MinimumSwapsToSortByDigitSum_Approach3:
    def minSwaps(self, nums: List[int]) -> int:
        digit_sum = lambda x: sum(map(int, str(x)))
        rank = {x: k for k, x in enumerate(sorted(nums, key=lambda x: (digit_sum(x), x)))}  # final position of each value
        home = [rank[x] for x in nums]  # where the value at each position must go

        swaps = 0
        for i in range(len(home)):
            while home[i] != i:  # send the value at i home, take that spot's value in exchange
                j = home[i]
                home[i], home[j] = home[j], home[i]
                swaps += 1

        return swaps
```
