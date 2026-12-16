<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2134 — Minimum Swaps to Group All 1's Together II

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2134** | 🟡 Medium | Array, Sliding Window | [`Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach1.java`](./Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach1.java) · [`Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2.java`](./Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2.java) · [`Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach3.java`](./Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-swaps-to-group-all-1s-together-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **swap** is defined as taking two **distinct** positions in an array and swapping the values in them.

A **circular** array is defined as an array where we consider the **first** element and the **last** element to be **adjacent**.

Given a **binary** **circular** array `nums`, return _the minimum number of swaps required to group all_`1` _'s present in the array together at**any location**_.

**Example 1:**
    
    
    **Input:** nums = [0,1,0,1,1,0,0]
    **Output:** 1
    **Explanation:** Here are a few of the ways to group all the 1's together:
    [0,_0_ ,_1_ ,1,1,0,0] using 1 swap.
    [0,1,_1_ ,1,_0_ ,0,0] using 1 swap.
    [1,1,0,0,0,0,1] using 2 swaps (using the circular property of the array).
    There is no way to group all 1's together with 0 swaps.
    Thus, the minimum number of swaps required is 1.
    

**Example 2:**
    
    
    **Input:** nums = [0,1,1,1,0,0,1,1,0]
    **Output:** 2
    **Explanation:** Here are a few of the ways to group all the 1's together:
    [1,1,1,0,0,0,0,1,1] using 2 swaps (using the circular property of the array).
    [1,1,1,1,1,0,0,0,0] using 2 swaps.
    There is no way to group all 1's together with 0 or 1 swaps.
    Thus, the minimum number of swaps required is 2.
    

**Example 3:**
    
    
    **Input:** nums = [1,1,0,0,1]
    **Output:** 0
    **Explanation:** All the 1's are already grouped together due to the circular property of the array.
    Thus, the minimum number of swaps required is 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach1.java`](./Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

*Intuition*:
Whenever you are faced with a circular array question, you can just append the array to itself to get rid of the circular array part of the problem

***Explanation***:
* Count number of ones in nums, let the number of ones be stored in the variable `ones`
* Append nums to nums because we have to look at it as a circular array
* Find the maximum number of ones in a window of size `ones` in the new array
* Number of swaps = `ones` - maximum number of ones in a window of size `ones`

We can also solve the same in O(1) space. Loop through the array twice:

_Explanation source: [original post](https://leetcode.com/problems/minimum-swaps-to-group-all-1s-together-ii/solutions/1676865/)_

```java
import java.util.*;

public class Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach1 {

    public int minSwaps(int[] nums) {
        // Calculate the minimum swaps needed to group all 1s or all 0s together
        int op1 = minSwapsHelper(nums, 0); // Grouping all 0s together
        int op2 = minSwapsHelper(nums, 1); // Grouping all 1s together
        return Math.min(op1, op2);
    }

    // Helper function to calculate the minimum swaps required to group all `val` together
    public int minSwapsHelper(int[] data, int val) {
        int length = data.length;
        int[] rightSuffixSum = new int[length + 1];

        // Construct the suffix sum array for counting opposite values (val ^ 1)
        for (int i = length - 1; i >= 0; i--) {
            rightSuffixSum[i] = rightSuffixSum[i + 1];
            if (data[i] == (val ^ 1)) rightSuffixSum[i]++;
        }
        // Total zeros in the array if `val` is 1 (or vice versa)
        int totalSwapsNeeded = rightSuffixSum[0];
        // Track current number of required swaps in the current segment
        int currentSwapCount = 0;
        int minimumSwaps =
            totalSwapsNeeded - rightSuffixSum[length - totalSwapsNeeded];

        // Iterate to find the minimum swaps by sliding the potential block of grouped `val`
        for (int i = 0; i < totalSwapsNeeded; i++) {
            if (data[i] == (val ^ 1)) currentSwapCount++;
            int remaining = (totalSwapsNeeded - i - 1);
            int requiredSwaps =
                ((i + 1) - currentSwapCount) +
                (remaining - rightSuffixSum[length - remaining]);
            minimumSwaps = Math.min(minimumSwaps, requiredSwaps);
        }
        return minimumSwaps;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2.java`](./Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2.java)

```java
import java.util.*;

public class Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2 {

    public int minSwaps(int[] nums) {
        // Calculate the minimum swaps needed to group all 1s or all 0s together
        int op1 = minSwapsHelper(nums, 0); // Grouping all 0s together
        int op2 = minSwapsHelper(nums, 1); // Grouping all 1s together
        return Math.min(op1, op2);
    }

    // Helper function to calculate the minimum swaps required
    // to group all `val` together
    public int minSwapsHelper(int[] data, int val) {
        int length = data.length;
        int totalValCount = 0;

        // Count the total number of `val` in the array
        for (int i = length - 1; i >= 0; i--) {
            if (data[i] == val) totalValCount++;
        }

        // If there is no `val` or the array is full of `val`,
        // no swaps are needed
        if (totalValCount == 0 || totalValCount == length) return 0;

        int start = 0, end = 0;
        int maxValInWindow = 0, currentValInWindow = 0;

        // Initial window setup: count the number of `val` in
        // the first window of size `totalValCount`
        while (end < totalValCount) {
            if (data[end++] == val) currentValInWindow++;
        }
        maxValInWindow = Math.max(maxValInWindow, currentValInWindow);

        // Slide the window across the array to find the
        // maximum number of `val` in any window
        while (end < length) {
            if (data[start++] == val) currentValInWindow--;
            if (data[end++] == val) currentValInWindow++;
            maxValInWindow = Math.max(maxValInWindow, currentValInWindow);
        }

        // Minimum swaps are the total `val` minus
        // the maximum found in any window
        return totalValCount - maxValInWindow;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach3.java`](./Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach3.java)

```java
import java.util.*;

public class Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach3 {

    public int minSwaps(int[] nums) {
        // Initialize minimum swaps to a large value
        int minimumSwaps = Integer.MAX_VALUE;

        // Calculate the total number of 1s in the array
        int totalOnes = 0;
        for (int num : nums) {
            totalOnes += num;
        }

        // Initialize the count of 1s in the current window
        int onesCount = nums[0];
        int end = 0;

        // Slide the window across the array
        for (int start = 0; start < nums.length; ++start) {
            // Adjust onesCount by removing the element that is sliding out of
            // the window
            if (start != 0) {
                onesCount -= nums[start - 1];
            }

            // Expand the window to the right until it reaches the desired size
            while (end - start + 1 < totalOnes) {
                end++;
                onesCount += nums[end % nums.length];
            }

            // Update the minimum number of swaps needed
            minimumSwaps = Math.min(minimumSwaps, totalOnes - onesCount);
        }

        return minimumSwaps;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2134_minimum_swaps_to_group_all_1_s_together_ii/java/Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach1Test.java)
- [`Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2134_minimum_swaps_to_group_all_1_s_together_ii/java/Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2Test.java)
- [`Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2134_minimum_swaps_to_group_all_1_s_together_ii/java/Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
