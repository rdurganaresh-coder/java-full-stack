[← Back to Dynamic Programming](../../README.md)

# 🧩 #3489 — Zero Array Transformation IV (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and a 2D array `queries`, where `queries[i] = [l_i, r_i, val_i]`.

Each `queries[i]` represents the following action on `nums`:

  * Select a subset of indices in the range `[l_i, r_i]` from `nums`.
  * Decrement the value at each selected index by **exactly** `val_i`.



A **Zero Array** is an array with all its elements equal to 0.

Return the **minimum** possible **non-negative** value of `k`, such that after processing the first `k` queries in **sequence** , `nums` becomes a **Zero Array**. If no such `k` exists, return -1.

**Example 1:**

**Input:** nums = [2,0,2], queries = [[0,2,1],[0,2,1],[1,1,3]]

**Output:** 2

**Explanation:**

  * **For query 0 (l = 0, r = 2, val = 1):**
    * Decrement the values at indices `[0, 2]` by 1.
    * The array will become `[1, 0, 1]`.
  * **For query 1 (l = 0, r = 2, val = 1):**
    * Decrement the values at indices `[0, 2]` by 1.
    * The array will become `[0, 0, 0]`, which is a Zero Array. Therefore, the minimum value of `k` is 2.



**Example 2:**

**Input:** nums = [4,3,2,1], queries = [[1,3,2],[0,2,1]]

**Output:** -1

**Explanation:**

It is impossible to make nums a Zero Array even after all the queries.

**Example 3:**

**Input:** nums = [1,2,3,2,1], queries = [[0,1,1],[1,2,1],[2,3,2],[3,4,1],[4,4,1]]

**Output:** 4

**Explanation:**

  * **For query 0 (l = 0, r = 1, val = 1):**
    * Decrement the values at indices `[0, 1]` by `1`.
    * The array will become `[0, 1, 3, 2, 1]`.
  * **For query 1 (l = 1, r = 2, val = 1):**
    * Decrement the values at indices `[1, 2]` by 1.
    * The array will become `[0, 0, 2, 2, 1]`.
  * **For query 2 (l = 2, r = 3, val = 2):**
    * Decrement the values at indices `[2, 3]` by 2.
    * The array will become `[0, 0, 0, 0, 1]`.
  * **For query 3 (l = 3, r = 4, val = 1):**
    * Decrement the value at index 4 by 1.
    * The array will become `[0, 0, 0, 0, 0]`. Therefore, the minimum value of `k` is 4.



**Example 4:**

**Input:** nums = [1,2,3,2,6], queries = [[0,1,1],[0,2,1],[1,4,2],[4,4,4],[3,4,1],[4,4,5]]

**Output:** 4

**Constraints:**

  * `1 <= nums.length <= 10`
  * `0 <= nums[i] <= 1000`
  * `1 <= queries.length <= 1000`
  * `queries[i] = [l_i, r_i, val_i]`
  * `0 <= l_i <= r_i < nums.length`
  * `1 <= val_i <= 10`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3489_ZeroArrayTransformationIv_Approach1_test.py`](../../../../../../test/python/dp/lc_3489_zero_array_transformation_iv/Solution3489_ZeroArrayTransformationIv_Approach1_test.py) · [`Solution3489_ZeroArrayTransformationIv_Approach2_test.py`](../../../../../../test/python/dp/lc_3489_zero_array_transformation_iv/Solution3489_ZeroArrayTransformationIv_Approach2_test.py) · [`Solution3489_ZeroArrayTransformationIv_Approach3_test.py`](../../../../../../test/python/dp/lc_3489_zero_array_transformation_iv/Solution3489_ZeroArrayTransformationIv_Approach3_test.py)

### 🐍 Python 1: Python3 || 14 lines, iteration || T/S: 98% / 87% — [`Solution3489_ZeroArrayTransformationIv_Approach1.py`](./Solution3489_ZeroArrayTransformationIv_Approach1.py)

#### 📝 Explanation

Here's the intuition:
- We iterate through `num`, determining whether each element can be zeroed; we do this by applying each query until either a) the element is exactly zero or b) we exhaust the queries.

- If we can zero each element of `nums`, we keep track of the max number of queries required and return that integer as the answer.
- If we exhaust the queries without zeroing any of the elements, we break the iteration and return -1 as the answer

[https://leetcode.com/problems/zero-array-transformation-iv/submissions/1578297233/](https://leetcode.com/problems/zero-array-transformation-iv/submissions/1578297233/)

I could be wrong, but I think that time complexity is *O*(*NQ*) and space complexity is *O*(*NQ*), in which *N* ~ `len(nums)` and *Q* ~ `len(queries).

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-iv/solutions/6552802/)_

