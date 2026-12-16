<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2779 — Maximum Beauty of an Array After Applying Operation

### *Binary Search · Array, Binary Search, Sliding Window, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2779** | 🟡 Medium | Array, Binary Search, Sliding Window, Sorting | [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1.java`](./Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1.java) · [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2.java`](./Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2.java) · [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3.java`](./Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-beauty-of-an-array-after-applying-operation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` and a **non-negative** integer `k`.

In one operation, you can do the following:

  * Choose an index `i` that **hasn't been chosen before** from the range `[0, nums.length - 1]`.
  * Replace `nums[i]` with any integer from the range `[nums[i] - k, nums[i] + k]`.



The **beauty** of the array is the length of the longest subsequence consisting of equal elements.

Return _the**maximum** possible beauty of the array _`nums` _after applying the operation any number of times._

**Note** that you can apply the operation to each index **only once**.

A **subsequence** of an array is a new array generated from the original array by deleting some elements (possibly none) without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [4,6,1,2], k = 2
    **Output:** 3
    **Explanation:** In this example, we apply the following operations:
    - Choose index 1, replace it with 4 (from range [4,8]), nums = [4,4,1,2].
    - Choose index 3, replace it with 4 (from range [0,4]), nums = [4,4,1,4].
    After the applied operations, the beauty of the array nums is 3 (subsequence consisting of indices 0, 1, and 3).
    It can be proven that 3 is the maximum possible length we can achieve.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,1], k = 10
    **Output:** 4
    **Explanation:** In this example we don't have to apply any operations.
    The beauty of the array nums is 4 (whole array).
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i], k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1.java`](./Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The beauty of the array is the length of the longest **subsequence**.
So we don\'t care about the order of elements,
so we can sort the input `A` first.
<br>

**Explanation**

Sort the input `A` first.
Based on the definition of beauty of an array,
we want to find a window that `max - min <= k * 2`,
which can cover as many elements as possible.

So we can apply the sliding window to solve this problem.
If the window valids `max - min <= k * 2`, we increase the size of window.
If it doesn\'t valid, we simply slide the window.

The window is increased for valid subarray,
and the window never decreses.

Finally we return the size of window,
which is the length of biggest window valids.
<br>

**Complexity**

Time `O(sort)`
Space `O(sort)`
<br>

**Java**

**C++**

**Python**

<br>

**More Similar Sliding Window Problems**

Here are some similar sliding window problems.
Also find more explanations and discussion.
Good luck and have fun.

- 2730. [Find the Longest Semi-Repetitive Substring](https://leetcode.com/problems/find-the-longest-semi-repetitive-substring/discuss/3629621/JavaC%2B%2BPython-Sliding-Window)
- 2555. [Maximize Win From Two Segments](https://leetcode.com/problems/maximize-win-from-two-segments/discuss/3141449/JavaC%2B%2BPython-DP-%2B-Sliding-Segment-O(n))
- 2537. [Count the Number of Good Subarrays](https://leetcode.com/problems/count-the-number-of-good-subarrays/discuss/3052559/C%2B%2BPython-Sliding-Window)
- 2401. [Longest Nice Subarray](https://leetcode.com/problems/longest-nice-subarray/discuss/2527496/Python-Sliding-Window)
- 2398. [Maximum Number of Robots Within Budget](https://leetcode.com/problems/maximum-number-of-robots-within-budget/discuss/2524838/Python-Sliding-Window-O(n))
- 1838. [Frequency of the Most Frequent Element](https://leetcode.com/problems/frequency-of-the-most-frequent-element/discuss/1175090/JavaC%2B%2BPython-Sliding-Window)
- 1493. [Longest Subarray of 1\'s After Deleting One Element](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/discuss/708112/JavaC%2B%2BPython-Sliding-Window-at-most-one-0)
- 1425. [Constrained Subsequence Sum](https://leetcode.com/problems/constrained-subsequence-sum/discuss/597751/JavaC++Python-O(N)-Decreasing-Deque)
- 1358. [Number of Substrings Containing All Three Characters](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/discuss/516977/JavaC++Python-Easy-and-Concise)
- 1248. [Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/discuss/419378/JavaC%2B%2BPython-Sliding-Window-atMost(K)-atMost(K-1))
- 1234. [Replace the Substring for Balanced String](https://leetcode.com/problems/replace-the-substring-for-balanced-string/discuss/408978/javacpython-sliding-window/)
- 1004. [Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/discuss/247564/JavaC%2B%2BPython-Sliding-Window)
-  930. [Binary Subarrays With Sum](https://leetcode.com/problems/binary-subarrays-with-sum/discuss/186683/)
-  992. [Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/discuss/523136/JavaC%2B%2BPython-Sliding-Window)
-  904. [Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/discuss/170740/Sliding-Window-for-K-Elements)
-  862. [Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/discuss/143726/C%2B%2BJavaPython-O(N)-Using-Deque)
-  209. [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/discuss/433123/JavaC++Python-Sliding-Window)
<br>

_Explanation source: [original post](https://leetcode.com/problems/maximum-beauty-of-an-array-after-applying-operation/solutions/3771308/)_

```java
import java.util.*;

