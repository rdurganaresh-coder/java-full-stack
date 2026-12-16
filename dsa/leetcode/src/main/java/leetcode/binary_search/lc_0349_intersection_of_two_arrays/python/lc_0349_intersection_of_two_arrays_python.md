[← Back to Binary Search](../../README.md)

# 🧩 #349 — Intersection of Two Arrays (Python)

## 📖 Problem Statement

Given two integer arrays `nums1` and `nums2`, return _an array of their intersection_. Each element in the result must be **unique** and you may return the result in **any order**.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,2,1], nums2 = [2,2]
    **Output:** [2]
    

**Example 2:**
    
    
    **Input:** nums1 = [4,9,5], nums2 = [9,4,9,8,4]
    **Output:** [9,4]
    **Explanation:** [4,9] is also accepted.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 1000`
  * `0 <= nums1[i], nums2[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0349_IntersectionOfTwoArrays_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0349_intersection_of_two_arrays/Solution0349_IntersectionOfTwoArrays_Approach1_test.py) · [`Solution0349_IntersectionOfTwoArrays_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0349_intersection_of_two_arrays/Solution0349_IntersectionOfTwoArrays_Approach2_test.py) · [`Solution0349_IntersectionOfTwoArrays_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0349_intersection_of_two_arrays/Solution0349_IntersectionOfTwoArrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0349_IntersectionOfTwoArrays_Approach1.py`](./Solution0349_IntersectionOfTwoArrays_Approach1.py)

```python
class Solution0349_IntersectionOfTwoArrays_Approach1(object):
    def intersection(self, nums1, nums2):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :rtype: List[int]
        """
        # Sort both arrays
        nums1.sort()
        nums2.sort()

        # Initialize two pointers
        N = len(nums1)
        M = len(nums2)
        p1 = 0
        p2 = 0

        # Create set that stores integers appearing in both arrays
        intersection = set()

        while p1 < N and p2 < M:
            # Add a value to the set if values at both pointers equal
            if nums1[p1] == nums2[p2]:
                intersection.add(nums1[p1])
                p1 += 1
                p2 += 1
            elif nums1[p1] < nums2[p2]:
                p1 += 1
            else:
                p2 += 1

        # Convert intersection to an array
        result = []
        for x in intersection:
            result.append(x)

        # Return the result
        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0349_IntersectionOfTwoArrays_Approach2.py`](./Solution0349_IntersectionOfTwoArrays_Approach2.py)

```python
class Solution0349_IntersectionOfTwoArrays_Approach2:
    def intersection(self, nums1, nums2):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :rtype: List[int]
        """  
        set1 = set(nums1)
        set2 = set(nums2)
        return list(set2 & set1)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0349_IntersectionOfTwoArrays_Approach3.py`](./Solution0349_IntersectionOfTwoArrays_Approach3.py)

```python
class Solution0349_IntersectionOfTwoArrays_Approach3:
    def set_intersection(self, set1, set2):
        return [x for x in set1 if x in set2]

    def intersection(self, nums1, nums2):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :rtype: List[int]
        """  
        set1 = set(nums1)
        set2 = set(nums2)

        if len(set1) < len(set2):
            return self.set_intersection(set1, set2)
        else:
            return self.set_intersection(set2, set1)
```
