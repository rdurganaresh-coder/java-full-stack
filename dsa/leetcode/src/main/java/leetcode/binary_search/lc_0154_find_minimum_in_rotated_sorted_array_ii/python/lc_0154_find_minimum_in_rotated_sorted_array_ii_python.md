[← Back to Binary Search](../../README.md)

# 🧩 #154 — Find Minimum in Rotated Sorted Array II (Python)

## 📖 Problem Statement

Suppose an array of length `n` sorted in ascending order is **rotated** between `1` and `n` times. For example, the array `nums = [0, 1, 4, 4, 5, 6, 7]` might become:

  * `[4, 5, 6, 7, 0, 1, 4]` if it was rotated `4` times.
  * `[0, 1, 4, 4, 5, 6, 7]` if it was rotated `7` times.



Notice that **rotating** an array `[a[0], a[1], a[2], ..., a[n-1]]` 1 time results in the array `[a[n-1], a[0], a[1], a[2], ..., a[n-2]]`.

Given the sorted rotated array `nums` that may contain **duplicates** , return _the minimum element of this array_.

You must decrease the overall operation steps as much as possible.

**Example 1:**
    
    
    **Input:** nums = [1,3,5]
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,0,1]
    **Output:** 0
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 5000`
  * `-5000 <= nums[i] <= 5000`
  * `nums` is sorted and rotated between `1` and `n` times.



**Follow up:** This problem is similar to [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/description/), but `nums` may contain **duplicates**. Would this affect the runtime complexity? How and why?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0154_FindMinimumInRotatedSortedArrayIi_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0154_find_minimum_in_rotated_sorted_array_ii/Solution0154_FindMinimumInRotatedSortedArrayIi_Approach1_test.py) · [`Solution0154_FindMinimumInRotatedSortedArrayIi_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0154_find_minimum_in_rotated_sorted_array_ii/Solution0154_FindMinimumInRotatedSortedArrayIi_Approach2_test.py)

### 🐍 Python 1: beats 100% | Binary Search on Rotated Sorted Array with Duplicates | video solution available — [`Solution0154_FindMinimumInRotatedSortedArrayIi_Approach1.py`](./Solution0154_FindMinimumInRotatedSortedArrayIi_Approach1.py)

#### 📝 Explanation

**Intuition**

steps:
1. same as yesterday solution
2. just see how to handle the duplicates, so when mid_element = right_element we cannot decide whether the minimum is on left side or right side
3. so we just reduce the search space by 1 that we do r-- (duplicate handling)
4. mid_element > right_element, then minimum is on right side so we do left = mid+1
5. mid_element < right_element, then minimum is on left side or at mid so we do right = mid
6. mid_element == right_element, then we do not know which side the minimum is so we just reduce the search space and do right--

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/solutions/8245181/)_

```python
class Solution0154_FindMinimumInRotatedSortedArrayIi_Approach1:
    def findMin(self, nums: List[int]) -> int:
        l = 0
        r = len(nums) - 1

        while l < r:
            mid = (l + r) // 2

            if nums[mid] < nums[r]:
                r = mid
            elif nums[mid] > nums[r]:
                l = mid + 1
            # duplicates
            else:
                r -= 1

        return nums[l]
```

### 🐍 Python 2: ✅100% 0ms |🔥8 LINER CODE🔥| proof | Easy MAHIYA se SHAVA| JAVA | C++| Py3 | JS | PHP | All in ONE ✅ — [`Solution0154_FindMinimumInRotatedSortedArrayIi_Approach2.py`](./Solution0154_FindMinimumInRotatedSortedArrayIi_Approach2.py)

#### 📝 Explanation

**Intuition**

Use modified Binary Search.
i.e. after finding middle element check if only right side is sorted completely or if only left side is sorted.
i.e. if middle element is smaller than last element, then right is sorted , else left is sorted.
The smallest element will lie in the unsorted side because the sorted elements have rotated in that region only.
REPEAT.

**Approach**

`  Note : [element_index] = means the element at index [element_index]`

First find the middle element.
Now, we need to check which side of [m] is sorted completely i.e. if left is sorted, then the smallest element is on right side and vice versa. So, if [m] <= [e] i.e. middle element <= end element i.e. right is completely sorted so we need to find in left of [m] therefore e = m .
Else, s = m + 1 i.e. the smallest element is in right side.
REPEAT till s < e and return [s]

`EDGE-CASE : since array may contain dupicates ->`

Now if [m] = [s] = [e] i.e. first, last and middle element are same, we can't tell whether left/ right side of [m] is completely sorted so we decreement e by 1 and increement s by 1 so to reduce the array to be searched. Only this edge case leads to the worst case of O(n/2) = O(n).

**Complexity**

- Time complexity: Average: $$θ(log N) $$
Worst case : $$O(N/2)$$ (when middle, start and end value are same and so we can't decide on which side to split )
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/solutions/4881165/)_

```python
# Use two divide (/) to get floor/integer value after division
class Solution0154_FindMinimumInRotatedSortedArrayIi_Approach2:
    def findMin(self, nums: List[int]) -> int:
        s , e = 0 , len (nums) - 1 
        while s < e :
            m = s + (e - s ) // 2 
            if nums[m] == nums[s] and nums[m] == nums[e] :
                s += 1
                e -= 1
            elif nums[m] <= nums[e] :  e = m 
            else  :      s = m + 1 
        return nums [s]
```
