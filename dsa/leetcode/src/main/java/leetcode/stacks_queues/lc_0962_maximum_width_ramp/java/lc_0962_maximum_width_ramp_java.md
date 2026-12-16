<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #962 — Maximum Width Ramp

### *Stacks & Queues · Array, Two Pointers, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#962** | 🟡 Medium | Array, Two Pointers, Stack, Monotonic Stack | [`Solution0962_MaximumWidthRamp_Approach1.java`](./Solution0962_MaximumWidthRamp_Approach1.java) · [`Solution0962_MaximumWidthRamp_Approach2.java`](./Solution0962_MaximumWidthRamp_Approach2.java) · [`Solution0962_MaximumWidthRamp_Approach3.java`](./Solution0962_MaximumWidthRamp_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-width-ramp/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **ramp** in an integer array `nums` is a pair `(i, j)` for which `i < j` and `nums[i] <= nums[j]`. The **width** of such a ramp is `j - i`.

Given an integer array `nums`, return _the maximum width of a**ramp** in _`nums`. If there is no **ramp** in `nums`, return `0`.

**Example 1:**
    
    
    **Input:** nums = [6,0,8,2,1,5]
    **Output:** 4
    **Explanation:** The maximum width ramp is achieved at (i, j) = (1, 5): nums[1] = 0 and nums[5] = 5.
    

**Example 2:**
    
    
    **Input:** nums = [9,8,1,0,1,9,4,0,4,1]
    **Output:** 7
    **Explanation:** The maximum width ramp is achieved at (i, j) = (2, 9): nums[2] = 1 and nums[9] = 1.
    

**Constraints:**

  * `2 <= nums.length <= 5 * 10^4`
  * `0 <= nums[i] <= 5 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0962_MaximumWidthRamp_Approach1.java`](./Solution0962_MaximumWidthRamp_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Access daily LeetCode Solutions Repo :** [click here](https://github.com/withaarzoo/LeetCode-Solutions)**

---

---

**Intuition**

The problem asks to find the maximum width of a ramp `(i, j)` such that `i < j` and `nums[i] <= nums[j]`. A brute-force approach would be to check every possible pair, but this would be inefficient for large arrays. The key observation is that we can use a **monotonic decreasing stack** to store potential candidates for `i`, and then we iterate from the back of the array to find the largest possible `j`.

---

**Approach**

1. **Monotonic Stack**: We traverse the array and maintain a stack of indices where the values of `nums` are in decreasing order. This ensures that when we later iterate over the array from right to left, we can quickly find an index `i` such that `nums[i] <= nums[j]`.

2. **Finding the Maximum Width**: Starting from the rightmost index `j`, for each index, we pop from the stack until the top of the stack has an index `i` where `nums[i] <= nums[j]`. We then compute the width `j - i` and update the maximum width.

**Complexity**

- **Time Complexity**: The time complexity is $$O(n)$$ where `n` is the length of the `nums` array. We traverse the array twice: once to build the stack and once to compute the maximum width.
- **Space Complexity**: The space complexity is $$O(n)$$ because we are using a stack to store the indices.

---

**Step-by-Step Detailed Explanation**

1. **Monotonic Stack Construction**:
   - We iterate through the array from left to right, and for every index `i`, if the stack is empty or `nums[i]` is less than the value at the index on the top of the stack, we push the index `i` onto the stack. This helps to maintain a decreasing sequence of indices in terms of their `nums` values.

2. **Finding Maximum Width**:
   - After building the stack, we iterate the array from the end (`j = n - 1`) to the beginning. For each index `j`, we pop from the stack while the top of the stack has an index `i` such that `nums[i] <= nums[j]`. For every valid ramp, we calculate the width `j - i` and update the maximum width.

3. **Result**: Once we\'ve traversed the array, the maximum width will be stored in the `maxWidth` variable.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-width-ramp/solutions/5893635/)_

```java
import java.util.*;

public class Solution0962_MaximumWidthRamp_Approach1 {

    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        int maxWidth = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if (nums[i] <= nums[j]) {
                    maxWidth = Math.max(maxWidth, j - i);
                }
            }
        }
        return maxWidth;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0962_MaximumWidthRamp_Approach2.java`](./Solution0962_MaximumWidthRamp_Approach2.java)

```java
import java.util.*;

public class Solution0962_MaximumWidthRamp_Approach2 {

    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        Integer[] indices = new Integer[n];

        // Initialize the array with indices
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        // Sort indices based on corresponding values in nums and ensure stability
        Arrays.sort(indices, (i, j) ->
            nums[i] != nums[j] ? nums[i] - nums[j] : i - j
        );

        int minIndex = n; // Minimum index encountered so far
        int maxWidth = 0;

        // Calculate maximum width ramp
        for (int i : indices) {
            maxWidth = Math.max(maxWidth, i - minIndex);
            minIndex = Math.min(minIndex, i);
        }

        return maxWidth;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0962_MaximumWidthRamp_Approach3.java`](./Solution0962_MaximumWidthRamp_Approach3.java)

```java
import java.util.*;

public class Solution0962_MaximumWidthRamp_Approach3 {

    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        int[] rightMax = new int[n];

        // Fill rightMax array with the maximum values from the right
        rightMax[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], nums[i]);
        }

        int left = 0, right = 0;
        int maxWidth = 0;

        // Traverse the array using left and right pointers
        while (right < n) {
            // Move left pointer forward if current left exceeds rightMax
            while (left < right && nums[left] > rightMax[right]) {
                left++;
            }
            maxWidth = Math.max(maxWidth, right - left);
            right++;
        }

        return maxWidth;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0962_MaximumWidthRamp_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0962_maximum_width_ramp/java/Solution0962_MaximumWidthRamp_Approach1Test.java)
- [`Solution0962_MaximumWidthRamp_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0962_maximum_width_ramp/java/Solution0962_MaximumWidthRamp_Approach2Test.java)
- [`Solution0962_MaximumWidthRamp_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0962_maximum_width_ramp/java/Solution0962_MaximumWidthRamp_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
