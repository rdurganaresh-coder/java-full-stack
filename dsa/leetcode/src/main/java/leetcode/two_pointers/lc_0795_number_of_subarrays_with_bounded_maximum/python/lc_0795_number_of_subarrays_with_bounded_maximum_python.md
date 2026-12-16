[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #795 — Number of Subarrays with Bounded Maximum (Python)

## 📖 Problem Statement

Given an integer array `nums` and two integers `left` and `right`, return _the number of contiguous non-empty**subarrays** such that the value of the maximum array element in that subarray is in the range _`[left, right]`.

The test cases are generated so that the answer will fit in a **32-bit** integer.

**Example 1:**
    
    
    **Input:** nums = [2,1,4,3], left = 2, right = 3
    **Output:** 3
    **Explanation:** There are three subarrays that meet the requirements: [2], [2, 1], [3].
    

**Example 2:**
    
    
    **Input:** nums = [2,9,2,5,6], left = 2, right = 8
    **Output:** 7
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`
  * `0 <= left <= right <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0795_number_of_subarrays_with_bounded_maximum/Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach1_test.py) · [`Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0795_number_of_subarrays_with_bounded_maximum/Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach2_test.py)

### 🐍 Python 1: ✅ Two Simple Lines of Code — [`Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach1.py`](./Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach1.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

**Code #1.1 - Two Lines**

Time complexity: $$O(n)$$. Space complexity: $$O(1)$$.

**Code #1.2 - Unwrapped**

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/solutions/6746571/)_

```python
class Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach1:
    def numSubarrayBoundedMax(self, a: List[int], l: int, r: int) -> int:
        return sum(sum(accumulate(enumerate(g),lambda q,p:(q,p[0]+1)[l<=p[1]<=r],initial=0))
            for _,g in groupby(a,r.__ge__) if _)
```

### 🐍 Python 2: 0 ms Beats 100.00% || With INDIAN tAdka || [CPP/JAVA /PY]  --code — [`Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach2.py`](./Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are asked to count subarrays whose maximum element lies in the range [left, right].

Directly tracking the maximum for every subarray is inefficient. Instead, we use a mathematical observation:

`Subarrays where max ∈ [left, right]
= Subarrays where max ≤ right
− Subarrays where max < left`

This transforms the problem into counting subarrays with a bounded maximum, which can be done efficiently in linear time.

**Approach**

<!-- Describe your approach to solving the problem. -->
**Step 1:** Count subarrays where max ≤ val
- We iterate through the array and maintain a variable len:
- len represents the length of the current contiguous segment where all elements are ≤ val.
- If nums[i] ≤ val, we extend the segment (len++).
- Otherwise, we reset the segment (len = 0).
- For every index, len subarrays end at that index with maximum ≤ val, so we add len to the answer.

**Step 2**: Apply inclusion–exclusion
- Count subarrays where max ≤ right
- Count subarrays where max ≤ left - 1
- Subtract the second count from the first
- This ensures only subarrays whose maximum lies within [left, right] are counted.

**Complexity**

- Time complexity:$$O(n)$$
<!-- Add your time complexity here, e.g. -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. -->

**Indian tAdka :)**

- Socho nums ek train hai aur har element passenger ka weight;
- rule yeh hai ki sirf wahi subarrays valid hain jinka sabse bhaari passenger left aur right ke beech ho. Direct max check karna mehenga padta hai, isliye desi jugaad lagate hain: `(max ≤ right)` wale sab subarrays gino,
- phir `(max < left) `wale ghatta do—jo bache wahi answer. Counting ka funda yeh hai ki jab tak elements val se chhote/ बराबर hain,
ek safe segment banta hai; har naye element par len++ hota hai aur len hi utne subarrays add karta hai (duplicates aur second max automatically handle ho jaate hain).
- Jahan limit cross, wahan len = 0. Final mein inclusion–exclusion se exact [left, right] mil jata hai—simple, fast (O(n)), aur full paisa-vasool .

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/solutions/7471750/)_

```python
class Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach2:
    def func(self, nums, val):
        cnt = 0
        length = 0

        for x in nums:
            if x <= val:
                length += 1
            else:
                length = 0
            cnt += length

        return cnt

    def numSubarrayBoundedMax(self, nums, left, right):
        return self.func(nums, right) - self.func(nums, left - 1)
```
