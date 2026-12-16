[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2447 — Number of Subarrays With GCD Equal to K (Python)

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return _the number of**subarrays** of _`nums` _where the greatest common divisor of the subarray's elements is_`k`.

A **subarray** is a contiguous non-empty sequence of elements within an array.

The **greatest common divisor of an array** is the largest integer that evenly divides all the array elements.

**Example 1:**
    
    
    **Input:** nums = [9,3,1,2,6,3], k = 3
    **Output:** 4
    **Explanation:** The subarrays of nums where 3 is the greatest common divisor of all the subarray's elements are:
    - [9,_**3**_ ,1,2,6,3]
    - [9,3,1,2,6,_**3**_]
    - [_**9,3**_ ,1,2,6,3]
    - [9,3,1,2,_**6,3**_]
    

**Example 2:**
    
    
    **Input:** nums = [4], k = 7
    **Output:** 0
    **Explanation:** There are no subarrays of nums where 7 is the greatest common divisor of all the subarray's elements.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i], k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2447_number_of_subarrays_with_gcd_equal_to_k/Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1_test.py) · [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2447_number_of_subarrays_with_gcd_equal_to_k/Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2_test.py)

### 🐍 Python 1: Easy to follow Python Solution!!! — [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1.py`](./Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to count all subarrays whose greatest common divisor (GCD) is exactly k. Since the GCD of a subarray only decreases (or stays the same) as we extend it, we can check every possible subarray starting from each index and count those where the GCD equals k.
**Approach**

<!-- Describe your approach to solving the problem. -->
* Use a nested loop:

* The outer loop picks the starting index i of the subarray.

* The inner loop extends the subarray to the ending index j.

* For each subarray [i, j]:

* Maintain a running GCD gd starting with nums[i].

* Update gd by computing gcd(gd, nums[j]) as we extend.

* If gd == k, increment the counter cnt.

* Also check the single-element subarray [i, i] at the start of the outer loop.

* Return the total count after checking all subarrays.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
 * O(n^2), because for each starting index i, the inner loop extends to all possible ending indices j, and each step computes a GCD.
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
* O(1), because only a few variables (cnt, gd, i, j) are used without any extra data structures growing with n.

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-with-gcd-equal-to-k/solutions/8349060/)_

```python
class Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1:
    def subarrayGCD(self, nums: List[int], k: int) -> int:
        from math import gcd
        n = len(nums)
        cnt = 0
        for i in range(n):
            gd = nums[i]
            if gd == k:
                cnt += 1
            for j in range(i+1, n):
                gd = gcd(gd, nums[j])
                if gd == k:
                    cnt += 1
        return cnt
```

### 🐍 Python 2: simple solution using sets and map in py — [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2.py`](./Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-with-gcd-equal-to-k/solutions/8321465/)_

```python
class Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2:
    def subarrayGCD(self, nums: List[int], k: int) -> int:
        """
        count number of subarrays with gcd = k 

        one things is true gcd is montonic 

        while increasing it decreases 

        but how to remove the contribution of gcd from window 

        for 10**9 the most prime factors number can have is 
        2 3 5 7 9 11 13 17 19 23 31 

        keep the contribution of primes ??

        but to keep the prime factor map and find Gcd it is not fessible

        n is 10**5 how to solve  
        """
        prev=set()
        prev_mp=defaultdict(int)
        cnt=0
        for val in nums:
            curr=set()
            curr_mp=defaultdict(int)
            curr.add(val)
            curr_mp[val]+=1
            for prev_val in prev:
                gc=gcd(prev_val,val)
                curr.add(gc)
                curr_mp[gc]+=prev_mp[prev_val]
            prev=curr
            prev_mp=curr_mp
            cnt+=prev_mp[k]
        return cnt
```
