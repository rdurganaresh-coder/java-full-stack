[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #414 — Third Maximum Number (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

Return the **third distinct maximum** number in this array. If the third **maximum** does not exist, return the **maximum** number.

**Example 1:**
    
    
    **Input:** nums = [3,2,1]
    **Output:** 1
    **Explanation:**
    The first distinct maximum is 3.
    The second distinct maximum is 2.
    The third distinct maximum is 1.
    

**Example 2:**
    
    
    **Input:** nums = [1,2]
    **Output:** 2
    **Explanation:**
    The first distinct maximum is 2.
    The second distinct maximum is 1.
    The third distinct maximum does not exist, so the maximum (2) is returned instead.
    

**Example 3:**
    
    
    **Input:** nums = [2,2,3,1]
    **Output:** 1
    **Explanation:**
    The first distinct maximum is 3.
    The second distinct maximum is 2 (both 2's are counted together since they have the same value).
    The third distinct maximum is 1.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-2^31 <= nums[i] <= 2^31 - 1`



**Follow up:** Can you find an `O(n)` solution?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0414_ThirdMaximumNumber_Approach1_test.py`](../../../../../../test/python/arrays/lc_0414_third_maximum_number/Solution0414_ThirdMaximumNumber_Approach1_test.py) · [`Solution0414_ThirdMaximumNumber_Approach2_test.py`](../../../../../../test/python/arrays/lc_0414_third_maximum_number/Solution0414_ThirdMaximumNumber_Approach2_test.py) · [`Solution0414_ThirdMaximumNumber_Approach3_test.py`](../../../../../../test/python/arrays/lc_0414_third_maximum_number/Solution0414_ThirdMaximumNumber_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0414_ThirdMaximumNumber_Approach1.py`](./Solution0414_ThirdMaximumNumber_Approach1.py)

```python
class Solution0414_ThirdMaximumNumber_Approach1:
    def thirdMax(self, nums: List[int]) -> int:
        # Sort the array.
        nums.sort(reverse = True)

        elem_counted = 1
        prev_elem = nums[0]

        for index in range(len(nums)):
            # Current element is different from previous.
            if nums[index] != prev_elem:
                elem_counted += 1
                prev_elem = nums[index]

            # If we have counted 3 numbers then return current number.
            if elem_counted == 3:
                return nums[index]

        # We never counted 3 distinct numbers, return largest number.
        return nums[0]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0414_ThirdMaximumNumber_Approach2.py`](./Solution0414_ThirdMaximumNumber_Approach2.py)

```python
class Solution0414_ThirdMaximumNumber_Approach2:
    def thirdMax(self, nums: List[int]) -> int:
        min_heap = []
        taken = set()

        for index in range(len(nums)):
            # If current number was already taken, skip it.
            if nums[index] in taken:
                continue

            # If min heap already has three numbers in it.
            # Pop the smallest if current number is bigger than it.
            if len(min_heap) == 3:
                if min_heap[0] < nums[index]:
                    taken.remove(min_heap[0])
                    heappop(min_heap)

                    heappush(min_heap, nums[index])
                    taken.add(nums[index])

            # If min heap does not have three numbers we can push it.
            else:
                heappush(min_heap, nums[index])
                taken.add(nums[index])

        # 'nums' has only one distinct element it will be the maximum.
        if len(min_heap) == 1:
            return min_heap[0]

        # 'nums' has two distinct elements.
        elif len(min_heap) == 2:
            first_num = min_heap[0]
            heappop(min_heap)
            return max(first_num, min_heap[0])

        return min_heap[0]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0414_ThirdMaximumNumber_Approach3.py`](./Solution0414_ThirdMaximumNumber_Approach3.py)

```python
from sortedcontainers import SortedSet

class Solution0414_ThirdMaximumNumber_Approach3:
    def thirdMax(self, nums: List[int]) -> int:
        # Sorted set to keep elements in sorted order.
        sorted_nums = SortedSet()

        # Iterate on all elements of 'nums' array.
        for num in nums:
            # Do not insert same element again.
            if num in sorted_nums:
                continue

            # If sorted set has 3 elements.
            if len(sorted_nums)== 3:
                # And the smallest element is smaller than current element.
                if sorted_nums[0] < num:
                    # Then remove the smallest element and push the current element.
                    sorted_nums.discard(sorted_nums[0])
                    sorted_nums.add(num)
            # Otherwise push the current element of nums array.
            else:
                sorted_nums.add(num)

        # If sorted set has three elements return the smallest among those 3.
        if len(sorted_nums) == 3:
            return sorted_nums[0]

        # Otherwise return the biggest element of nums array.
        return sorted_nums[-1]
```
