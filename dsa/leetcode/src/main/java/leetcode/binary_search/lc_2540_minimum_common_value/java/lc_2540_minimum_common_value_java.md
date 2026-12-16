<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2540 — Minimum Common Value

### *Binary Search · Array, Hash Table, Two Pointers, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2540** | 🟢 Easy | Array, Hash Table, Two Pointers, Binary Search | [`Solution2540_MinimumCommonValue_Approach1.java`](./Solution2540_MinimumCommonValue_Approach1.java) · [`Solution2540_MinimumCommonValue_Approach2.java`](./Solution2540_MinimumCommonValue_Approach2.java) · [`Solution2540_MinimumCommonValue_Approach3.java`](./Solution2540_MinimumCommonValue_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-common-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2540_MinimumCommonValue_Approach1.java`](./Solution2540_MinimumCommonValue_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

`- Methods 1 and 2 are efficient with larger arrays, favoring memory.`
`- Method 3, a two-pointer approach, is memory-efficient for smaller arrays.`
`- Method 4, binary search, is less efficient and recommended only with specific constraints favoring it.`

**Method 1 -Map**

1. **Create Hash Map**: Create an unordered_map to store the frequency of elements in the first array, nums1.
2. **Count Occurrences**: Loop through nums1 and increment the count of each element in the hash map.
3. **Find Common Element**: Loop through nums2 and check if each element exists in the hash map with a count greater than 0.
4. **Return Common Element**: If a common element is found, return it. Otherwise, return -1.

**Time Complexity: O(n + m)**
**Space Complexity: O(min(n, m))**
**C++**

**Java**

**Python**

**Method 2- Set**
1. **Create Set**: Initialize an unordered_set `s` with the elements of `nums1`.
2. **Find Common Element**: Iterate through each element `num` in `nums2`. If `s.count(num)` is greater than zero, return `num` as the first common element.
3. **Return Result**: If no common element is found after iterating through all elements of `nums2`, return -1.

**Time Complexity: O(n + m)**
**Space Complexity: O(min(n, m))**
**C++**

**Java**

**Python**

**Method 3 -Binary Search**

1. **Binary Search Function (search)**:
   - Takes a sorted array `nums` and a target number `target`.
   - Initializes `l` as the first index (0) and `h` as the last index (`n - 1`).
   - Enters a while loop until `l <= h`.
   - Calculates the middle index `mid`.
   - Checks if `nums[mid]` is equal to `target`. If true, returns true.
   - If `nums[mid] > target`, updates `h` to `mid - 1`.
   - If `nums[mid] < target`, updates `l` to `mid + 1`.
   - Returns false if no such value exists.

2. **Main Function (getCommon)**:
   - Takes two sorted arrays `nums1` and `nums2`.
   - Iterates through each element in `nums1`.
   - Uses binary search to check if the current element exists in `nums2`.
   - If found, returns the common element.
   - If no common elements are found after checking all elements, returns -1.

 **Time Complexity: O(n log m)**
 **Space Complexity: O(1)**
**C++**

**Java**

**Python**

**Method 4- Two pointer Approach**

1. **Initialize Pointers**: Initialize two pointers, `i` and `j`, both starting from the beginning of the sorted arrays.
2. **Find Common Element**: Use a while loop that continues until either `i` or `j` reaches the end of their respective arrays or a common element is found.
   - Check if `nums1[i]` equals `nums2[j]`. If true, return this common element.
   - If `nums1[i] < nums2[j]`, increment `i`.
   - If `nums2[j] < nums1[i]`, increment `j`.
3. **Return -1 if No Common Element Found**: If the loop completes without finding a common element, return -1.

**Time Complexity: O(n + m)**
**Space Complexity: O(1)**
**C++**

**Java**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-common-value/solutions/4845123/)_

```java
import java.util.*;

public class Solution2540_MinimumCommonValue_Approach1 {
    public int getCommon(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();

        // Add the elements from nums1 to set1
        for (int num : nums1) {
            set1.add(num);
        }

        // Search for each element of nums2 in set1
        // Return the first common element found
        for (int num : nums2) {
            if (set1.contains(num)) {
                return num;
            }
        }

        // Return -1 if there are no common elements
        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2540_MinimumCommonValue_Approach2.java`](./Solution2540_MinimumCommonValue_Approach2.java)

```java
import java.util.*;

public class Solution2540_MinimumCommonValue_Approach2 {
    public int getCommon(int[] nums1, int[] nums2) {
        int first = 0;
        int second = 0;

        // Traverse through both arrays with two pointers
        // Increment the pointer with a smaller value at that index
        // Return the first common element found
        while (first < nums1.length && second < nums2.length) {
            if (nums1[first] < nums2[second]) {
                first++;
            } else if (nums1[first] > nums2[second]) {
                second++;
            } else {
                return nums1[first];
            }
        }

        // Return -1 if there are no common elements
        return -1;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2540_MinimumCommonValue_Approach3.java`](./Solution2540_MinimumCommonValue_Approach3.java)

```java
import java.util.*;

public class Solution2540_MinimumCommonValue_Approach3 {
    public int getCommon(int[] nums1, int[] nums2) {
        // Binary search should be done on the larger array
        // If nums1 is longer, call getCommon with the arrays swapped
        if (nums1.length > nums2.length) {
            return getCommon(nums2, nums1);
        }
        
        // Search for each element of nums1 in nums2
        // Return the first common element found
        for (int num : nums1) {
            if (binarySearch(num, nums2)) {
                return num;
            }
        }

        // Return -1 if there are no common elements
        return -1;
    }

    private boolean binarySearch(int target, int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > target) {
                right = mid - 1;
            } else if (nums[mid] < target) {
                left = mid + 1;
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

- [`Solution2540_MinimumCommonValue_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2540_minimum_common_value/java/Solution2540_MinimumCommonValue_Approach1Test.java)
- [`Solution2540_MinimumCommonValue_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2540_minimum_common_value/java/Solution2540_MinimumCommonValue_Approach2Test.java)
- [`Solution2540_MinimumCommonValue_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2540_minimum_common_value/java/Solution2540_MinimumCommonValue_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
