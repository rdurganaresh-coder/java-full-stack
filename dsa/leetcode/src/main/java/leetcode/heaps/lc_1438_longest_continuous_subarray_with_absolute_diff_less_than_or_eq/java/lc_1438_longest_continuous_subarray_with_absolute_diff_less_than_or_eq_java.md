<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1438 — Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit

### *Heaps & Priority Queues · Array, Queue, Sliding Window, Heap (Priority Queue), Ordered Set, Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1438** | 🟡 Medium | Array, Queue, Sliding Window, Heap (Priority Queue), Ordered Set, Monotonic Queue | [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1.java`](./Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1.java) · [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2.java`](./Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2.java) · [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3.java`](./Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` and an integer `limit`.

Return the size of the **longest non-empty subarray** such that the **absolute** difference between **every pair of elements** in this **subarray** is **less than or equal** to `limit` _._

**Example 1:**

**Input:** nums = [8,2,4,7], limit = 4

**Output:** 2

**Explanation:**

Checking every subarray, where the absolute difference is taken over all pairs of its elements:  
`[8]` with maximum absolute diff `|8-8| = 0 <= 4`.  
`[8,2]` with maximum absolute diff `|8-2| = 6 > 4`.  
`[8,2,4]` with maximum absolute diff `|8-2| = 6 > 4`.  
`[8,2,4,7]` with maximum absolute diff `|8-2| = 6 > 4`.  
`[2]` with maximum absolute diff `|2-2| = 0 <= 4`.  
`[2,4]` with maximum absolute diff `|4-2| = 2 <= 4`.  
`[2,4,7]` with maximum absolute diff `|7-2| = 5 > 4`. Note that the pair `(2, 7)` is not adjacent, but it is still compared.  
`[4]` with maximum absolute diff `|4-4| = 0 <= 4`.  
`[4,7]` with maximum absolute diff `|7-4| = 3 <= 4`.  
`[7]` with maximum absolute diff `|7-7| = 0 <= 4`.  
Therefore, the size of the longest subarray is 2.

**Example 2:**

**Input:** nums = [10,1,2,4,7,2], limit = 5

**Output:** 4

**Explanation:**

The subarray `[2,4,7,2]` is valid because every pair of its elements differs by at most `5`, the largest being `|7-2| = 5`.

It cannot be extended to the left, since `[1,2,4,7,2]` contains the pair `(1, 7)` with `|7-1| = 6 > 5`. Therefore, the size of the longest subarray is 4.

**Example 3:**

**Input:** nums = [4,2,2,2,4,4,2,2], limit = 0

**Output:** 3

**Explanation:**

Since `limit = 0`, every pair of elements in the subarray must be equal, so only runs of identical values qualify.

