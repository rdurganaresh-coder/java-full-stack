[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #442 — Find All Duplicates in an Array (Python)

## 📖 Problem Statement

Given an integer array `nums` of length `n` where all the integers of `nums` are in the range `[1, n]` and each integer appears **at most** **twice** , return _an array of all the integers that appears**twice**_.

You must write an algorithm that runs in `O(n)` time and uses only _constant_ auxiliary space, excluding the space needed to store the output

**Example 1:**
    
    
    **Input:** nums = [4,3,2,7,8,2,3,1]
    **Output:** [2,3]
    

**Example 2:**
    
    
    **Input:** nums = [1,1,2]
    **Output:** [1]
    

**Example 3:**
    
    
    **Input:** nums = [1]
    **Output:** []
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `1 <= nums[i] <= n`
  * Each element in `nums` appears **once** or **twice**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0442_FindAllDuplicatesInAnArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_0442_find_all_duplicates_in_an_array/Solution0442_FindAllDuplicatesInAnArray_Approach1_test.py) · [`Solution0442_FindAllDuplicatesInAnArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_0442_find_all_duplicates_in_an_array/Solution0442_FindAllDuplicatesInAnArray_Approach2_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution0442_FindAllDuplicatesInAnArray_Approach1.py`](./Solution0442_FindAllDuplicatesInAnArray_Approach1.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

**Code #1 - Negative Marking**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #2.1 - Statistics**

**Code #2.2 - Statistics**

[Ref](https://leetcode.com/problems/find-all-duplicates-in-an-array/solutions/4923001/one-line-solution-by-mikposp-0qx9/comments/2317821/)

**Code #3 - Counters Difference**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #4 - Counter**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #5 - Sorting**

Time complexity: $$O(n*log(n))$$. Space complexity: $$O(n)$$.

**Code #6 - Set**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

---
See also:
- [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/solutions/7317115/one-line-solution-by-mikposp)
- [260. Single Number III](https://leetcode.com/problems/single-number-iii/solutions/5235108/one-line-solution-by-mikposp)
- [268. Missing Number](https://leetcode.com/problems/missing-number/solutions/4756886/one-line-solution-by-mikposp)
- [287. Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/solutions/4918970/one-line-solution-by-mikposp)
- [448. Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/solutions/7315958/one-line-solution-by-mikposp)
- [961. N-Repeated Element in Size 2N Array](https://leetcode.com/problems/n-repeated-element-in-size-2n-array/solutions/7458735/one-line-solution-by-mikposp)
- [2965. Find Missing and Repeated Values](https://leetcode.com/problems/find-missing-and-repeated-values/solutions/6504323/one-line-solution-by-mikposp)
- [3289. The Two Sneaky Numbers of Digitville](https://leetcode.com/problems/the-two-sneaky-numbers-of-digitville/solutions/7307972/one-line-solution-by-mikposp)
---

(Disclaimer 2: code above is just a product of fantasy packed into one line, it is not considered as 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/find-all-duplicates-in-an-array/solutions/4923001/)_

```python
class Solution0442_FindAllDuplicatesInAnArray_Approach1:
    def findDuplicate(self, a: List[int]) -> int:
        return [q+1 for v in a if a[q:=abs(v)-1]<0 or setitem(a,q,-a[q])]
```

### 🐍 Python 2: NeetCode Python — [`Solution0442_FindAllDuplicatesInAnArray_Approach2.py`](./Solution0442_FindAllDuplicatesInAnArray_Approach2.py)

```python
class Solution0442_FindAllDuplicatesInAnArray_Approach2:
    def findDuplicates(self, nums: List[int]) -> List[int]:
        res = []

        for n in nums:
            n = abs(n)
            if nums[n - 1] < 0:
                res.append(n)
            nums[n - 1] = -nums[n - 1]
        
        return res
```
