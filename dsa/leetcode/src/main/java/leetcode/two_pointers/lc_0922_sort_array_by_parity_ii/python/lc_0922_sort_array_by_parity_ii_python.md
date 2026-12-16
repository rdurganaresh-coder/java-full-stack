[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #922 — Sort Array By Parity II (Python)

## 📖 Problem Statement

Given an array of integers `nums`, half of the integers in `nums` are **odd** , and the other half are **even**.

Sort the array so that whenever `nums[i]` is odd, `i` is **odd** , and whenever `nums[i]` is even, `i` is **even**.

Return _any answer array that satisfies this condition_.

**Example 1:**
    
    
    **Input:** nums = [4,2,5,7]
    **Output:** [4,5,2,7]
    **Explanation:** [4,7,2,5], [2,5,4,7], [2,7,4,5] would also have been accepted.
    

**Example 2:**
    
    
    **Input:** nums = [2,3]
    **Output:** [2,3]
    

**Constraints:**

  * `2 <= nums.length <= 2 * 10^4`
  * `nums.length` is even.
  * Half of the integers in `nums` are even.
  * `0 <= nums[i] <= 1000`



**Follow Up:** Could you solve it in-place?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0922_SortArrayByParityIi_test.py`](../../../../../../test/python/two_pointers/lc_0922_sort_array_by_parity_ii/Solution0922_SortArrayByParityIi_test.py)

### 🐍 Python 1: Really good solution....(100% submission) — [`Solution0922_SortArrayByParityIi.py`](./Solution0922_SortArrayByParityIi.py)

#### 📝 Explanation

**Intuition**

I like doing simple stuffs in complex way.So if you are someone who also knows to complicate life or somehow complicate it for no reason.. You know bro we are the SAMEE hehhe
Go ahead and read it
**APPROACH**

My thought was to make a new vector ans and then seperate the numbefr in num array into odd and even. And then in another for loop I use another pointer K. id k is even i add the number from even array.or else i add the number from odd array.
**Complexity**

- Time complexity:
O(n) as we are iterating the entire array once

- Space complexity:
O(n) we use a vector ans to store the result

**Approach**

I use two pointers, i for even indices and j for odd indices. I traverse the array, and whenever I find an odd number at an even index and an even number at an odd index, I swap them. I continue this process, moving both pointers by 2 each time, until all numbers are in their correct parity positions

Didnt strike this at first and later i thought in follow up.

_Explanation source: [original post](https://leetcode.com/problems/sort-array-by-parity-ii/solutions/7431490/)_

```python
from typing import List

class Solution0922_SortArrayByParityIi:
    def sortArrayByParityII(self, nums: List[int]) -> List[int]:
        n = len(nums)
        i, j = 0, 1
        while i < n and j < n:
            if nums[i] % 2 == 0:
                i += 2
            elif nums[j] % 2 == 1:
                j += 2
            else:
                nums[i], nums[j] = nums[j], nums[i]
                i += 2
                j += 2
        return nums
```
