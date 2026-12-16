[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2748 — Number of Beautiful Pairs (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. A pair of indices `i`, `j` where `0 <= i < j < nums.length` is called beautiful if the **first digit** of `nums[i]` and the **last digit** of `nums[j]` are **coprime**.

Return _the total number of beautiful pairs in_`nums`.

Two integers `x` and `y` are **coprime** if there is no integer greater than 1 that divides both of them. In other words, `x` and `y` are coprime if `gcd(x, y) == 1`, where `gcd(x, y)` is the **greatest common divisor** of `x` and `y`.

**Example 1:**
    
    
    **Input:** nums = [2,5,1,4]
    **Output:** 5
    **Explanation:** There are 5 beautiful pairs in nums:
    When i = 0 and j = 1: the first digit of nums[0] is 2, and the last digit of nums[1] is 5. We can confirm that 2 and 5 are coprime, since gcd(2,5) == 1.
    When i = 0 and j = 2: the first digit of nums[0] is 2, and the last digit of nums[2] is 1. Indeed, gcd(2,1) == 1.
    When i = 1 and j = 2: the first digit of nums[1] is 5, and the last digit of nums[2] is 1. Indeed, gcd(5,1) == 1.
    When i = 1 and j = 3: the first digit of nums[1] is 5, and the last digit of nums[3] is 4. Indeed, gcd(5,4) == 1.
    When i = 2 and j = 3: the first digit of nums[2] is 1, and the last digit of nums[3] is 4. Indeed, gcd(1,4) == 1.
    Thus, we return 5.
    

**Example 2:**
    
    
    **Input:** nums = [11,21,12]
    **Output:** 2
    **Explanation:** There are 2 beautiful pairs:
    When i = 0 and j = 1: the first digit of nums[0] is 1, and the last digit of nums[1] is 1. Indeed, gcd(1,1) == 1.
    When i = 0 and j = 2: the first digit of nums[0] is 1, and the last digit of nums[2] is 2. Indeed, gcd(1,2) == 1.
    Thus, we return 2.
    

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 9999`
  * `nums[i] % 10 != 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2748_NumberOfBeautifulPairs_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2748_number_of_beautiful_pairs/Solution2748_NumberOfBeautifulPairs_Approach1_test.py) · [`Solution2748_NumberOfBeautifulPairs_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2748_number_of_beautiful_pairs/Solution2748_NumberOfBeautifulPairs_Approach2_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution2748_NumberOfBeautifulPairs_Approach1.py`](./Solution2748_NumberOfBeautifulPairs_Approach1.py)

```python
from math import gcd

class Solution2748_NumberOfBeautifulPairs_Approach1:
    def countBeautifulPairs(self, nums: list[int]) -> int:
        n = len(nums)
        firstDig = [int(str(x)[0]) for x in nums]
        lastDig = [x % 10 for x in nums]
        cnt = 0
        for i in range(n):
            for j in range(i+1, n):
                if gcd(firstDig[i], lastDig[j]) == 1:
                    cnt += 1
        return cnt
```

### 🐍 Python 2: simple solution  — [`Solution2748_NumberOfBeautifulPairs_Approach2.py`](./Solution2748_NumberOfBeautifulPairs_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/number-of-beautiful-pairs/solutions/6210700/)_

```python
class Solution2748_NumberOfBeautifulPairs_Approach2(object):
    def pgcd_algorithme_euclide(self,a,b):
        while(b!=0):
         reste=a%b
         a=b
         b=reste
        return a
    def countBeautifulPairs(self, nums):
        cpt=0
        taille=len(nums)
        for  i in range(taille):
         for j in range(i+1,taille):
           if self.pgcd_algorithme_euclide(int(str(nums[i])[0]),nums[j]%10)==1:
             cpt+=1
        return cpt
```
