<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #704 — Binary Search

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#704** | 🟢 Easy | Array, Binary Search | [`Solution0704_BinarySearch_Approach1.java`](./Solution0704_BinarySearch_Approach1.java) · [`Solution0704_BinarySearch_Approach2.java`](./Solution0704_BinarySearch_Approach2.java) · [`Solution0704_BinarySearch_Approach3.java`](./Solution0704_BinarySearch_Approach3.java) | [Open Problem](https://leetcode.com/problems/binary-search/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums` which is sorted in ascending order, and an integer `target`, write a function to search `target` in `nums`. If `target` exists, then return its index. Otherwise, return `-1`.

You must write an algorithm with `O(log n)` runtime complexity.

**Example 1:**
    
    
    **Input:** nums = [-1,0,3,5,9,12], target = 9
    **Output:** 4
    **Explanation:** 9 exists in nums and its index is 4
    

**Example 2:**
    
    
    **Input:** nums = [-1,0,3,5,9,12], target = 2
    **Output:** -1
    **Explanation:** 2 does not exist in nums so return -1
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^4 < nums[i], target < 10^4`
  * All the integers in `nums` are **unique**.
  * `nums` is sorted in ascending order.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0704_BinarySearch_Approach1.java`](./Solution0704_BinarySearch_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Binary search is an efficient algorithm for searching for a specific target value within a sorted array. The basic idea is to repeatedly divide the search interval in half until the target value is found or the interval is empty. By using this approach, we can quickly eliminate half of the remaining search space at each iteration, resulting in a time complexity of O(log n).

**Approach**

<!-- Describe your approach to solving the problem. -->
The algorithm starts by comparing the target value to the middle element of the sorted array. If the target is equal to the middle element, we return the index of the middle element. If the target is less than the middle element, we repeat the search on the left half of the array. If the target is greater than the middle element, we repeat the search on the right half of the array. We continue this process until either the target is found or the search interval is empty.

- Initialize left and right pointers to the beginning and end of the array, respectively.
- While the left pointer is less than or equal to the right pointer:

    a. Calculate the middle index as the average of the left and right pointers.
    b. If the middle element is equal to the target, return the index of the middle element.
    c. If the middle element is less than the target, update the left pointer to mid + 1.
    d. If the middle element is greater than the target, update the right pointer to mid - 1.

- If the target is not found, return -1.

**Complexity**

- Time complexity: $$O(log n)$$ - Since binary search reduces the search space by half at each step, the maximum number of iterations required to find the target is log base 2 of n, where n is the size of the array. Therefore, the time complexity of binary search is $$O(log n)$$.

- Space complexity: $$O(1)$$ - Binary search only uses a constant amount of additional space for the two pointers and the middle index variable, so the space complexity is $$O(1)$$.

`Note that the above complexity analysis assumes that the array is already sorted. If the array needs to be sorted first, then the time complexity would be dominated by the sorting algorithm, which is typically `$$O(n log n)$$` for comparison-based sorts.`

**Please Upvote\uD83D\uDC4D\uD83D\uDC4D**

**Several different ways to implement**

There are actually several different ways to implement the binary search algorithm, although they all follow the same basic idea of dividing the search space in half at each step. Here are a few variations:

These are just a few examples of how you can implement binary search. Depending on the problem constraints and requirements, there may be other variations or optimizations that can be used as well.
code in java
**Please Comment\uD83D\uDC4D\uD83D\uDC4D**

```

_Explanation source: [original post](https://leetcode.com/problems/binary-search/solutions/3363885/)_

```java
import java.util.*;

public class Solution0704_BinarySearch_Approach1 {
    public int search(int[] nums, int target) {
        // Set the left and right boundaries
        int left = 0, right = nums.length - 1;
        
        // Under this condition
        while (left <= right) {
            // Get the middle index and the middle value.
            int mid = left + (right - left) / 2;
            
            // Case 1, return the middle index.
            if (nums[mid] == target) {
                return mid;
            } 
            // Case 2, discard the smaller half.
            else if (nums[mid] < target) {
                left = mid + 1;   
            } 
            // Case 3, discard the larger half.
            else {
                right = mid - 1;
            }
        }
        
        // If we finish the search without finding target, return -1.
        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0704_BinarySearch_Approach2.java`](./Solution0704_BinarySearch_Approach2.java)

```java
import java.util.*;

public class Solution0704_BinarySearch_Approach2 {
    public int search(int[] nums, int target) {
        // Set the left and right boundaries
        int left = 0, right = nums.length;
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        
        if (left > 0 && nums[left - 1] == target) {
            return left - 1;
        } else {
            return -1;
        } 
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0704_BinarySearch_Approach3.java`](./Solution0704_BinarySearch_Approach3.java)

```java
import java.util.*;

public class Solution0704_BinarySearch_Approach3 {
    public int search(int[] nums, int target) {
        // Set the left and right boundaries
        int left = 0, right = nums.length;
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        if (left < nums.length && nums[left] == target) {
            return left;
        } else {
            return -1;
        } 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0704_BinarySearch_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0704_binary_search/java/Solution0704_BinarySearch_Approach1Test.java)
- [`Solution0704_BinarySearch_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0704_binary_search/java/Solution0704_BinarySearch_Approach2Test.java)
- [`Solution0704_BinarySearch_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0704_binary_search/java/Solution0704_BinarySearch_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
