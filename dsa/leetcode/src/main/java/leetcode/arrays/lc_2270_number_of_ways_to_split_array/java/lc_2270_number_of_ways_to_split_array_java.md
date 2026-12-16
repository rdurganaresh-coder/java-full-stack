<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2270 — Number of Ways to Split Array

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2270** | 🟡 Medium | Array, Prefix Sum | [`Solution2270_NumberOfWaysToSplitArray_Approach1.java`](./Solution2270_NumberOfWaysToSplitArray_Approach1.java) · [`Solution2270_NumberOfWaysToSplitArray_Approach2.java`](./Solution2270_NumberOfWaysToSplitArray_Approach2.java) · [`Solution2270_NumberOfWaysToSplitArray_Approach3.java`](./Solution2270_NumberOfWaysToSplitArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-split-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of length `n`.

`nums` contains a **valid split** at index `i` if the following are true:

  * The sum of the first `i + 1` elements is **greater than or equal to** the sum of the last `n - i - 1` elements.
  * There is **at least one** element to the right of `i`. That is, `0 <= i < n - 1`.



Return _the number of**valid splits** in_ `nums`.

**Example 1:**
    
    
    **Input:** nums = [10,4,-8,7]
    **Output:** 2
    **Explanation:** 
    There are three ways of splitting nums into two non-empty parts:
    - Split nums at index 0. Then, the first part is [10], and its sum is 10. The second part is [4,-8,7], and its sum is 3. Since 10 >= 3, i = 0 is a valid split.
    - Split nums at index 1. Then, the first part is [10,4], and its sum is 14. The second part is [-8,7], and its sum is -1. Since 14 >= -1, i = 1 is a valid split.
    - Split nums at index 2. Then, the first part is [10,4,-8], and its sum is 6. The second part is [7], and its sum is 7. Since 6 < 7, i = 2 is not a valid split.
    Thus, the number of valid splits in nums is 2.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,1,0]
    **Output:** 2
    **Explanation:** 
    There are two valid splits in nums:
    - Split nums at index 1. Then, the first part is [2,3], and its sum is 5. The second part is [1,0], and its sum is 1. Since 5 >= 1, i = 1 is a valid split. 
    - Split nums at index 2. Then, the first part is [2,3,1], and its sum is 6. The second part is [0], and its sum is 0. Since 6 >= 0, i = 2 is a valid split.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `-10^5 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2270_NumberOfWaysToSplitArray_Approach1.java`](./Solution2270_NumberOfWaysToSplitArray_Approach1.java)

```java
import java.util.*;

public class Solution2270_NumberOfWaysToSplitArray_Approach1 {

    public int waysToSplitArray(int[] nums) {
        int n = nums.length;
        // Prefix sum array to store cumulative sums
        long[] prefSum = new long[n];
        prefSum[0] = nums[0];

        // Build prefix sum array
        for (int i = 1; i < n; i++) {
            prefSum[i] = prefSum[i - 1] + nums[i];
        }

        int count = 0;
        // Check each possible split position
        for (int i = 0; i < n - 1; i++) {
            // Sum of left part (0 to i)
            long leftSum = prefSum[i];
            // Sum of right part (i+1 to n-1)
            long rightSum = prefSum[n - 1] - prefSum[i];

            if (leftSum >= rightSum) {
                count++;
            }
        }

        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2270_NumberOfWaysToSplitArray_Approach2.java`](./Solution2270_NumberOfWaysToSplitArray_Approach2.java)

```java
import java.util.*;

public class Solution2270_NumberOfWaysToSplitArray_Approach2 {

    public int waysToSplitArray(int[] nums) {
        // Keep track of sum of elements on left and right sides
        long leftSum = 0, rightSum = 0;

        // Initially all elements are on right side
        for (int num : nums) {
            rightSum += num;
        }

        int count = 0;
        // Try each possible split position
        for (int i = 0; i < nums.length - 1; i++) {
            // Move current element from right to left side
            leftSum += nums[i];
            rightSum -= nums[i];

            // Check if this creates a valid split
            if (leftSum >= rightSum) {
                count++;
            }
        }

        return count;
    }
}
```

### 💡 Approach 3: Detailed Explanation Total Sum | Prefix Sum 100%Beats — [`Solution2270_NumberOfWaysToSplitArray_Approach3.java`](./Solution2270_NumberOfWaysToSplitArray_Approach3.java)