The longest such run is `[2,2,2]`, of size 3.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `0 <= limit <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1.java`](./Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**To watch the video please click on "Watch On Youtube" option  available the left bottom corner of the thumbnail.**

<!-- **If you want a video for this question please write in the comments** -->

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires finding the longest subarray where the absolute difference between the maximum and minimum elements is less than or equal to a given limit. To achieve this, we can use a sliding window technique combined with two deques to keep track of the minimum and maximum elements within the current window.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Deques for Tracking Min and Max:**
   - Use two deques: `increase` to keep track of the increasing order of elements (for the minimum value) and `decrease` for the decreasing order of elements (for the maximum value).

2. **Sliding Window Technique:**
   - Iterate through the array while maintaining a sliding window.
   - For each element, add it to both deques:
     - Remove elements from the back of `increase` deque until the last element is greater than the current element.
     - Remove elements from the back of `decrease` deque until the last element is less than the current element.
   - Add the current element to the back of both deques.

3. **Adjust Window:**
   - Check the difference between the maximum and minimum elements in the current window (front elements of the `decrease` and `increase` deques respectively).
   - If the difference exceeds the limit, adjust the window by moving the left pointer until the difference is within the limit again.
   - Remove elements from the deques if they are equal to the element at the `left` pointer before incrementing the `left` pointer.

4. **Track Maximum Size:**
   - Calculate the size of the current valid window and update the maximum size if the current size is larger.

**Complexity**

- **Time Complexity:** O(n), where n is the length of the array. Each element is added and removed from the deques at most once, leading to linear time complexity.
- **Space Complexity:** O(n) in the worst case, for the space used by the deques.

**Step by Step Explanation**

**Example**

- Input: `nums = [8, 2, 4, 7]`, `limit = 4`
- Expected Output: `2`

**Initial State**

| Index | Value | Increase Deque | Decrease Deque | Left | Right | Max Length |
|-------|-------|----------------|----------------|------|-------|------------|
|       |       |                |                | 0    |       | 0          |

**Iteration 1: Right = 0**

- Add `8` to both deques.
- Deques after adding: `increase = [8]`, `decrease = [8]`
- Max Length = 1

| Index | Value | Increase Deque | Decrease Deque | Left | Right | Max Length |
|-------|-------|----------------|----------------|------|-------|------------|
| 0     | 8     | [8]            | [8]            | 0    | 0     | 1          |

**Iteration 2: Right = 1**

- Add `2` to `increase` and `decrease`.
- Deques after adding: `increase = [2, 8]`, `decrease = [8, 2]`
- Difference: `8 - 2 = 6` > `4`
- Move `left` to `1`, remove `8` from deques.
- Max Length = 1

| Index | Value | Increase Deque | Decrease Deque | Left | Right | Max Length |
|-------|-------|----------------|----------------|------|-------|------------|
| 1     | 2     | [2]            | [2]            | 1    | 1     | 1          |

**Iteration 3: Right = 2**

- Add `4` to `increase` and `decrease`.
- Deques after adding: `increase = [2, 4]`, `decrease = [4, 2]`
- Difference: `4 - 2 = 2` \u2264 `4`
- Max Length = 2

| Index | Value | Increase Deque | Decrease Deque | Left | Right | Max Length |
|-------|-------|----------------|----------------|------|-------|------------|
| 2     | 4     | [2, 4]         | [4, 2]         | 1    | 2     | 2          |

**Iteration 4: Right = 3**

- Add `7` to `increase` and `decrease`.
- Deques after adding: `increase = [2, 4, 7]`, `decrease = [7, 4, 2]`
- Difference: `7 - 2 = 5` > `4`
- Move `left` to `2`, remove `2` from deques.
- Difference: `7 - 4 = 3` \u2264 `4`
- Max Length = 2

| Index | Value | Increase Deque | Decrease Deque | Left | Right | Max Length |
|-------|-------|----------------|----------------|------|-------|------------|
| 3     | 7     | [4, 7]         | [7, 4]         | 2    | 3     | 2          |

**Final Result**

- The size of the longest subarray with the absolute difference \u2264 `limit` is `2`.

_Explanation source: [original post](https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/solutions/5354780/)_

```java
import java.util.*;

public class Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1 {

    public int longestSubarray(int[] nums, int limit) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> b[0] - a[0]
        );
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])
        );

        int left = 0, maxLength = 0;

        for (int right = 0; right < nums.length; ++right) {
            maxHeap.offer(new int[] { nums[right], right });
            minHeap.offer(new int[] { nums[right], right });

            // Check if the absolute difference between the maximum and minimum values in the current window exceeds the limit
            while (maxHeap.peek()[0] - minHeap.peek()[0] > limit) {
                // Move the left pointer to the right until the condition is satisfied.
                // This ensures we remove the element causing the violation
                left = Math.min(maxHeap.peek()[1], minHeap.peek()[1]) + 1;

                // Remove elements from the heaps that are outside the current window
                while (maxHeap.peek()[1] < left) {
                    maxHeap.poll();
                }
                while (minHeap.peek()[1] < left) {
                    minHeap.poll();
                }
            }

            // Update maxLength with the length of the current valid window
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2.java`](./Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2.java)

```java
import java.util.*;

public class Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2 {

    public int longestSubarray(int[] nums, int limit) {
        // TreeMap to maintain the elements within the current window
        TreeMap<Integer, Integer> window = new TreeMap<>();
        int left = 0, maxLength = 0;

        for (int right = 0; right < nums.length; ++right) {
            window.put(nums[right], window.getOrDefault(nums[right], 0) + 1);

            // Check if the absolute difference between the maximum and minimum values in the current window exceeds the limit
            while (window.lastKey() - window.firstKey() > limit) {
                // Remove the element at the left pointer from the TreeMap
                window.put(nums[left], window.get(nums[left]) - 1);
                if (window.get(nums[left]) == 0) {
                    window.remove(nums[left]);
                }
                // Move the left pointer to the right to exclude the element causing the violation
                ++left;
            }

            // Update maxLength with the length of the current valid window
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3.java`](./Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3.java)

```java
import java.util.*;

public class Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3 {

    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> maxDeque = new LinkedList<>();
        Deque<Integer> minDeque = new LinkedList<>();
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < nums.length; ++right) {
            // Maintain the maxDeque in decreasing order
            while (!maxDeque.isEmpty() && maxDeque.peekLast() < nums[right]) {
                maxDeque.pollLast();
            }
            maxDeque.offerLast(nums[right]);

            // Maintain the minDeque in increasing order
            while (!minDeque.isEmpty() && minDeque.peekLast() > nums[right]) {
                minDeque.pollLast();
            }
            minDeque.offerLast(nums[right]);

            // Check if the current window exceeds the limit
            while (maxDeque.peekFirst() - minDeque.peekFirst() > limit) {
                // Remove the elements that are out of the current window
                if (maxDeque.peekFirst() == nums[left]) {
                    maxDeque.pollFirst();
                }
                if (minDeque.peekFirst() == nums[left]) {
                    minDeque.pollFirst();
                }
                ++left;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1438_longest_continuous_subarray_with_absolute_diff_less_than_or_eq/java/Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1Test.java)
- [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1438_longest_continuous_subarray_with_absolute_diff_less_than_or_eq/java/Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2Test.java)
- [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1438_longest_continuous_subarray_with_absolute_diff_less_than_or_eq/java/Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
