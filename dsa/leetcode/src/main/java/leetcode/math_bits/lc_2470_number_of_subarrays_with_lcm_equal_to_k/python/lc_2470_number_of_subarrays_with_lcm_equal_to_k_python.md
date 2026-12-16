[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2470 — Number of Subarrays With LCM Equal to K (Python)

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return _the number of**subarrays** of _`nums` _where the least common multiple of the subarray's elements is_`k`.

A **subarray** is a contiguous non-empty sequence of elements within an array.

The **least common multiple of an array** is the smallest positive integer that is divisible by all the array elements.

**Example 1:**
    
    
    **Input:** nums = [3,6,2,7,1], k = 6
    **Output:** 4
    **Explanation:** The subarrays of nums where 6 is the least common multiple of all the subarray's elements are:
    - [_**3**_ ,_**6**_ ,2,7,1]
    - [_**3**_ ,_**6**_ ,_**2**_ ,7,1]
    - [3,_**6**_ ,2,7,1]
    - [3,_**6**_ ,_**2**_ ,7,1]
    

**Example 2:**
    
    
    **Input:** nums = [3], k = 2
    **Output:** 0
    **Explanation:** There are no subarrays of nums where 2 is the least common multiple of all the subarray's elements.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i], k <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2470_number_of_subarrays_with_lcm_equal_to_k/Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach1_test.py) · [`Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2470_number_of_subarrays_with_lcm_equal_to_k/Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach2_test.py)

### 🐍 Python 1: Easy to follow Python Solution!!! — [`Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach1.py`](./Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to count all subarrays whose least common multiple is exactly k. The key observation is that once the running LCM becomes larger than k, it can never go back down, so that subarray can be stopped early.
**Approach**

<!-- Describe your approach to solving the problem. -->
* Start a subarray at each index i.

* Keep a running LCM lm initialized to nums[i].

* If lm == k, count that single-element subarray.

* Extend the subarray to the right using j.

* Update lm = lcm(lm, nums[j]).

* If lm > k, break early because any further extension will only keep the LCM the same or increase it.

* If lm == k, increment the answer.

* Repeat for every start index.

* This brute-force scanning with early stopping works well because the LCM grows quickly, so many subarrays are pruned early.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
* O(n^2) solution
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
* O(1), because only a few variables are used.

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-with-lcm-equal-to-k/solutions/8349120/)_

```python
class Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach1:
    def subarrayLCM(self, nums: List[int], k: int) -> int:
        from math import lcm
        cnt = 0
        n = len(nums)
        for i in range(n):
            lm = nums[i]
            if lm == k:
                cnt += 1
            for j in range(i+1, n):
                lm = lcm(lm, nums[j])
                if lm > k:
                    break
                elif lm == k:
                    cnt += 1
        return cnt
```

### 🐍 Python 2: Easy Solution O(1) space complexity — [`Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach2.py`](./Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach2.py)

#### 📝 Explanation

**Intuition**

Subarrays with LCM equal to k can be found by leveraging the properties of LCM: it increases or remains constant as elements are added. Stop processing a subarray if its LCM exceeds k, and skip elements larger than k.

**Approach**

Use a helper function to compute LCM.
Iterate over all subarrays with two nested loops.
Count subarrays where the LCM equals k.
Skip elements greater than k and break early when LCM exceeds k.
Return the total count of valid subarrays.

**Complexity**

- Time complexity:
O(n^2)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-with-lcm-equal-to-k/solutions/6182440/)_

```python
class Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach2:
    def subarrayLCM(self, nums: List[int], k: int) -> int:
        def find_lcm(a, b):
            return abs(a * b) // gcd(a, b)
        c=0
        for i in range(len(nums)):
            l=nums[i]
            if l==k:
                c+=1
            if l>k:
                continue
            for j in range(i+1,len(nums)):
                l=find_lcm(l,nums[j])
                if l==k:
                    c+=1
                if l>k:
                    break
        return c
```