#### 📝 Explanation

**🌟 **Intuition**

The task requires finding the number of ways to split the array such that the **sum of the left part is greater than or equal to the sum of the right part**.

To solve this, consider:
- **Brute force approach**: For every possible split, calculate the sum of the left and right parts. This is inefficient as it involves recalculating sums repeatedly for each split, leading to $$O(n^2)$$ time complexity.
- **Optimized approach**: Use a **running sum** technique where:
  1. Precompute the total sum of the array.
  2. Dynamically update the left and right sums as you traverse the array.
This reduces redundant calculations and ensures a linear $$O(n)$$ solution.

---

**🛠️ **Approach**

**1️⃣ **Precompute the Total Sum**

- Calculate the **total sum** of the array (`rightSideSum`). This represents the initial sum of the "right side" before any split.

**2️⃣ **Simulate Splits Efficiently**

- Use two variables:
  - `leftSideSum` initialized to 0.
  - `rightSideSum` initialized to the total sum of the array.
- Traverse the array:
  - For each split at index `i`, update:
    - Add `nums[i]` to `leftSideSum` (growing the left part).
    - Subtract `nums[i]` from `rightSideSum` (shrinking the right part).
  - Check the condition: **`leftSideSum >= rightSideSum`**.

**3️⃣ **Count Valid Splits**

- For every valid split (where the condition is satisfied), increment the count.

---

**📊 **Complexity**

- **Time Complexity**:
  $$O(n)$$ — Two passes: one for the total sum and one for simulating splits.
- **Space Complexity**:
  $$O(1)$$ — Only a few variables are used for computations.

---

**📋 **Example Walkthrough**

Consider the input:
`nums = [10, 4, 1, 3, 5]`

**Step 1: Compute Total Sum**

- `rightSideSum = 10 + 4 + 1 + 3 + 5 = 23`

**Step 2: Simulate Splits**

- Initialize `leftSideSum = 0` and `rightSideSum = 23`.

| **Index** | **Left Side Sum** | **Right Side Sum** | **Condition (`>=`)?** | **Valid Split?** |
|-----------|--------------------|--------------------|------------------------|------------------|
| 0         | 10                 | 13                 | ❌ No                  | No               |
| 1         | 14                 | 9                  | ✅ Yes                 | Yes              |
| 2         | 15                 | 8                  | ✅ Yes                 | Yes              |
| 3         | 18                 | 5                  | ✅ Yes                 | Yes              |

- **Result**: 3 valid splits.

---

**🌈 **Detailed Steps**

**Step 1: Precompute the Total Sum**

- Sum up all the elements in `nums` to get `rightSideSum`.
- This value represents the entire array sum before any split.

---

**Step 2: Traverse and Simulate Splits**

- Use a loop to iterate through each index except the last one (splits are made between elements).
- For each index:
  1. Add the current element to `leftSideSum`.
  2. Subtract the current element from `rightSideSum`.
  3. Check the condition: **`leftSideSum >= rightSideSum`**. If true, increment the count of valid splits.

---

**Step 3: Return the Count**

- After the loop, return the total count of valid splits.
**First Video Solution Show Some Support I Am Nervous**

---

**💻 **Code**

**Prefix Sume Method**

**Runing Sum Method**

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-split-array/solutions/6220697/)_

```java
import java.util.*;

public class Solution2270_NumberOfWaysToSplitArray_Approach3 {
    public int waysToSplitArray(int[] nums) {
        long leftSum = 0, rightSum = 0;
        for (int num : nums) {
            rightSum += num;
        }

        int validSplits = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            leftSum += nums[i];
            rightSum -= nums[i];
            if (leftSum >= rightSum) {
                validSplits++;
            }
        }

        return validSplits;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2270_NumberOfWaysToSplitArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2270_number_of_ways_to_split_array/java/Solution2270_NumberOfWaysToSplitArray_Approach1Test.java)
- [`Solution2270_NumberOfWaysToSplitArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2270_number_of_ways_to_split_array/java/Solution2270_NumberOfWaysToSplitArray_Approach2Test.java)
- [`Solution2270_NumberOfWaysToSplitArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2270_number_of_ways_to_split_array/java/Solution2270_NumberOfWaysToSplitArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
