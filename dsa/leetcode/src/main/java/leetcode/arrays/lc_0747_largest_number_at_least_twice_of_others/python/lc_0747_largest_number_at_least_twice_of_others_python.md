[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #747 — Largest Number At Least Twice of Others (Python)

## 📖 Problem Statement

You are given an integer array `nums` where the largest integer is **unique**.

Determine whether the largest element in the array is **at least twice** as much as every other number in the array. If it is, return _the**index** of the largest element, or return _`-1` _otherwise_.

**Example 1:**
    
    
    **Input:** nums = [3,6,1,0]
    **Output:** 1
    **Explanation:** 6 is the largest integer.
    For every other number in the array x, 6 is at least twice as big as x.
    The index of value 6 is 1, so we return 1.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** -1
    **Explanation:** 4 is less than twice the value of 3, so we return -1.
    

**Constraints:**

  * `2 <= nums.length <= 50`
  * `0 <= nums[i] <= 100`
  * The largest element in `nums` is unique.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach1_test.py`](../../../../../../test/python/arrays/lc_0747_largest_number_at_least_twice_of_others/Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach1_test.py) · [`Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach2_test.py`](../../../../../../test/python/arrays/lc_0747_largest_number_at_least_twice_of_others/Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach2_test.py)

### 🐍 Python 1: Largest Number At Least Twice of Others — [`Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach1.py`](./Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach1.py)

```python
class Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach1:
    def dominantIndex(self, nums: List[int]) -> int:

        largest = max(nums)
        nums1 = nums.copy()
        nums1.remove(largest)

        for i in range(len(nums1)):
            if largest < nums1[i]*2:
                return -1
                break
        else:
            return nums.index(largest)
```

### 🐍 Python 2: easy solution 0ms and 100%beats || beginer friendly || sorting @@@ — [`Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach2.py`](./Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/largest-number-at-least-twice-of-others/solutions/7337894/)_

```python
class Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach2:
    def dominantIndex(self, nums: List[int]) -> int:
        nums1=sorted(nums)
        res=[]
        num=nums1[-1]
        for i in range(len(nums)-1):
            res.append(nums1[i]*2)
        for j in range(len(res)):
            if num>=res[i]:
                return nums.index(num)
        return -1
```
