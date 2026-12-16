[← Back to Dynamic Programming](../../README.md)

# 🧩 #377 — Combination Sum IV (Python)

## 📖 Problem Statement

Given an array of **distinct** integers `nums` and a target integer `target`, return _the number of possible combinations that add up to_ `target`.

The test cases are generated so that the answer can fit in a **32-bit** integer.

**Example 1:**
    
    
    **Input:** nums = [1,2,3], target = 4
    **Output:** 7
    **Explanation:**
    The possible combination ways are:
    (1, 1, 1, 1)
    (1, 1, 2)
    (1, 2, 1)
    (1, 3)
    (2, 1, 1)
    (2, 2)
    (3, 1)
    Note that different sequences are counted as different combinations.
    

**Example 2:**
    
    
    **Input:** nums = [9], target = 3
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 200`
  * `1 <= nums[i] <= 1000`
  * All the elements of `nums` are **unique**.
  * `1 <= target <= 1000`



**Follow up:** What if negative numbers are allowed in the given array? How does it change the problem? What limitation we need to add to the question to allow negative numbers?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0377_CombinationSumIv_Approach1_test.py`](../../../../../../test/python/dp/lc_0377_combination_sum_iv/Solution0377_CombinationSumIv_Approach1_test.py) · [`Solution0377_CombinationSumIv_Approach2_test.py`](../../../../../../test/python/dp/lc_0377_combination_sum_iv/Solution0377_CombinationSumIv_Approach2_test.py)

### 🐍 Python 1: [Beats 100% 🔥] | Super Easy Solution 🚀| Java, Python, C++, JavaScript — [`Solution0377_CombinationSumIv_Approach1.py`](./Solution0377_CombinationSumIv_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

We want to count all the **distinct ordered combinations** that sum up to the target. Unlike other combination problems, the **order matters**, so `[1,2]` and `[2,1]` are different. Since this leads to overlapping subproblems, **memoization** is the ideal approach.

---

**🚀 Approach**

We use top-down **DFS with memoization** to avoid recalculating the same subproblems.

* Use a helper function that returns the number of combinations to reach `target`.
* If `target == 0`, that’s a valid combination.
* If `target < 0`, return 0 as it's invalid.
* If the result is already computed, return the memoized value.
* For each number in `nums`, subtract it from the `target` and recursively count further combinations.
* Store results in the memo array to reuse later.

---

**📈 Complexity**

* Time complexity: $O(n \cdot target)$
* Space complexity: $O(target)$ for the memoization array

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/combination-sum-iv/solutions/7044884/)_

```python
class Solution0377_CombinationSumIv_Approach1:
    def combinationSum4(self, nums, target):
        memo = {}
        def dfs(remain):
            if remain == 0:
                return 1
            if remain in memo:
                return memo[remain]
            count = 0
            for num in nums:
                if num <= remain:
                    count += dfs(remain - num)
            memo[remain] = count
            return count
        return dfs(target)
```

### 🐍 Python 2: NeetCode Python — [`Solution0377_CombinationSumIv_Approach2.py`](./Solution0377_CombinationSumIv_Approach2.py)

```python
class Solution0377_CombinationSumIv_Approach2:
    def combinationSum4(self, nums: List[int], target: int) -> int:
        cache = {0: 1}

        for total in range(1, target + 1):
            cache[total] = 0
            for n in nums:
                cache[total] += cache.get(total - n, 0)
        return cache[target]

        def dfs(total):
            if total == target:
                return 1
            if total > target:
                return 0
            if total in cache:
                return cache[total]

            cache[total] = 0
            for n in nums:
                cache[total] += dfs(total + n)
            return cache[total]

        return dfs(0)
```