public class Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1 {

    public int maximumBeauty(int[] nums, int k) {
        Arrays.sort(nums);
        int maxBeauty = 0;

        for (int i = 0; i < nums.length; i++) {
            // Find the farthest index where the value is within the range [nums[i], nums[i] + 2*k]
            int upperBound = findUpperBound(nums, nums[i] + 2 * k);
            // Update the maximum beauty based on the current range
            maxBeauty = Math.max(maxBeauty, upperBound - i + 1);
        }
        return maxBeauty;
    }

    // Helper function to find the largest index where arr[index] <= val
    private int findUpperBound(int[] arr, int val) {
        int low = 0, high = arr.length - 1, result = 0;

        // Perform binary search to find the upper bound
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] <= val) {
                result = mid; // Update the result and move to the right half
                low = mid + 1;
            } else {
                high = mid - 1; // Move to the left half
            }
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2.java`](./Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2.java)

```java
import java.util.*;

public class Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2 {

    public int maximumBeauty(int[] nums, int k) {
        Arrays.sort(nums);
        int right = 0; // Pointer for the end of the valid range
        int maxBeauty = 0;

        // Iterate through the array with the left pointer
        for (int left = 0; left < nums.length; left++) {
            // Expand the right pointer while the range condition is met
            while (right < nums.length && nums[right] - nums[left] <= 2 * k) {
                right++;
            }
            // Update the maximum beauty based on the current range
            // We do not add 1 here as right is already pointing to one position beyond the valid range.
            maxBeauty = Math.max(maxBeauty, right - left);
        }
        return maxBeauty;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3.java`](./Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3.java)

```java
import java.util.*;

public class Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3 {

    public int maximumBeauty(int[] nums, int k) {
        // If there's only one element, the maximum beauty is 1
        if (nums.length == 1) return 1;

        int maxBeauty = 0;
        int maxValue = 0;

        // Find the maximum value in the array
        for (int num : nums) maxValue = Math.max(maxValue, num);

        // Create an array to keep track of the count changes
        int[] count = new int[maxValue + 1];

        // Update the count array for each value's range [val - k, val + k]
        for (int num : nums) {
            count[Math.max(num - k, 0)]++; // Increment at the start of the range
            count[Math.min(num + k + 1, maxValue)]--; // Decrement after the range
        }

        int currentSum = 0; // Tracks the running sum of counts
        // Calculate the prefix sum and find the maximum value
        for (int val : count) {
            currentSum += val;
            maxBeauty = Math.max(maxBeauty, currentSum);
        }

        return maxBeauty;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2779_maximum_beauty_of_an_array_after_applying_operation/java/Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1Test.java)
- [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2779_maximum_beauty_of_an_array_after_applying_operation/java/Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2Test.java)
- [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2779_maximum_beauty_of_an_array_after_applying_operation/java/Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
