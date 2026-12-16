<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #34 — Find First and Last Position of Element in Sorted Array

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#34** | 🟡 Medium | Array, Binary Search | [`Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1.java`](./Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1.java) · [`Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2.java`](./Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums` sorted in non-decreasing order, find the starting and ending position of a given `target` value.

If `target` is not found in the array, return `[-1, -1]`.

You must write an algorithm with `O(log n)` runtime complexity.

**Example 1:**
    
    
    **Input:** nums = [5,7,7,8,8,10], target = 8
    **Output:** [3,4]
    

**Example 2:**
    
    
    **Input:** nums = [5,7,7,8,8,10], target = 6
    **Output:** [-1,-1]
    

**Example 3:**
    
    
    **Input:** nums = [], target = 0
    **Output:** [-1,-1]
    

**Constraints:**

  * `0 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`
  * `nums` is a non-decreasing array.
  * `-10^9 <= target <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Binary Search Solution — [`Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1.java`](./Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1.java)

#### 📝 Explanation

**Intuition**

Using Binary Search twice for left most value and right most value

---

**Solution Video**

**[⭐️ 34. Find First and Last Position of Element in Sorted Array video is available from here](https://youtu.be/441pamgku74)**

**[](https://youtu.be/441pamgku74)**

■ Timeline of the video
`0:00` Read the question of Find First and Last Position of Element in Sorted Array
`1:16` Demonstrate solution with an example
`6:59` Coding
`9:56` Time Complexity and Space Complexity
`10:14` Step by step algorithm

I created the video in 2022. I write my thought process in the post to support the video. You can understand the question visually with the video and behind the scene with the post.

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**How we think about a solution**

We have a constraint of time complexity $$O(log n)$$ and a description says "Given an array of integers `nums` sorted in non-decreasing order", so we can feel this question is solved by `binary search`.

But a challenging point of this question is that we might multiple targes in the input array, becuase we have to find the starting and ending position of a given target value.

---

⭐️ Points

We might have multiple targets in the input array.

---

The start position and end position can be rephrased as the leftmost index and the rightmost index.

So, for the most part, we use typical binary search, but when we find a target, we need to do these.

---

⭐️ Points

Every time we find one of targets, `keep current index` and execute one of these

- If we try to find left most index, move `right pointer` to `middle pointer - 1`.
- If we try to find right most index, move `left pointer` to `middle pointer + 1`.

Because we need to find a target again between `left and middle pointer` or `right and middle pointer`. If we don't find the new target in the new range, don't worry. The current index you have right now is the most left index or right index.

---

- How we can find the most left index and right index at the same time?

I think it's hard to find the most left index and right index at the same time, so simply we execute binary search twice for the most left index and right index, so that we can focus on one of them.

Let's see a real algorithm!

**Algorithm Overview**

1. Define a class `Solution`.
2. Implement a method `searchRange` that takes a sorted list of integers `nums` and a target integer `target`. This method finds the range of the target value in the input list.

**Detailed Explanation**

1. Define a class named `Solution`.
2. Implement a method `searchRange` within the `Solution` class that takes three parameters: `nums` (a sorted list of integers), `target` (an integer to search for), and `is_searching_left` (a boolean indicating whether to search for the leftmost or rightmost occurrence of the target).

   a. Define a helper method `binary_search` that takes `nums`, `target`, and `is_searching_left` as arguments. This method performs binary search to find the target value and returns the index of either the leftmost or rightmost occurrence of the target value based on the `is_searching_left` parameter.

   b. Initialize `left` to 0, `right` to the length of `nums` minus 1, and `idx` to -1.

   c. Perform a binary search within the `nums` array using a while loop until `left` is less than or equal to `right`.

   d. Calculate the midpoint as `(left + right) // 2`.

   e. Compare the target value with the element at the midpoint of the array (`nums[mid]`):
      - If `nums[mid]` is greater than the target, update `right` to `mid - 1`.
      - If `nums[mid]` is less than the target, update `left` to `mid + 1`.
      - If `nums[mid]` is equal to the target, update `idx` to `mid` and adjust `left` or `right` accordingly based on `is_searching_left`.

   f. Return the index `idx`.

3. Call `binary_search` twice within the `searchRange` method: once to find the leftmost occurrence of the target (`left = binary_search(nums, target, True)`) and once to find the rightmost occurrence of the target (`right = binary_search(nums, target, False)`).

4. Return a list containing the leftmost and rightmost indices of the target: `[left, right]`.

This algorithm uses binary search to efficiently find the leftmost and rightmost occurrences of the target in the sorted array.

**Complexity**

- Time complexity: $$O(log n)$$
The time complexity of the binary search algorithm is $$O(log n)$$ where n is the length of the input array nums. The searchRange method calls binary_search twice, so the overall time complexity remains $$O(log n)$$.

- Space complexity: $$O(1)$$
The space complexity is $$O(1)$$ because the algorithm uses a constant amount of extra space, regardless of the size of the input array. There are no data structures or recursive calls that consume additional space proportional to the input size.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**My previous post and video**

**[⭐️ 121. Best Time To Buy and Sell Stock video is available from here](https://youtu.be/NG4ZDYD4a2o)**

_Explanation source: [original post](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/solutions/6753678/)_

```java
import java.util.*;

public class Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1 {
    public int[] searchRange(int[] nums, int target) {
        int[] result = {-1, -1};
        int left = binarySearch(nums, target, true);
        int right = binarySearch(nums, target, false);
        result[0] = left;
        result[1] = right;
        return result;        
    }

    private int binarySearch(int[] nums, int target, boolean isSearchingLeft) {
        int left = 0;
        int right = nums.length - 1;
        int idx = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (nums[mid] > target) {
                right = mid - 1;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                idx = mid;
                if (isSearchingLeft) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
        }

        return idx;
    }

}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2.java`](./Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2.java)

```java
import java.util.*;

public class Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2 {
    public int[] searchRange(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        int[] result = {-1, -1};

        while (left <= right) {
            int mid = left  + ((right - left) / 2);

            if (nums[mid] == target) {
                result = findEdges(mid, nums, target);
                break;
            }

            else if (target < nums[mid]) {
                right = mid - 1;
            }

            else if (target > nums[mid]) {
                left = mid + 1;
            }
        }

        return result;
    }

    public int[] findEdges(int mid, int[] nums, int target) {
        int left = mid;
        int right = mid;
        int[] result = {left, right};

        while (left >= 0 && nums[left] == target) {
            result[0] = left;
            left --;
        }

        while (right <= nums.length - 1 && nums[right] == target) {
            result[1] = right;
            right ++;
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0034_find_first_and_last_position_of_element_in_sorted_array/java/Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1Test.java)
- [`Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0034_find_first_and_last_position_of_element_in_sorted_array/java/Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
