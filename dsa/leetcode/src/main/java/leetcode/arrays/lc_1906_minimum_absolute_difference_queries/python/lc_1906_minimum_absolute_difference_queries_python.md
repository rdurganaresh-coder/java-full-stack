[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1906 — Minimum Absolute Difference Queries (Python)

## 📖 Problem Statement

The **minimum absolute difference** of an array `a` is defined as the **minimum value** of `|a[i] - a[j]|`, where `0 <= i < j < a.length` and `a[i] != a[j]`. If all elements of `a` are the **same** , the minimum absolute difference is `-1`.

  * For example, the minimum absolute difference of the array `[5,_2_ ,_3_ ,7,2]` is `|2 - 3| = 1`. Note that it is not `0` because `a[i]` and `a[j]` must be different.



You are given an integer array `nums` and the array `queries` where `queries[i] = [l_i, r_i]`. For each query `i`, compute the **minimum absolute difference** of the **subarray** `nums[l_i...r_i]` containing the elements of `nums` between the **0-based** indices `l_i` and `r_i` (**inclusive**).

Return _an**array** _`ans` _where_ `ans[i]` _is the answer to the_ `i^th` _query_.

A **subarray** is a contiguous sequence of elements in an array.

The value of `|x|` is defined as:

  * `x` if `x >= 0`.
  * `-x` if `x < 0`.



**Example 1:**
    
    
    **Input:** nums = [1,3,4,8], queries = [[0,1],[1,2],[2,3],[0,3]]
    **Output:** [2,1,4,1]
    **Explanation:** The queries are processed as follows:
    - queries[0] = [0,1]: The subarray is [_1_ ,_3_] and the minimum absolute difference is |1-3| = 2.
    - queries[1] = [1,2]: The subarray is [_3_ ,_4_] and the minimum absolute difference is |3-4| = 1.
    - queries[2] = [2,3]: The subarray is [_4_ ,_8_] and the minimum absolute difference is |4-8| = 4.
    - queries[3] = [0,3]: The subarray is [1,_3_ ,_4_ ,8] and the minimum absolute difference is |3-4| = 1.
    

**Example 2:**
    
    
    **Input:** nums = [4,5,2,2,7,10], queries = [[2,3],[0,2],[0,5],[3,5]]
    **Output:** [-1,1,1,3]
    **Explanation:** The queries are processed as follows:
    - queries[0] = [2,3]: The subarray is [2,2] and the minimum absolute difference is -1 because all the
      elements are the same.
    - queries[1] = [0,2]: The subarray is [_4_ ,_5_ ,2] and the minimum absolute difference is |4-5| = 1.
    - queries[2] = [0,5]: The subarray is [_4_ ,_5_ ,2,2,7,10] and the minimum absolute difference is |4-5| = 1.
    - queries[3] = [3,5]: The subarray is [2,_7_ ,_10_] and the minimum absolute difference is |7-10| = 3.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 100`
  * `1 <= queries.length <= 2 * 10^4`
  * `0 <= l_i < r_i < nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1906_MinimumAbsoluteDifferenceQueries_Approach1_test.py`](../../../../../../test/python/arrays/lc_1906_minimum_absolute_difference_queries/Solution1906_MinimumAbsoluteDifferenceQueries_Approach1_test.py) · [`Solution1906_MinimumAbsoluteDifferenceQueries_Approach2_test.py`](../../../../../../test/python/arrays/lc_1906_minimum_absolute_difference_queries/Solution1906_MinimumAbsoluteDifferenceQueries_Approach2_test.py) · [`Solution1906_MinimumAbsoluteDifferenceQueries_Approach3_test.py`](../../../../../../test/python/arrays/lc_1906_minimum_absolute_difference_queries/Solution1906_MinimumAbsoluteDifferenceQueries_Approach3_test.py)

### 🐍 Python 1: ✅ Two Simple Lines of Code — [`Solution1906_MinimumAbsoluteDifferenceQueries_Approach1.py`](./Solution1906_MinimumAbsoluteDifferenceQueries_Approach1.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

**Code #1.1**

Time complexity: $$O(n*k)$$. Space complexity: $$O(n*k)$$.

**Code #1.2 - Unwrapped**

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference-queries/solutions/6535427/)_

```python
class Solution1906_MinimumAbsoluteDifferenceQueries_Approach1:
    def minDifference(self, a: List[int], q: List[List[int]]) -> List[int]:
        p = [*accumulate(a,lambda p,v:[z+(v==i) for i,z in enumerate(p)],initial=[0]*(max(a)+1))]
        return [-max(starmap(sub,pairwise(i for i,z in enumerate(map(sub,p[r+1],p[l])) if z)),default=1) for l,r in q]
```

### 🐍 Python 2: could not solve — [`Solution1906_MinimumAbsoluteDifferenceQueries_Approach2.py`](./Solution1906_MinimumAbsoluteDifferenceQueries_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
copied from discuss - this question is insane

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference-queries/solutions/8345963/)_

```python
class Solution1906_MinimumAbsoluteDifferenceQueries_Approach2:
    def minDifference(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        k = [Counter()]
        d = Counter()
        for e in nums:
            d[e] += 1
            k.append(d.copy())
        res = []
        for x, y in queries:
            temp = k[y + 1] - k[x]
            l = inf
            m = sorted(temp.keys())
            for i in range(1, len(temp)):
                l = min(l, m[i] - m[i - 1])
            if l == inf:
                res.append(-1)
            else:
                res.append(l)
        return res
```

### 🐍 Python 3: Easy Python Solution — [`Solution1906_MinimumAbsoluteDifferenceQueries_Approach3.py`](./Solution1906_MinimumAbsoluteDifferenceQueries_Approach3.py)

```python
from bisect import bisect_left, bisect_right

class Solution1906_MinimumAbsoluteDifferenceQueries_Approach3:
    def minDifference(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        occurence = {i: [] for i in range(1, 101)}

        for i, v in enumerate(nums):
            occurence[v].append(i)

        answer = []

        for s, e in queries:
            possible = []

            for i in range(1, 101):
                occ = occurence[i]
                left = bisect_left(occ, s, 0, len(occ))
                right = bisect_right(occ, e, 0, len(occ))
                if right - left >= 1:
                    possible.append(i)

            mini = float('inf')
            for i in range(1, len(possible)):
                mini = min(possible[i] - possible[i-1], mini)

            answer.append(mini if mini != float('inf') else -1)

        return answer
```