```python
class Solution3489_ZeroArrayTransformationIv_Approach1:
    def minZeroArray(self, nums: List[int], queries: List[List[int]]) -> int:

        if max(nums) == 0: return 0    
        ans = -1

        for idx, num in enumerate(nums):
            cnts = {num}

            for pos, (beg, end, val) in enumerate(queries):
                if beg <= idx <= end:
                    shift = {x - val for x in cnts if x >= val}
                    cnts|= shift

                if 0 in cnts:
                    ans = max(ans, pos + 1)
                    break

            if 0 not in cnts:
                return -1

        return ans
```

### 🐍 Python 2: [Java/Python 3] 🔥Subset sums bottom-up iterative version of dp. — [`Solution3489_ZeroArrayTransformationIv_Approach2.py`](./Solution3489_ZeroArrayTransformationIv_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Build all subset sums for each item in `nums` during traversal of `queries`. Once all items in `nums` are contained in the corresponding subset sums, we found a solution; otherwise return `-1`.
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
`O(q * 2 ^ n)`
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
`O(q * 2 ^ n)`
where `q = queries.length`, `n = nums.length`.

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-iv/solutions/6541515/)_

```python
class Solution3489_ZeroArrayTransformationIv_Approach2:
    def minZeroArray(self, nums: List[int], queries: List[List[int]]) -> int:
        subset_sums = [{0} for _ in range(len(nums))]
        for k, (l, r, v) in enumerate(queries):
            if all(x in st for x, st in zip(nums, subset_sums)):
                return k
            for i in range(l, r + 1):
                sums = []
                for x in subset_sums[i]:
                    sums.append(x + v)
                subset_sums[i].update(sums)
        return len(queries) if all(x in st for x, st in zip(nums, subset_sums)) else -1
```

### 🐍 Python 3: DP, Bitmask, Beats 100% — [`Solution3489_ZeroArrayTransformationIv_Approach3.py`](./Solution3489_ZeroArrayTransformationIv_Approach3.py)

#### 📝 Explanation

**Intuition**

DP with bit masking to determine the minimum number of queries required to transform the nums array into a Zero Array

**Approach**

`dp` starts as `[1] * n`, meaning each element can achieve a decrement of `0` initially (since the `0`-th bit is set).

For each query `[l, r, val]`, iterate over indices `j` from `l` to `r`.
Update Bitmask: `dp[j] |= dp[j] << val` combines existing possibilities (not using the current query) with new possibilities (using the current query's `val`).
Apply Mask: If `nums[j] > 0`, mask `dp[j]` to keep only bits up to `nums[j]`, ensuring we don't track impossible decrements.

After each query, check if all elements can reach their required decrement (i.e., the bit at position `nums[j]` is set in `dp[j]`). If true, return the current query index `+ 1`.

**Complexity**

- Time complexity:
$$\mathcal{O}(n~q)$$, where $n$ for length of `nums` and $q$ for length of `queries`

- Space complexity:
$$\mathcal{O}(n)$$, to store the `dp` table

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-iv/solutions/6542235/)_

```python
class Solution3489_ZeroArrayTransformationIv_Approach3:
    def minZeroArray(self, nums: List[int], queries: List[List[int]]) -> int:
        if all(num == 0 for num in nums):
            return 0        
        n = len(nums)
        dp = [1] * n
        for i, (l, r, val) in enumerate(queries):
            for j in range(l, r + 1):
                dp[j] |= dp[j] << val
                if nums[j] > 0:
                    dp[j] &= (1 << (nums[j] + 1)) - 1
            if all(((dp[j] >> nums[j]) & 1) for j in range(n)):
                return i + 1
        return -1
```
