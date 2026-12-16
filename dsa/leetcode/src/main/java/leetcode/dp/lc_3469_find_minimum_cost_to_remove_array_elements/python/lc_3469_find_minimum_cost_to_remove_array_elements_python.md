[← Back to Dynamic Programming](../../README.md)

# 🧩 #3469 — Find Minimum Cost to Remove Array Elements (Python)

## 📖 Problem Statement

You are given an integer array `nums`. Your task is to remove **all elements** from the array by performing one of the following operations at each step until `nums` is empty:

  * Choose any two elements from the first three elements of `nums` and remove them. The cost of this operation is the **maximum** of the two elements removed.
  * If fewer than three elements remain in `nums`, remove all the remaining elements in a single operation. The cost of this operation is the **maximum** of the remaining elements.



Return the **minimum** cost required to remove all the elements.

**Example 1:**

**Input:** nums = [6,2,8,4]

**Output:** 12

**Explanation:**

Initially, `nums = [6, 2, 8, 4]`.

  * In the first operation, remove `nums[0] = 6` and `nums[2] = 8` with a cost of `max(6, 8) = 8`. Now, `nums = [2, 4]`.
  * In the second operation, remove the remaining elements with a cost of `max(2, 4) = 4`.



The cost to remove all elements is `8 + 4 = 12`. This is the minimum cost to remove all elements in `nums`. Hence, the output is 12.

**Example 2:**

**Input:** nums = [2,1,3,3]

**Output:** 5

**Explanation:**

Initially, `nums = [2, 1, 3, 3]`.

  * In the first operation, remove `nums[0] = 2` and `nums[1] = 1` with a cost of `max(2, 1) = 2`. Now, `nums = [3, 3]`.
  * In the second operation remove the remaining elements with a cost of `max(3, 3) = 3`.



The cost to remove all elements is `2 + 3 = 5`. This is the minimum cost to remove all elements in `nums`. Hence, the output is 5.

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach1_test.py`](../../../../../../test/python/dp/lc_3469_find_minimum_cost_to_remove_array_elements/Solution3469_FindMinimumCostToRemoveArrayElements_Approach1_test.py) · [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach2_test.py`](../../../../../../test/python/dp/lc_3469_find_minimum_cost_to_remove_array_elements/Solution3469_FindMinimumCostToRemoveArrayElements_Approach2_test.py) · [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach3_test.py`](../../../../../../test/python/dp/lc_3469_find_minimum_cost_to_remove_array_elements/Solution3469_FindMinimumCostToRemoveArrayElements_Approach3_test.py)

### 🐍 Python 1: Python3 || 10 lines,  recursion  ||  T/S: 75% / 60% — [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach1.py`](./Solution3469_FindMinimumCostToRemoveArrayElements_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/submissions/1559676739/](https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/submissions/1559676739/)

I could be wrong, but I think that time complexity is *O*(*NK*) and space complexity is *O*(*NK*), in which *N* ~ `len(nums)` and *K* ~ `len(set(nums))`.

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/solutions/6483318/)_

```python
class Solution3469_FindMinimumCostToRemoveArrayElements_Approach1:
    def minCost(self, nums: List[int]) -> int:

        @lru_cache(3_000)
        def dp(i, num):

            if i >= n:
                return num
            if i >= n - 1:
                return max(nums[i], num)

            lo, md, hi = sorted([num, nums[i], nums[i+1]])

            return min(hi + dp(i+2,lo), hi + dp(i+2,md), md + dp(i+2, hi))

        n = len(nums)
        return dp(1, nums[0])
```

### 🐍 Python 2: ⭐️Simple  DP Solution ✅ with Explanantion || Recursive DP || Cpp | Java | Python — [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach2.py`](./Solution3469_FindMinimumCostToRemoveArrayElements_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
In one operation if there are more than 3 elements present in the vector, then we can select any 2 from the first 3 and remove them, so only 1 of it will be present after the operation. So we need to store this element's index because it will be one of the factor of our future choices as it still will be present among the first 3 elements.

So we have choices at every instance and we need to optimize it, so DP !!

**Approach**

<!-- Describe your approach to solving the problem. -->
In the memoization, we need to store the current index and previous left index i.e. $$p$$. So both range upto $$1000$$. So we can use 2D dp.

So regarding the choices please refer to the figure:

- **Here filled up boxes represent removed elements.**
$$p$$ -> previous left index
$$i$$ -> current index
$$i+1$$ will be the next elemnt of first 3 elements in vector.

So if we choose $${p,i}$$, then we increment our current cost by maximum of (v[p],v[i]) and add the further answer using recursion with memoization.

So total 3 cases will be there, and the updates of $$p,i$$ are described in the figure.

Also I did typecasting at several places, to avoid integer overflow as our maximum answer can range upto $$(1000)*(1e6)=1e9$$, so although I could have set my answer's upper limit to 1e9, but for avoiding any problem, I used $$long long$$ instead of $$int$$ and incremented the limit to $$1e11$$.
**Complexity**

- Time complexity:$$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
As we are just filling the 2D dp, with maximum size of $$n*n$$, T.C. will be $$O(n^2)$$.
- Space complexity:$$O(n^2)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
We need space only for the dp table and it is of size $$n*n$$.

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/solutions/6482257/)_

```python
class Solution3469_FindMinimumCostToRemoveArrayElements_Approach2(object):
    def __init__(self):
        self.dp = []

    def sol(self, nums, i, p):
        n = len(nums)
        if i >= n:
            if 0 <= p < n:
                return nums[p]
            return 0
        if i == n - 1:
            maxi = nums[i]
            if 0 <= p < n:
                maxi = max(maxi, nums[p])
            return maxi
        if self.dp[i][p] != -1:
            return self.dp[i][p]
        ans = int(1e11)
        j = i + 1
        ans = min(ans, max(nums[p], nums[i]) + self.sol(nums, i + 2, i + 1))
        ans = min(ans, max(nums[p], nums[i + 1]) + self.sol(nums, i + 2, i))
        ans = min(ans, max(nums[i], nums[i + 1]) + self.sol(nums, i + 2, p))
        self.dp[i][p] = ans
        return ans

    def minCost(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        n = len(nums)
        if n < 3:
            if n == 1:
                return nums[-1]
            return max(nums[0], nums[1])
        self.dp = [[-1] * (n + 1) for _ in range(n + 1)]
        ans = int(1e11)
        ans = self.sol(nums, 1, 0)
        return ans
```

### 🐍 Python 3: Python DP memo (196 ms) — [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach3.py`](./Solution3469_FindMinimumCostToRemoveArrayElements_Approach3.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
`a`, `b`, `c`: 3 numbers evaluated in current round, sorted in reverse order
- Option 1: select `a` and `b` from current triplet, then score is incremented by `a`, `c` goes to the next round
- Option 2: select `b` anc `c`. Score is incremented by `b`, `a` goes to the next round
Answer is the minimum of two options

**Complexity**

- Time complexity: O(n<sup>2</sup>)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n<sup>2</sup>)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/solutions/6487744/)_

```python
class Solution3469_FindMinimumCostToRemoveArrayElements_Approach3:
    def minCost(self, nums: List[int]) -> int:
        @lru_cache(maxsize=None)
        def dp(prev: int, i: int) -> int:
            if i + 2 > n:
                return max(prev, *nums[i:]) if i < n else prev
            c, b, a = sorted((nums[i], nums[i+1], prev))
            ans = a + dp(c, i + 2)
            ans = min(ans, b + dp(a, i + 2))
            return ans


        n = len(nums)
        if n < 3: return max(nums)
        return dp(nums[0], 1)
    # end minCost(...)
```
