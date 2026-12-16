[← Back to Trees & Tries](../../README.md)

# 🧩 #2913 — Subarrays Distinct Element Sum of Squares I (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

The **distinct count** of a subarray of `nums` is defined as:

  * Let `nums[i..j]` be a subarray of `nums` consisting of all the indices from `i` to `j` such that `0 <= i <= j < nums.length`. Then the number of distinct values in `nums[i..j]` is called the distinct count of `nums[i..j]`.



Return _the sum of the**squares** of **distinct counts** of all subarrays of _`nums`.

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
    
    
    **Input:** nums = [1,1]
    **Output:** 3
    **Explanation:** Three possible subarrays are:
    [1]: 1 distinct value
    [1]: 1 distinct value
    [1,1]: 1 distinct value
    The sum of the squares of the distinct counts in all subarrays is equal to 1^2 + 1^2 + 1^2 = 3.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1_test.py`](../../../../../../test/python/trees/lc_2913_subarrays_distinct_element_sum_of_squares_i/Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1_test.py) · [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2_test.py`](../../../../../../test/python/trees/lc_2913_subarrays_distinct_element_sum_of_squares_i/Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2_test.py) · [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3_test.py`](../../../../../../test/python/trees/lc_2913_subarrays_distinct_element_sum_of_squares_i/Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1.py`](./Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1.py)

```python
class Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1:
    def sumCounts(self, nums: List[int]) -> int:
        n = len(nums)
        res = 0
        for i in range(n):
            s = set()
            for j in range(i, n):
                s.add(nums[j])
                res += len(s) * len(s)
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2.py`](./Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2.py)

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
        if index < 0:
            raise ValueError("index must be a positive integer")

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


class Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2:
    def sumCounts(self, A: List[int]) -> int:
        n = len(A)
        res = cur = 0
        bit = BIT(n + 10)
        seen = {}
        mod = 10**9 + 7
        for i, a in enumerate(A):
            j = seen.get(a, -1) + 1
            cur += bit.query(j, i) * 2 + i - j + 1
            res += cur
            bit.add(j, i, 1)
            seen[a] = i
        return res % mod
```

### 🐍 Python 3: 2C++& 1 Python — [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3.py`](./Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Not only massive downvotes but also ongoing harassment and public humiliation. Should I continue to post solutions?
===
This problem is solved by using bitset & 2-pointer method.

There are exactly $\frac{n(n-1)}{2}$ subarrays.  Use 2 pointers l, r to identify each subarray `nums[l...r]`; Use bitset `seen` to identify each distinct x in `nums[l...r]`.

There is no bitset in standard Python; so a bitmask version is implemented.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `seen` as `static bitset<101>`
2. declare `n=nums.size(), ans=0`
3. Proceed the  double loop as follows:

4. A C++ bitmask variant using `__uint128_t` is done
5. Python code is implemented in a similar way
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n^2)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(101)$
**Code C++ 0ms**

**C++ bitmask|0ms**

**Python code**

```

_Explanation source: [original post](https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-i/solutions/8573254/)_

```python
class Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3:
    def sumCounts(self, nums: List[int]) -> int:
        n, ans=len(nums), 0
        for l in range(n):
            seen, cnt=0, 0
            for x in nums[l:]:
                cnt+=((seen>>x)&1)==0
                seen|=(1<<x)
                ans+=cnt*cnt
        return ans
```
