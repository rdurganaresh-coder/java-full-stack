[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1819 — Number of Different Subsequences GCDs (Python)

## 📖 Problem Statement

You are given an array `nums` that consists of positive integers.

The **GCD** of a sequence of numbers is defined as the greatest integer that divides **all** the numbers in the sequence evenly.

  * For example, the GCD of the sequence `[4,6,16]` is `2`.



A **subsequence** of an array is a sequence that can be formed by removing some elements (possibly none) of the array.

  * For example, `[2,5,10]` is a subsequence of `[1,2,1,**_2_** ,4,1,_**5**_ ,_**10**_]`.



Return _the**number** of **different** GCDs among all **non-empty** subsequences of_ `nums`.

**Example 1:**

![](../java/images/lc_1819_number_of_different_subsequences_gcds_img1.png)
    
    
    **Input:** nums = [6,10,3]
    **Output:** 5
    **Explanation:** The figure shows all the non-empty subsequences and their GCDs.
    The different GCDs are 6, 10, 3, 2, and 1.
    

**Example 2:**
    
    
    **Input:** nums = [5,15,40,5,6]
    **Output:** 7
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 2 * 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1819_NumberOfDifferentSubsequencesGcds_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1819_number_of_different_subsequences_gcds/Solution1819_NumberOfDifferentSubsequencesGcds_Approach1_test.py) · [`Solution1819_NumberOfDifferentSubsequencesGcds_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1819_number_of_different_subsequences_gcds/Solution1819_NumberOfDifferentSubsequencesGcds_Approach2_test.py)

### 🐍 Python 1: Easy to follow solution!!! — [`Solution1819_NumberOfDifferentSubsequencesGcds_Approach1.py`](./Solution1819_NumberOfDifferentSubsequencesGcds_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to count how many distinct GCD values can be formed by subsequences of the array. A number x can be a subsequence GCD only if, after looking at all numbers that are multiples of x, their combined GCD becomes exactly x.
**Approach**

<!-- Describe your approach to solving the problem. -->
* Find the maximum number in nums.

* Put all numbers into a set for fast membership checks.

* For every possible value i from 1 to max(nums):

* Start with gd = 0.

* Check all multiples of i: i, 2i, 3i, ...

* If a multiple exists in the array, update gd = gcd(gd, multiple).

* If the final gd == i, then i can be the GCD of some subsequence, so count it.

* Return the total count.

* This works because if a subsequence has GCD i, then all of its elements must be multiples of i, and the GCD of all such available multiples must still reduce to i.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
* O(MlogM) in practice, where M = max(nums), because for each i we iterate through its multiples and compute GCDs.
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
* O(n), due to the seen set storing the array values.

_Explanation source: [original post](https://leetcode.com/problems/number-of-different-subsequences-gcds/solutions/8354118/)_

```python
class Solution1819_NumberOfDifferentSubsequencesGcds_Approach1:
    def countDifferentSubsequenceGCDs(self, nums: List[int]) -> int:
        seen = set(nums)
        maxi = max(nums)
        cnt = 0
        for i in range(1, maxi+1):
            gd = 0
            for j in range(i, maxi+1, i):
                if j in seen:
                    gd = gcd(gd, j)
            if gd == i:
                cnt += 1
        return cnt
```

### 🐍 Python 2: Counting Different Subsequence GCDs — [`Solution1819_NumberOfDifferentSubsequencesGcds_Approach2.py`](./Solution1819_NumberOfDifferentSubsequencesGcds_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The key observation is that every non-empty subsequence has a GCD that must be a divisor of at least one element in the array. Instead of enumerating all 2^n−1 subsequences (which is computationally infeasible), we can instead iterate through all possible candidate divisors (from 1 up to the maximum number in the array). For each candidate divisord, we consider all numbers in the array that are divisible by d and compute their combined GCD. If this combined GCD equals 𝑑, then d is the GCD of at least one subsequence.

**Approach**

<!-- Describe your approach to solving the problem. -->
Determine the Range:
Identify the maximum value in the array, say max_num, since no subsequence can have a GCD larger than the maximum element.

Candidate Divisor Iteration:
Loop through every candidate divisor d from 1 to max_num.

Combine Divisible Numbers:
For each candidate divisor d, iterate through its multiples (i.e. numbers j where j is a multiple of
𝑑) up to max_num. For each multiple j that is present in the array, update the running GCD.

Check and Count:
If after processing all multiples the computed GCD equals d, then count d as a valid distinct subsequence GCD.

Return the Count:
Finally, return the count of such valid d's.

This method efficiently leverages the mathematical properties of GCDs and divisibility without needing to generate all subsequences.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We loop over numbers from 1 to n. For each number, we process its multiples. The total work over all iterations ends up being roughly O(nlogn).

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
We use an extra array of size n to mark which numbers exist, so the space complexity is O(n).

_Explanation source: [original post](https://leetcode.com/problems/number-of-different-subsequences-gcds/solutions/6392146/)_

```python
from math import gcd
from typing import List
       #approachh


       #finding gcd of ever element of list as well as sunsequences  of the list 

        #store gcd in varoibale  -->list 

        #find the unique elemens and return count of that


class Solution1819_NumberOfDifferentSubsequencesGcds_Approach2:
    def countDifferentSubsequenceGCDs(self, nums: List[int]) -> int:
        max_num = max(nums)
        #Creae a freq o work wih presen no in nums
        pres = [False]*(max_num +1)
        for num in nums:
            pres[num] = True
        count =0

        #check each candidate d from 1 to max_num

        for d in range(1, max_num + 1):
            g =0 
            #iterate over muliples of d
            for j in range(d, max_num+1, d):
                if pres[j]:
                    g= gcd(g,j)
                    #if alread here
                    if g==d:
                        count += 1
                        break
        return count
```
