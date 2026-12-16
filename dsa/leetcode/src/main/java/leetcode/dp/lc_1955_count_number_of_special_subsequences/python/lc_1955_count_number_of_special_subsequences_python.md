[← Back to Dynamic Programming](../../README.md)

# 🧩 #1955 — Count Number of Special Subsequences (Python)

## 📖 Problem Statement

A sequence is **special** if it consists of a **positive** number of `0`s, followed by a **positive** number of `1`s, then a **positive** number of `2`s.

  * For example, `[0,1,2]` and `[0,0,1,1,1,2]` are special.
  * In contrast, `[2,1,0]`, `[1]`, and `[0,1,2,0]` are not special.



Given an array `nums` (consisting of **only** integers `0`, `1`, and `2`), return _the**number of different subsequences** that are special_. Since the answer may be very large, **return it modulo**`10^9 + 7`.

A **subsequence** of an array is a sequence that can be derived from the array by deleting some or no elements without changing the order of the remaining elements. Two subsequences are **different** if the **set of indices** chosen are different.

**Example 1:**
    
    
    **Input:** nums = [0,1,2,2]
    **Output:** 3
    **Explanation:** The special subsequences are bolded [**_0_** ,**_1_** ,**_2_** ,2], [**_0_** ,**_1_** ,2,**_2_**], and [**_0_** ,**_1_** ,**_2_** ,**_2_**].
    

**Example 2:**
    
    
    **Input:** nums = [2,2,0,0]
    **Output:** 0
    **Explanation:** There are no special subsequences in [2,2,0,0].
    

**Example 3:**
    
    
    **Input:** nums = [0,1,2,0,1,2]
    **Output:** 7
    **Explanation:** The special subsequences are bolded:
    - [**_0_** ,**_1_** ,**_2_** ,0,1,2]
    - [**_0_** ,**_1_** ,2,0,1,**_2_**]
    - [**_0_** ,**_1_** ,**_2_** ,0,1,**_2_**]
    - [**_0_** ,**_1_** ,2,0,**_1_** ,**_2_**]
    - [**_0_** ,1,2,**_0_** ,**_1_** ,**_2_**]
    - [**_0_** ,1,2,0,**_1_** ,**_2_**]
    - [0,1,2,**_0_** ,**_1_** ,**_2_**]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 2`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1955_CountNumberOfSpecialSubsequences_Approach1_test.py`](../../../../../../test/python/dp/lc_1955_count_number_of_special_subsequences/Solution1955_CountNumberOfSpecialSubsequences_Approach1_test.py) · [`Solution1955_CountNumberOfSpecialSubsequences_Approach2_test.py`](../../../../../../test/python/dp/lc_1955_count_number_of_special_subsequences/Solution1955_CountNumberOfSpecialSubsequences_Approach2_test.py) · [`Solution1955_CountNumberOfSpecialSubsequences_Approach3_test.py`](../../../../../../test/python/dp/lc_1955_count_number_of_special_subsequences/Solution1955_CountNumberOfSpecialSubsequences_Approach3_test.py)

### 🐍 Python 1: Python3. Easy. DP.  — [`Solution1955_CountNumberOfSpecialSubsequences_Approach1.py`](./Solution1955_CountNumberOfSpecialSubsequences_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-special-subsequences/solutions/7239740/)_

```python
class Solution1955_CountNumberOfSpecialSubsequences_Approach1:
    def countSpecialSubsequences(self, x: List[int]) -> int:

        dp = [0,0,0]

        n = len(x)

        mo = (10**9) + 7

        for i in range(n-1, -1, -1):

            if x[i] == 0:
                dp[0] += dp[0] + dp[1] 
                dp[0] = dp[0] % mo
            elif x[i] == 1:
                dp[1] += dp[1] + (pow(2, dp[2], mo) - 1)%mo
                dp[1] = dp[1] % mo
            else:
                dp[2]+=1 

        return dp[0]
```

### 🐍 Python 2: Easy solution — [`Solution1955_CountNumberOfSpecialSubsequences_Approach2.py`](./Solution1955_CountNumberOfSpecialSubsequences_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-special-subsequences/solutions/6663568/)_

```python
class Solution1955_CountNumberOfSpecialSubsequences_Approach2:
    def countSpecialSubsequences(self, nums: List[int]) -> int:
        MOD = 10**9 + 7
        count0 = count1 = count2 = 0

        for num in nums:
            if num == 0:
                count0 = (2 * count0 + 1) % MOD
            elif num == 1:
                count1 = (2 * count1 + count0) % MOD
            elif num == 2:
                count2 = (2 * count2 + count1) % MOD

        return count2
```

### 🐍 Python 3: 1955. Count Number of Special Subsequences — [`Solution1955_CountNumberOfSpecialSubsequences_Approach3.py`](./Solution1955_CountNumberOfSpecialSubsequences_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-special-subsequences/solutions/6289333/)_

```python
class Solution1955_CountNumberOfSpecialSubsequences_Approach3:
    def countSpecialSubsequences(self, nums):
        MOD = 10**9 + 7

        x, y, z = 0, 0, 0
        zeros_seen = 0

        for item in nums:
            if item == 0:
                zeros_seen = (zeros_seen * 2 + 1) % MOD
            elif item == 1:
                y = (y * 2 + zeros_seen) % MOD
            elif item == 2:
                z = (z * 2 + y) % MOD

        return z
```
