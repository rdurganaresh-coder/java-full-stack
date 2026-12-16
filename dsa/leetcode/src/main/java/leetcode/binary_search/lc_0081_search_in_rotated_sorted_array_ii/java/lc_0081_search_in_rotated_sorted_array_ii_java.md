<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #81 — Search in Rotated Sorted Array II

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#81** | 🟡 Medium | Array, Binary Search | [`Solution0081_SearchInRotatedSortedArrayIi_Approach1.java`](./Solution0081_SearchInRotatedSortedArrayIi_Approach1.java) · [`Solution0081_SearchInRotatedSortedArrayIi_Approach2.java`](./Solution0081_SearchInRotatedSortedArrayIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/search-in-rotated-sorted-array-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an integer array `nums` sorted in non-decreasing order (not necessarily with **distinct** values).

Before being passed to your function, `nums` is **rotated** at an unknown pivot index `k` (`0 <= k < nums.length`) such that the resulting array is `[nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]` (**0-indexed**). For example, `[0,1,2,4,4,4,5,6,6,7]` might be rotated at pivot index `5` and become `[4,5,6,6,7,0,1,2,4,4]`.

Given the array `nums` **after** the rotation and an integer `target`, return `true` _if_`target` _is in_`nums` _, or_`false` _if it is not in_`nums` _._

You must decrease the overall operation steps as much as possible.

**Example 1:**
    
    
    **Input:** nums = [2,5,6,0,0,1,2], target = 0
    **Output:** true
    

**Example 2:**
    
    
    **Input:** nums = [2,5,6,0,0,1,2], target = 3
    **Output:** false
    

**Constraints:**

  * `1 <= nums.length <= 5000`
  * `-10^4 <= nums[i] <= 10^4`
  * `nums` is guaranteed to be rotated at some pivot.
  * `-10^4 <= target <= 10^4`



**Follow up:** This problem is similar to [Search in Rotated Sorted Array](/problems/search-in-rotated-sorted-array/description/), but `nums` may contain **duplicates**. Would this affect the runtime complexity? How and why?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Simple Soltuion — [`Solution0081_SearchInRotatedSortedArrayIi_Approach1.java`](./Solution0081_SearchInRotatedSortedArrayIi_Approach1.java)

#### 📝 Explanation

**Intuition**

Using modified binary search and add a few conditions before narrow the searching range.

---

**Solution Video**

---

**Related video**

- Search in Rotated Sorted Array

**Approach**

This is based on Python. Other might be different a bit.

1. Initialize `left` to 0 (representing the left boundary of the search range) and `right` to the length of `nums` minus 1 (representing the right boundary of the search range).

2. Enter a `while` loop that continues as long as `left` is less than or equal to `right`.

3. Calculate the midpoint `mid` using integer division (`//`) of the sum of `left` and `right`.

4. Check if the element at the midpoint `nums[mid]` is equal to the target value. If it is, return `True` since the target has been found.

5. Check if the element at the midpoint `nums[mid]` is equal to the element at the left boundary `nums[left]`. If they are equal, it means we have duplicate values at the left and mid positions. Increment `left` by 1 to skip duplicates and continue to the next iteration using the `continue` statement.

6. If the conditions in steps 4 and 5 were not satisfied, then there are no duplicates at the mid position and the target value was not found. We need to decide whether the target could be in the left or right subarray based on the properties of the rotated sorted array.

7. Check if the subarray from `left` to `mid` is sorted (i.e., `nums[left] <= nums[mid]`). If it is, then check whether the target lies within this sorted subarray (`nums[left] <= target < nums[mid]`). If this condition holds, adjust the `right` boundary to `mid - 1` to search the left half, otherwise, adjust the `left` boundary to `mid + 1` to search the right half.

8. If the subarray from `left` to `mid` is not sorted, it implies that the rotated part is on the left side of `mid`. In this case, check whether the target lies within the subarray to the right of `mid` (`nums[mid] < target <= nums[right]`). If this condition holds, adjust the `left` boundary to `mid + 1` to search the right half, otherwise, adjust the `right` boundary to `mid - 1` to search the left half.

9. Repeat steps 3 to 8 until the `left` boundary is no longer less than or equal to the `right` boundary, indicating that the search space is exhausted.

10. If the target value was not found during the entire search, return `False`.

In summary, this algorithm performs a modified binary search on a rotated sorted array with possible duplicates. It efficiently narrows down the search range based on comparisons with the target value and the properties of the array.

**Complexity**

- Time complexity: O(log n)
But if you get an input list like [1,1,1,1,1,1,1,1] target = 3, this condition(if nums[mid] == nums[left]:) is always `True`. In that case, time complexity should be O(n) because we narrow the searching range one by one.

- Space complexity: O(1)

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/search-in-rotated-sorted-array-ii/solutions/6280368/)_

```java
import java.util.*;

public class Solution0081_SearchInRotatedSortedArrayIi_Approach1 {
    public boolean search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        
        while (left <= right) {
            int mid = (left + right) / 2;
            
            if (nums[mid] == target) {
                return true;
            }
            
            if (nums[mid] == nums[left]) {
                left++;
                continue;
            }
            
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        
        return false;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0081_SearchInRotatedSortedArrayIi_Approach2.java`](./Solution0081_SearchInRotatedSortedArrayIi_Approach2.java)

```java
import java.util.*;

public class Solution0081_SearchInRotatedSortedArrayIi_Approach2 {

    public boolean search(int[] nums, int target) {
        int l = 0, r = nums.length - 1;
        while (l <= r) {
            // to avoid duplicates
            while (l < r && nums[l] == nums[l + 1]) ++l;
            while (l < r && nums[r] == nums[r - 1]) --r;

            int m = l + (r - l) / 2;

            int num = (nums[m] < nums[0]) == (target < nums[0])
                ? nums[m]
                : target < nums[0] ? Integer.MIN_VALUE : Integer.MAX_VALUE;

            if (num < target) {
                l = m + 1;
            } else if (num > target) {
                r = m - 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0081_SearchInRotatedSortedArrayIi_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0081_search_in_rotated_sorted_array_ii/java/Solution0081_SearchInRotatedSortedArrayIi_Approach1Test.java)
- [`Solution0081_SearchInRotatedSortedArrayIi_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0081_search_in_rotated_sorted_array_ii/java/Solution0081_SearchInRotatedSortedArrayIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
