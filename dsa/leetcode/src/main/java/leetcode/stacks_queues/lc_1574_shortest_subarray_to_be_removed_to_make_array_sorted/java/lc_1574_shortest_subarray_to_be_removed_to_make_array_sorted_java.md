<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1574 — Shortest Subarray to be Removed to Make Array Sorted

### *Stacks & Queues · Array, Two Pointers, Binary Search, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1574** | 🟡 Medium | Array, Two Pointers, Binary Search, Stack, Monotonic Stack | [`Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1.java`](./Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1.java) · [`Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2.java`](./Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2.java) | [Open Problem](https://leetcode.com/problems/shortest-subarray-to-be-removed-to-make-array-sorted/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `arr`, remove a subarray (can be empty) from `arr` such that the remaining elements in `arr` are **non-decreasing**.

Return _the length of the shortest subarray to remove_.

A **subarray** is a contiguous subsequence of the array.

**Example 1:**
    
    
    **Input:** arr = [1,2,3,10,4,2,3,5]
    **Output:** 3
    **Explanation:** The shortest subarray we can remove is [10,4,2] of length 3. The remaining elements after that will be [1,2,3,3,5] which are sorted.
    Another correct solution is to remove the subarray [3,10,4].
    

**Example 2:**
    
    
    **Input:** arr = [5,4,3,2,1]
    **Output:** 4
    **Explanation:** Since the array is strictly decreasing, we can only keep a single element. Therefore we need to remove a subarray of length 4, either [5,4,3,2] or [4,3,2,1].
    

**Example 3:**
    
    
    **Input:** arr = [1,2,3]
    **Output:** 0
    **Explanation:** The array is already non-decreasing. We do not need to remove any elements.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `0 <= arr[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1.java`](./Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83C\uDF1F Access Daily LeetCode Solutions Repo :** [click here](https://github.com/withaarzoo/LeetCode-Solutions)**

---

---

**Intuition**

When I first saw this problem, I noticed that the goal is to make the array sorted by removing the shortest possible subarray. This means:
1. We should look for any parts of the array that are already sorted and try to retain as much of that as possible.
2. If we have a long sorted prefix (from the start) and a long sorted suffix (from the end), we might only need to remove a small subarray in between to make the entire array sorted.

By focusing on these already sorted sections, we can potentially minimize the length of the subarray that needs to be removed.

---

**Approach**

Here\u2019s the approach I used to solve this problem efficiently:

1. **Find the longest non-decreasing prefix** from the beginning of the array. Let\'s call this `left`. This gives us the starting part of the array that\u2019s already sorted.

2. **Find the longest non-decreasing suffix** from the end of the array. Let\'s call this `right`. This gives us the ending part of the array that\u2019s already sorted.

3. **Check if the entire array is sorted** by verifying if `left` spans the whole array. If so, the answer is `0` because we don\'t need to remove anything.

4. **Calculate minimum removal**:
   - Initially, consider removing either the entire suffix (`n - left - 1` elements) or the entire prefix (`right` elements).
   - Use a two-pointer technique to see if we can merge parts of the prefix and suffix by skipping the smallest possible middle section. This allows us to explore shorter subarrays to remove.

5. **Return the result** which is the minimum number of elements we need to remove.

---

**Complexity**

- **Time complexity**: \\(O(n)\\), since we\u2019re only scanning the array a few times (once for the prefix, once for the suffix, and once for merging with two pointers).
- **Space complexity**: \\(O(1)\\), as we\u2019re only using a few extra variables for indices and result calculation.

---

**Step-by-Step Detailed Explanation**

Each step involves identifying portions of the array that are already sorted and strategically merging them to minimize the middle section that needs removal. This two-pointer technique ensures we find the optimal solution efficiently.

---

_Explanation source: [original post](https://leetcode.com/problems/shortest-subarray-to-be-removed-to-make-array-sorted/solutions/6046262/)_

```java
import java.util.*;

public class Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1 {

    private int helperBinarySearch(int[] arr, int left, int right, int target) {
        // Find the first index where arr[mid] >= target
        // finding lowerbound
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] >= target) right = mid;
            else left = mid + 1;
        }
        return left;
    }

    public int findLengthOfShortestSubarray(int[] arr) {
        int n = arr.length;
        int left = 0, right = n - 1;

        // Find the longest non-decreasing subarray from the left
        while (left + 1 < n && arr[left] <= arr[left + 1]) left++;

        // Find the longest non-decreasing subarray from the right
        while (right - 1 >= 0 && arr[right] >= arr[right - 1]) right--;

        // If the entire array is already sorted
        if (left >= right) return 0;

        // Start with removing either left or right part completely
        int ans = Math.min(n - (left + 1), right);

        // Try to merge the left and right parts
        for (int i = 0; i <= left; i++) {
            int target = arr[i];
            int j = helperBinarySearch(arr, right, n, target);
            ans = Math.min(ans, j - (i + 1));
        }

        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2.java`](./Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2.java)

```java
import java.util.*;

public class Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2 {

    public int findLengthOfShortestSubarray(int[] arr) {
        int right = arr.length - 1;
        while (right > 0 && arr[right] >= arr[right - 1]) {
            right--;
        }

        int ans = right;
        int left = 0;
        while (left < right && (left == 0 || arr[left - 1] <= arr[left])) {
            // find next valid number after arr[left]
            while (right < arr.length && arr[left] > arr[right]) {
                right++;
            }
            // save length of removed subarray
            ans = Math.min(ans, right - left - 1);
            left++;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1574_shortest_subarray_to_be_removed_to_make_array_sorted/java/Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1Test.java)
- [`Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1574_shortest_subarray_to_be_removed_to_make_array_sorted/java/Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
