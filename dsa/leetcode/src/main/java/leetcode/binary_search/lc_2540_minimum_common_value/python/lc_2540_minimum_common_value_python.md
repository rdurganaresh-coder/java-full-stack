[← Back to Binary Search](../../README.md)

# 🧩 #2540 — Minimum Common Value (Python)

## 📖 Problem Statement

Given two integer arrays `nums1` and `nums2`, sorted in non-decreasing order, return _the**minimum integer common** to both arrays_. If there is no common integer amongst `nums1` and `nums2`, return `-1`.

Note that an integer is said to be **common** to `nums1` and `nums2` if both arrays have **at least one** occurrence of that integer.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,3], nums2 = [2,4]
    **Output:** 2
    **Explanation:** The smallest element common to both arrays is 2, so we return 2.
    

**Example 2:**
    
    
    **Input:** nums1 = [1,2,3,6], nums2 = [2,3,4,5]
    **Output:** 2
    **Explanation:** There are two common elements in the array 2 and 3 out of which 2 is the smallest, so 2 is returned.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 10^5`
  * `1 <= nums1[i], nums2[j] <= 10^9`
  * Both `nums1` and `nums2` are sorted in **non-decreasing** order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2540_MinimumCommonValue_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2540_minimum_common_value/Solution2540_MinimumCommonValue_Approach1_test.py) · [`Solution2540_MinimumCommonValue_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2540_minimum_common_value/Solution2540_MinimumCommonValue_Approach2_test.py) · [`Solution2540_MinimumCommonValue_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2540_minimum_common_value/Solution2540_MinimumCommonValue_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2540_MinimumCommonValue_Approach1.py`](./Solution2540_MinimumCommonValue_Approach1.py)

```python
class Solution2540_MinimumCommonValue_Approach1:
    def getCommon(self, nums1: List[int], nums2: List[int]) -> int:
        # Add the elements from nums1 to set1
        set1 = set(nums1)

        # Search for each element of nums2 in set1
        # Return the first common element found
        for num in nums2:
            if num in set1:
                return num

        # Return -1 if there are no common elements
        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2540_MinimumCommonValue_Approach2.py`](./Solution2540_MinimumCommonValue_Approach2.py)

```python
class Solution2540_MinimumCommonValue_Approach2:
    def getCommon(self, nums1: List[int], nums2: List[int]) -> int:
        set1 = set(nums1)
        set2 = set(nums2)
        common = set1.intersection(set2)

        if common:
            return min(common)
        else: 
            return -1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2540_MinimumCommonValue_Approach3.py`](./Solution2540_MinimumCommonValue_Approach3.py)

```python
class Solution2540_MinimumCommonValue_Approach3:
    def getCommon(self, nums1, nums2):
        first = 0
        second = 0

        # Traverse through both arrays with two pointers
        # Increment the pointer with a smaller value at that index
        # Return the first common element found
        while first < len(nums1) and second < len(nums2):
            if nums1[first] < nums2[second]:
                first += 1
            elif nums1[first] > nums2[second]:
                second += 1
            else:
                return nums1[first]

        # Return -1 if there are no common elements
        return -1
```
