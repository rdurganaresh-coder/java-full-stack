[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #985 — Sum of Even Numbers After Queries (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an array `queries` where `queries[i] = [val_i, index_i]`.

For each query `i`, first, apply `nums[index_i] = nums[index_i] + val_i`, then print the sum of the even values of `nums`.

Return _an integer array_`answer` _where_`answer[i]`_is the answer to the_`i^th` _query_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4], queries = [[1,0],[-3,1],[-4,0],[2,3]]
    **Output:** [8,6,2,4]
    **Explanation:** At the beginning, the array is [1,2,3,4].
    After adding 1 to nums[0], the array is [2,2,3,4], and the sum of even values is 2 + 2 + 4 = 8.
    After adding -3 to nums[1], the array is [2,-1,3,4], and the sum of even values is 2 + 4 = 6.
    After adding -4 to nums[0], the array is [-2,-1,3,4], and the sum of even values is -2 + 4 = 2.
    After adding 2 to nums[3], the array is [-2,-1,3,6], and the sum of even values is -2 + 6 = 4.
    

**Example 2:**
    
    
    **Input:** nums = [1], queries = [[4,0]]
    **Output:** [0]
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^4 <= nums[i] <= 10^4`
  * `1 <= queries.length <= 10^4`
  * `-10^4 <= val_i <= 10^4`
  * `0 <= index_i < nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0985_SumOfEvenNumbersAfterQueries_Approach1_test.py`](../../../../../../test/python/arrays/lc_0985_sum_of_even_numbers_after_queries/Solution0985_SumOfEvenNumbersAfterQueries_Approach1_test.py) · [`Solution0985_SumOfEvenNumbersAfterQueries_Approach2_test.py`](../../../../../../test/python/arrays/lc_0985_sum_of_even_numbers_after_queries/Solution0985_SumOfEvenNumbersAfterQueries_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0985_SumOfEvenNumbersAfterQueries_Approach1.py`](./Solution0985_SumOfEvenNumbersAfterQueries_Approach1.py)

```python
class Solution0985_SumOfEvenNumbersAfterQueries_Approach1(object):
    def sumEvenAfterQueries(self, A, queries):
        S = sum(x for x in A if x % 2 == 0)
        ans = []

        for x, k in queries:
            if A[k] % 2 == 0: S -= A[k]
            A[k] += x
            if A[k] % 2 == 0: S += A[k]
            ans.append(S)

        return ans
```

### 🐍 Python 2: Maintain the Even Sum | C++ Java Python JS — [`Solution0985_SumOfEvenNumbersAfterQueries_Approach2.py`](./Solution0985_SumOfEvenNumbersAfterQueries_Approach2.py)

#### 📝 Explanation

**Intuition**

**A query touches only one number, so only that number can change the even sum.** Recomputing the whole sum each time is wasted work.

Keep the even sum as a running total. Before the update, take the old value out if it was even; after the update, put the new value in if it is even.

**Approach**

Add up the even numbers once. For each query `[val, index]`: if `nums[index]` is even, subtract it; add `val`; if the result is even, add it. Record the sum.

For `nums = [1,2,3,4]` the even sum starts at 6. The queries give `1 -> 2` (add 2: 8), `2 -> -1` (remove 2: 6), `2 -> -2` (remove 2, add -2: 2) and `4 -> 6` (remove 4, add 6: 4). The answer is **[8,6,2,4]**.

*Do negative numbers break the parity check?* No. In C++, `-2 % 2` is `0` and `-1 % 2` is `-1`, so `x % 2 == 0` still means "even" for negative values.

**Complexity**

- Time complexity: $O(n + q)$ -- one pass to start, $O(1)$ per query
- Space complexity: $O(1)$ extra, apart from the answer

_Explanation source: [original post](https://leetcode.com/problems/sum-of-even-numbers-after-queries/solutions/8563477/)_

```python
class Solution0985_SumOfEvenNumbersAfterQueries_Approach2:
    def sumEvenAfterQueries(
        self, nums: List[int], queries: List[List[int]]
    ) -> List[int]:
        n, m = len(nums), len(queries)
        es = 0
        ans = [0] * m
        for i in range(n):
            if nums[i] % 2 == 0:
                es += nums[i]
        for i in range(m):
            x = nums[queries[i][1]]
            nums[queries[i][1]] += queries[i][0]
            if x % 2 == 0:
                es -= x
            if nums[queries[i][1]] % 2 == 0:
                es += nums[queries[i][1]]
            ans[i] = es
        return ans
```
