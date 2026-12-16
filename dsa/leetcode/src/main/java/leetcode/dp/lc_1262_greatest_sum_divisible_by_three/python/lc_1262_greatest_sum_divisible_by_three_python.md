[← Back to Dynamic Programming](../../README.md)

# 🧩 #1262 — Greatest Sum Divisible by Three (Python)

## 📖 Problem Statement

Given an integer array `nums`, return _the**maximum possible sum** of elements of the array such that it is divisible by three_.

**Example 1:**
    
    
    **Input:** nums = [3,6,5,1,8]
    **Output:** 18
    **Explanation:** Pick numbers 3, 6, 1 and 8 their sum is 18 (maximum sum divisible by 3).

**Example 2:**
    
    
    **Input:** nums = [4]
    **Output:** 0
    **Explanation:** Since 4 is not divisible by 3, do not pick any number.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,4]
    **Output:** 12
    **Explanation:** Pick numbers 1, 3, 4 and 4 their sum is 12 (maximum sum divisible by 3).
    

**Constraints:**

  * `1 <= nums.length <= 4 * 10^4`
  * `1 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1262_GreatestSumDivisibleByThree_Approach1_test.py`](../../../../../../test/python/dp/lc_1262_greatest_sum_divisible_by_three/Solution1262_GreatestSumDivisibleByThree_Approach1_test.py) · [`Solution1262_GreatestSumDivisibleByThree_Approach2_test.py`](../../../../../../test/python/dp/lc_1262_greatest_sum_divisible_by_three/Solution1262_GreatestSumDivisibleByThree_Approach2_test.py) · [`Solution1262_GreatestSumDivisibleByThree_Approach3_test.py`](../../../../../../test/python/dp/lc_1262_greatest_sum_divisible_by_three/Solution1262_GreatestSumDivisibleByThree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1262_GreatestSumDivisibleByThree_Approach1.py`](./Solution1262_GreatestSumDivisibleByThree_Approach1.py)

```python
class Solution1262_GreatestSumDivisibleByThree_Approach1:
    def maxSumDivThree(self, nums: List[int]) -> int:
        a = [x for x in nums if x % 3 == 0]
        b = sorted([x for x in nums if x % 3 == 1], reverse=True)
        c = sorted([x for x in nums if x % 3 == 2], reverse=True)

        ans = 0
        lb, lc = len(b), len(c)
        for cntb in [lb - 2, lb - 1, lb]:
            if cntb >= 0:
                for cntc in [lc - 2, lc - 1, lc]:
                    if cntc >= 0 and (cntb - cntc) % 3 == 0:
                        ans = max(ans, sum(b[:cntb]) + sum(c[:cntc]))
        return ans + sum(a)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1262_GreatestSumDivisibleByThree_Approach2.py`](./Solution1262_GreatestSumDivisibleByThree_Approach2.py)

```python
class Solution1262_GreatestSumDivisibleByThree_Approach2:
    def maxSumDivThree(self, nums: List[int]) -> int:
        a = [x for x in nums if x % 3 == 0]
        b = sorted([x for x in nums if x % 3 == 1], reverse=True)
        c = sorted([x for x in nums if x % 3 == 2], reverse=True)
        tot, remove = sum(nums), float("inf")

        if tot % 3 == 0:
            remove = 0
        elif tot % 3 == 1:
            if len(b) >= 1:
                remove = min(remove, b[-1])
            if len(c) >= 2:
                remove = min(remove, c[-2] + c[-1])
        else:
            if len(b) >= 2:
                remove = min(remove, b[-2] + b[-1])
            if len(c) >= 1:
                remove = min(remove, c[-1])

        return tot - remove
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1262_GreatestSumDivisibleByThree_Approach3.py`](./Solution1262_GreatestSumDivisibleByThree_Approach3.py)

```python
class Solution1262_GreatestSumDivisibleByThree_Approach3:
    def maxSumDivThree(self, nums: List[int]) -> int:
        f = [0, -float("inf"), -float("inf")]
        for num in nums:
            g = f[:]
            for i in range(3):
                g[(i + num % 3) % 3] = max(g[(i + num % 3) % 3], f[i] + num)
            f = g
        return f[0]
```
