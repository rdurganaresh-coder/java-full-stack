[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1464 — Maximum Product of Two Elements in an Array (Python)

## 📖 Problem Statement

You are given an array of integers `nums`.

Choose two **different** indices `i` and `j` of that array.

Return the **maximum** value of `(nums[i] - 1) * (nums[j] - 1)`.

**Example 1:**
    
    
    **Input:** nums = [3,4,5,2]
    **Output:** 12 
    **Explanation:** If you choose the indices i=1 and j=2 (indexed from 0), you will get the maximum value, that is, (nums[1]-1)*(nums[2]-1) = (4-1)*(5-1) = 3*4 = 12. 
    

**Example 2:**
    
    
    **Input:** nums = [1,5,4,5]
    **Output:** 16
    **Explanation:** Choosing the indices i=1 and j=3 (indexed from 0), you will get the maximum value of (5-1)*(5-1) = 16.
    

**Example 3:**
    
    
    **Input:** nums = [3,7]
    **Output:** 12
    

**Constraints:**

  * `2 <= nums.length <= 500`
  * `1 <= nums[i] <= 10^3`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1_test.py`](../../../../../../test/python/heaps/lc_1464_maximum_product_of_two_elements_in_an_array/Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1_test.py) · [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2_test.py`](../../../../../../test/python/heaps/lc_1464_maximum_product_of_two_elements_in_an_array/Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2_test.py) · [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3_test.py`](../../../../../../test/python/heaps/lc_1464_maximum_product_of_two_elements_in_an_array/Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1.py`](./Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1.py)

```python
class Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1:
    def maxProduct(self, nums: List[int]) -> int:
        ans = 0
        for i in range(len(nums)):
            for j in range(i + 1, len(nums)):
                ans = max(ans, (nums[i] - 1) * (nums[j] - 1))

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2.py`](./Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2.py)

```python
class Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2:
    def maxProduct(self, nums: List[int]) -> int:
        nums.sort()
        x = nums[-1]
        y = nums[-2]
        return (x - 1) * (y - 1)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3.py`](./Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3.py)

```python
class Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3:
    def maxProduct(self, nums: List[int]) -> int:
        biggest = 0
        second_biggest = 0
        for num in nums:
            if num > biggest:
                second_biggest = biggest
                biggest = num
            else:
                second_biggest = max(second_biggest, num)

        return (biggest - 1) * (second_biggest - 1)
```
