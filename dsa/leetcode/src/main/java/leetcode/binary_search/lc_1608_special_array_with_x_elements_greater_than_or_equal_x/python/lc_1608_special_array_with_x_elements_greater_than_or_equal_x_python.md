[← Back to Binary Search](../../README.md)

# 🧩 #1608 — Special Array With X Elements Greater Than or Equal X (Python)

## 📖 Problem Statement

You are given an array `nums` of non-negative integers. `nums` is considered **special** if there exists a number `x` such that there are **exactly** `x` numbers in `nums` that are **greater than or equal to** `x`.

Notice that `x` **does not** have to be an element in `nums`.

Return `x` _if the array is**special** , otherwise, return _`-1`. It can be proven that if `nums` is special, the value for `x` is **unique**.

**Example 1:**
    
    
    **Input:** nums = [3,5]
    **Output:** 2
    **Explanation:** There are 2 values (3 and 5) that are greater than or equal to 2.
    

**Example 2:**
    
    
    **Input:** nums = [0,0]
    **Output:** -1
    **Explanation:** No numbers fit the criteria for x.
    If x = 0, there should be 0 numbers >= x, but there are 2.
    If x = 1, there should be 1 number >= x, but there are 0.
    If x = 2, there should be 2 numbers >= x, but there are 0.
    x cannot be greater since there are only 2 numbers in nums.
    

**Example 3:**
    
    
    **Input:** nums = [0,4,3,0,4]
    **Output:** 3
    **Explanation:** There are 3 values that are greater than or equal to 3.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1608_special_array_with_x_elements_greater_than_or_equal_x/Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1_test.py) · [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1608_special_array_with_x_elements_greater_than_or_equal_x/Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1.py`](./Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1.py)

```python
class Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1:
    def get_first_greater_or_equal(self, nums, val):
        start = 0
        end = len(nums) - 1

        index = len(nums)
        while start <= end:
            mid = (start + end) // 2

            if nums[mid] >= val:
                index = mid
                end = mid - 1
            else:
                start = mid + 1

        return index

    def specialArray(self, nums: List[int]) -> int:
        nums.sort()

        N = len(nums)
        for i in range(1, N + 1):
            k = self.get_first_greater_or_equal(nums, i)

            if N - k == i:
                return i

        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2.py`](./Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2.py)

```python
class Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2:
    def specialArray(self, nums: List[int]) -> int:
        N = len(nums)

        freq = [0] * (N + 1)
        for num in nums:
            freq[min(N, num)] += 1

        num_greater_than_or_equal = 0
        for i in range(N, 0, -1):
            num_greater_than_or_equal += freq[i]
            if i == num_greater_than_or_equal:
                return i

        return -1
```
