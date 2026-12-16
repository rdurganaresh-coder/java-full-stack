[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2449 — Minimum Number of Operations to Make Arrays Similar (Python)

## 📖 Problem Statement

You are given two positive integer arrays `nums` and `target`, of the same length.

In one operation, you can choose any two **distinct** indices `i` and `j` where `0 <= i, j < nums.length` and:

  * set `nums[i] = nums[i] + 2` and
  * set `nums[j] = nums[j] - 2`.



Two arrays are considered to be **similar** if the frequency of each element is the same.

Return _the minimum number of operations required to make_`nums` _similar to_`target`. The test cases are generated such that `nums` can always be similar to `target`.

**Example 1:**
    
    
    **Input:** nums = [8,12,6], target = [2,14,10]
    **Output:** 2
    **Explanation:** It is possible to make nums similar to target in two operations:
    - Choose i = 0 and j = 2, nums = [10,12,4].
    - Choose i = 1 and j = 2, nums = [10,14,2].
    It can be shown that 2 is the minimum number of operations needed.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,5], target = [4,1,3]
    **Output:** 1
    **Explanation:** We can make nums similar to target in one operation:
    - Choose i = 1 and j = 2, nums = [1,4,3].
    

**Example 3:**
    
    
    **Input:** nums = [1,1,1,1,1], target = [1,1,1,1,1]
    **Output:** 0
    **Explanation:** The array nums is already similiar to target.
    

**Constraints:**

  * `n == nums.length == target.length`
  * `1 <= n <= 10^5`
  * `1 <= nums[i], target[i] <= 10^6`
  * It is possible to make `nums` similar to `target`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach1_test.py`](../../../../../../test/python/arrays/lc_2449_minimum_number_of_operations_to_make_arrays_similar/Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach1_test.py) · [`Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach2_test.py`](../../../../../../test/python/arrays/lc_2449_minimum_number_of_operations_to_make_arrays_similar/Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach2_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach1.py`](./Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach1.py)

```python
class Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach1:
    def makeSimilar(self, nums: list[int], target: list[int]) -> int:
        numsEven = sorted(x for x in nums if x % 2 == 0)
        targEven = sorted(x for x in target if x % 2 == 0)
        numsOdd = sorted(x for x in nums if x % 2)
        targOdd = sorted(x for x in target if x % 2)
        cnt = 0
        for n, t in zip(numsEven, targEven):
            if n > t:
                cnt += n - t
        for n, t in zip(numsOdd, targOdd):
            if n > t:
                cnt += n - t
        return cnt // 2
```

### 🐍 Python 2: [Python3] - One-liner using sort by even and odd numbers but only beat 10% — [`Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach2.py`](./Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach2.py)

```python
class Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach2:
    def makeSimilar(self, nums: list[int], target: list[int]) -> int:
        return sum([x-y for x,y in zip(sorted(nums,key=lambda x: (x%2, x)),sorted(target,key=lambda x: (x%2, x))) if x>y])//2
```
