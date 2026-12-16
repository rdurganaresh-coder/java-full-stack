[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2778 — Sum of Squares of Special Elements (Python)

## 📖 Problem Statement

You are given a **1-indexed** integer array `nums` of length `n`.

An element `nums[i]` of `nums` is called **special** if `i` divides `n`, i.e. `n % i == 0`.

Return _the**sum of the squares** of all **special** elements of _`nums`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 21
    **Explanation:** There are exactly 3 special elements in nums: nums[1] since 1 divides 4, nums[2] since 2 divides 4, and nums[4] since 4 divides 4. 
    Hence, the sum of the squares of all special elements of nums is nums[1] * nums[1] + nums[2] * nums[2] + nums[4] * nums[4] = 1 * 1 + 2 * 2 + 4 * 4 = 21.  
    

**Example 2:**
    
    
    **Input:** nums = [2,7,1,19,18,3]
    **Output:** 63
    **Explanation:** There are exactly 4 special elements in nums: nums[1] since 1 divides 6, nums[2] since 2 divides 6, nums[3] since 3 divides 6, and nums[6] since 6 divides 6. 
    Hence, the sum of the squares of all special elements of nums is nums[1] * nums[1] + nums[2] * nums[2] + nums[3] * nums[3] + nums[6] * nums[6] = 2 * 2 + 7 * 7 + 1 * 1 + 3 * 3 = 63. 
    

**Constraints:**

  * `1 <= nums.length == n <= 50`
  * `1 <= nums[i] <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2778_SumOfSquaresOfSpecialElements_Approach1_test.py`](../../../../../../test/python/arrays/lc_2778_sum_of_squares_of_special_elements/Solution2778_SumOfSquaresOfSpecialElements_Approach1_test.py) · [`Solution2778_SumOfSquaresOfSpecialElements_Approach2_test.py`](../../../../../../test/python/arrays/lc_2778_sum_of_squares_of_special_elements/Solution2778_SumOfSquaresOfSpecialElements_Approach2_test.py) · [`Solution2778_SumOfSquaresOfSpecialElements_Approach3_test.py`](../../../../../../test/python/arrays/lc_2778_sum_of_squares_of_special_elements/Solution2778_SumOfSquaresOfSpecialElements_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2778_SumOfSquaresOfSpecialElements_Approach1.py`](./Solution2778_SumOfSquaresOfSpecialElements_Approach1.py)

```python
class Solution2778_SumOfSquaresOfSpecialElements_Approach1:
    def sumOfSquares(self, nums: List[int]) -> int:
        n = len(nums)
        ans = 0
        for i in range(n):
            if n % (i + 1) == 0:
                ans += nums[i] ** 2
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2778_SumOfSquaresOfSpecialElements_Approach2.py`](./Solution2778_SumOfSquaresOfSpecialElements_Approach2.py)

```python
class Solution2778_SumOfSquaresOfSpecialElements_Approach2:
    def sumOfSquares(self, nums: List[int]) -> int:
        n = len(nums)
        ans = 0
        i = 1
        while i * i <= n:
            if n % i == 0:
                ans += nums[i - 1] * nums[i - 1]
                if i * i != n:
                    ans += nums[n // i - 1] ** 2
            i += 1
        return ans
```

### 🐍 Python 3: God is Great 490 — [`Solution2778_SumOfSquaresOfSpecialElements_Approach3.py`](./Solution2778_SumOfSquaresOfSpecialElements_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/sum-of-squares-of-special-elements/solutions/8566453/)_

```python
class Solution2778_SumOfSquaresOfSpecialElements_Approach3:
    def sumOfSquares(self, nums: List[int]) -> int:
        n = len(nums)
        sum = 0
        for i in range(n):
            if n % (i + 1) == 0:
                sum += (nums[i] * nums[i])
        return sum
```
