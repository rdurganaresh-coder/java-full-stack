[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2164 — Sort Even and Odd Indices Independently (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. Rearrange the values of `nums` according to the following rules:

  1. Sort the values at **odd indices** of `nums` in **non-increasing** order. 
     * For example, if `nums = [4,**_1_** ,2,_**3**_]` before this step, it becomes `[4,_**3**_ ,2,**_1_**]` after. The values at odd indices `1` and `3` are sorted in non-increasing order.
  2. Sort the values at **even indices** of `nums` in **non-decreasing** order. 
     * For example, if `nums = [_**4**_ ,1,_**2**_ ,3]` before this step, it becomes `[_**2**_ ,1,_**4**_ ,3]` after. The values at even indices `0` and `2` are sorted in non-decreasing order.



Return _the array formed after rearranging the values of_ `nums`.

**Example 1:**
    
    
    **Input:** nums = [4,1,2,3]
    **Output:** [2,3,4,1]
    **Explanation:** 
    First, we sort the values present at odd indices (1 and 3) in non-increasing order.
    So, nums changes from [4,**_1_** ,2,**_3_**] to [4,_**3**_ ,2,**_1_**].
    Next, we sort the values present at even indices (0 and 2) in non-decreasing order.
    So, nums changes from [_**4**_ ,1,**_2_** ,3] to [_**2**_ ,3,_**4**_ ,1].
    Thus, the array formed after rearranging the values is [2,3,4,1].
    

**Example 2:**
    
    
    **Input:** nums = [2,1]
    **Output:** [2,1]
    **Explanation:** 
    Since there is exactly one odd index and one even index, no rearrangement of values takes place.
    The resultant array formed is [2,1], which is the same as the initial array. 
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2164_SortEvenAndOddIndicesIndependently_Approach1_test.py`](../../../../../../test/python/arrays/lc_2164_sort_even_and_odd_indices_independently/Solution2164_SortEvenAndOddIndicesIndependently_Approach1_test.py) · [`Solution2164_SortEvenAndOddIndicesIndependently_Approach2_test.py`](../../../../../../test/python/arrays/lc_2164_sort_even_and_odd_indices_independently/Solution2164_SortEvenAndOddIndicesIndependently_Approach2_test.py)

### 🐍 Python 1: 2164. Sort Even and Odd Indices Independe..., Time complexity: O(N), Space complexity: O(N) — [`Solution2164_SortEvenAndOddIndicesIndependently_Approach1.py`](./Solution2164_SortEvenAndOddIndicesIndependently_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sort-even-and-odd-indices-independently/solutions/6166841/)_

```python
from collections import deque

class Solution2164_SortEvenAndOddIndicesIndependently_Approach1:
    def sortEvenOdd(self, nums):
        len_nums = len(nums)
        even_indices_nums = [nums[e] for e in range(0, len_nums) if e % 2 == 0]
        odd_indices_nums = [nums[o] for o in range(0, len_nums) if o % 2 != 0]
        even_indices_nums = deque(sorted(even_indices_nums))
        odd_indices_nums = deque(sorted(odd_indices_nums, reverse=True))

        ret_val = []

        is_even_turn = True
        while (len(even_indices_nums) > 0 or len(odd_indices_nums) > 0):
            if (is_even_turn and len(even_indices_nums) > 0):
                ret_val.append(even_indices_nums.popleft())
                is_even_turn = False
            elif (not is_even_turn and len(odd_indices_nums) > 0):
                ret_val.append(odd_indices_nums.popleft())
                is_even_turn = True

        return ret_val
```

### 🐍 Python 2: !!! EFFECTIVE 100% SPEED APPROACH !!! — [`Solution2164_SortEvenAndOddIndicesIndependently_Approach2.py`](./Solution2164_SortEvenAndOddIndicesIndependently_Approach2.py)

#### 📝 Explanation

**Approach**

1.	Extract numbers at even indices (nums[::2]) and sort them in descending order.
2.	Extract numbers at odd indices (nums[1::2]) and sort them in ascending order.
3.	Walk through nums index by index:
	•	If index is even, assign the next number from even.
	•	If index is odd, assign the next number from odd.
	•	Use .pop() so that each time we take the last element from our sorted list.

**Complexity**

- Time complexity:
O(nlogn)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/sort-even-and-odd-indices-independently/solutions/7185407/)_

```python
class Solution2164_SortEvenAndOddIndicesIndependently_Approach2:
    def sortEvenOdd(self, nums: List[int]) -> List[int]:

        even = sorted(nums[::2], reverse = True)
        odd = sorted(nums[1::2])

        for i in range(len(nums)):
            if i % 2 == 0:
                nums[i] = even.pop()
            else:
                nums[i] = odd.pop()

        return nums
```
