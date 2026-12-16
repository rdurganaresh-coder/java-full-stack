[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1224 — Maximum Equal Frequency (Python)

## 📖 Problem Statement

Given an array `nums` of positive integers, return the longest possible length of an array prefix of `nums`, such that it is possible to remove **exactly one** element from this prefix so that every number that has appeared in it will have the same number of occurrences.

If after removing one element there are no remaining elements, it's still considered that every appeared number has the same number of ocurrences (0).

**Example 1:**
    
    
    **Input:** nums = [2,2,1,1,5,3,3,5]
    **Output:** 7
    **Explanation:** For the subarray [2,2,1,1,5,3,3] of length 7, if we remove nums[4] = 5, we will get [2,2,1,1,3,3], so that each number will appear exactly twice.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,2,2,2,3,3,3,4,4,4,5]
    **Output:** 13
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1224_MaximumEqualFrequency_test.py`](../../../../../../test/python/arrays/lc_1224_maximum_equal_frequency/Solution1224_MaximumEqualFrequency_test.py)

### 🐍 Python 1: python3 — [`Solution1224_MaximumEqualFrequency.py`](./Solution1224_MaximumEqualFrequency.py)

```python
class Solution1224_MaximumEqualFrequency:
    def maxEqualFreq(self, nums):
        dict1, dict2, max_len = collections.defaultdict(int), collections.defaultdict(int), 0

        for i,j in enumerate(nums):
            dict1[j] += 1
            dict2[dict1[j]] += 1

            val = dict2[dict1[j]]*dict1[j]

            if val == i+1 and i != len(nums)-1:
                max_len = max(max_len,i+2)
            elif val == i:
                max_len = max(max_len,i+1)

        return max_len
```
