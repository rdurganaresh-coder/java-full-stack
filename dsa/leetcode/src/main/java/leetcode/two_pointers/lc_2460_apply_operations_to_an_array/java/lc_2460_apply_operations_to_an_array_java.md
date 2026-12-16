<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2460 — Apply Operations to an Array

### *Sliding Window & Two Pointers · Array, Two Pointers, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2460** | 🟢 Easy | Array, Two Pointers, Simulation | [`Solution2460_ApplyOperationsToAnArray_Approach1.java`](./Solution2460_ApplyOperationsToAnArray_Approach1.java) · [`Solution2460_ApplyOperationsToAnArray_Approach2.java`](./Solution2460_ApplyOperationsToAnArray_Approach2.java) · [`Solution2460_ApplyOperationsToAnArray_Approach3.java`](./Solution2460_ApplyOperationsToAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/apply-operations-to-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of size `n` consisting of **non-negative** integers.

You need to apply `n - 1` operations to this array where, in the `i^th` operation (**0-indexed**), you will apply the following on the `i^th` element of `nums`:

  * If `nums[i] == nums[i + 1]`, then multiply `nums[i]` by `2` and set `nums[i + 1]` to `0`. Otherwise, you skip this operation.



After performing **all** the operations, **shift** all the `0`'s to the **end** of the array.

  * For example, the array `[1,0,2,0,0,1]` after shifting all its `0`'s to the end, is `[1,2,1,0,0,0]`.



Return _the resulting array_.

**Note** that the operations are applied **sequentially** , not all at once.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,1,1,0]
    **Output:** [1,4,2,0,0,0]
    **Explanation:** We do the following operations:
    - i = 0: nums[0] and nums[1] are not equal, so we skip this operation.
    - i = 1: nums[1] and nums[2] are equal, we multiply nums[1] by 2 and change nums[2] to 0. The array becomes [1,**_4_** ,**_0_** ,1,1,0].
    - i = 2: nums[2] and nums[3] are not equal, so we skip this operation.
    - i = 3: nums[3] and nums[4] are equal, we multiply nums[3] by 2 and change nums[4] to 0. The array becomes [1,4,0,**_2_** ,**_0_** ,0].
    - i = 4: nums[4] and nums[5] are equal, we multiply nums[4] by 2 and change nums[5] to 0. The array becomes [1,4,0,2,**_0_** ,**_0_**].
    After that, we shift the 0's to the end, which gives the array [1,4,2,0,0,0].
    

**Example 2:**
    
    
    **Input:** nums = [0,1]
    **Output:** [1,0]
    **Explanation:** No operation can be applied, we just shift the 0 to the end.
    

**Constraints:**

  * `2 <= nums.length <= 2000`
  * `0 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2460_ApplyOperationsToAnArray_Approach1.java`](./Solution2460_ApplyOperationsToAnArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube**

---

**🚀 Beats 100% | In-Place Processing + Zero Shifting | Apply Operations on Array**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

Given an array `nums`, perform the following operations:
1. If `nums[i] == nums[i+1]`, double `nums[i]` and set `nums[i+1] = 0`.
2. Shift all nonzero elements to the left, keeping the order the same.

**Example**

**Input**

**Output**

**Explanation**

- `2 + 2 = 4`, `nums[1] = 0`.
- `4 + 4 = 8`, `nums[4] = 0`.
- Shift nonzero elements left.

---

**🚀 Approach Overview**

**🔹 **Key Observations**

1. **Iterate through `nums`** and check adjacent elements.
2. **If equal, double the value** and set the next to `0`.
3. **Use a new array** to place nonzero elements sequentially.

**🔹 **Strategy**

1. Traverse `nums`, applying the doubling rule.
2. Store the results in `newNums`, ensuring order is preserved.
3. Return the modified array.

---

**⏳ Complexity Analysis**

- **Time Complexity:** `O(N)`, since we traverse the array once.
- **Space Complexity:** `O(N)`, for storing results.

---

**📝 Code Implementation**

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python3 Solution**

---

**🔴 C Solution**

---

**🟠 C# Solution**

---

**🟡 JavaScript Solution**

---

**🟣 TypeScript Solution**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-to-an-array/solutions/6479387/)_

```java
import java.util.*;

public class Solution2460_ApplyOperationsToAnArray_Approach1 {

    public int[] applyOperations(int[] nums) {
        int n = nums.length;
        int[] modifiedNums = new int[n];
        int zeroCount = 0;

        // Step 1: Apply operations on the array
        for (int index = 0; index < n - 1; index++) {
            if (nums[index] == nums[index + 1] && nums[index] != 0) {
                nums[index] *= 2;
                nums[index + 1] = 0;
            }
        }

        // Step 2: Move non-zero elements to the front
        for (int num : nums) {
            if (num != 0) {
                modifiedNums[zeroCount++] = num;
            }
        }

        // Step 3: Append zeros to maintain the original size
        while (zeroCount < n) {
            modifiedNums[zeroCount++] = 0;
        }

        return modifiedNums;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2460_ApplyOperationsToAnArray_Approach2.java`](./Solution2460_ApplyOperationsToAnArray_Approach2.java)

```java
import java.util.*;

public class Solution2460_ApplyOperationsToAnArray_Approach2 {

    public int[] applyOperations(int[] nums) {
        int n = nums.length;

        // Step 1: Apply operations on the array
        for (int index = 0; index < n - 1; index++) {
            if (nums[index] == nums[index + 1] && nums[index] != 0) {
                nums[index] *= 2;
                nums[index + 1] = 0;
            }
        }

        // Step 2: Shift non-zero elements to the beginning
        int nonZeroIndex = 0;
        for (int iterateIndex = 0; iterateIndex < n; iterateIndex++) {
            if (nums[iterateIndex] != 0) {
                nums[nonZeroIndex++] = nums[iterateIndex];
            }
        }

        // Step 3: Fill the remaining positions with zeros
        while (nonZeroIndex < n) {
            nums[nonZeroIndex++] = 0;
        }

        return nums;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2460_ApplyOperationsToAnArray_Approach3.java`](./Solution2460_ApplyOperationsToAnArray_Approach3.java)

```java
import java.util.*;

public class Solution2460_ApplyOperationsToAnArray_Approach3 {

    public int[] applyOperations(int[] nums) {
        int n = nums.length;
        int writeIndex = 0; // Pointer to place non-zero elements

        for (int index = 0; index < n; index++) {
            // Step 1: Merge adjacent equal elements if they are non-zero
            if (
                index < n - 1 &&
                nums[index] == nums[index + 1] &&
                nums[index] != 0
            ) {
                nums[index] *= 2;
                nums[index + 1] = 0;
            }

            // Step 2: Shift non-zero elements to the front
            if (nums[index] != 0) {
                if (index != writeIndex) {
                    int temp = nums[index];
                    nums[index] = nums[writeIndex];
                    nums[writeIndex] = temp;
                }
                writeIndex++;
            }
        }

        return nums;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2460_ApplyOperationsToAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2460_apply_operations_to_an_array/java/Solution2460_ApplyOperationsToAnArray_Approach1Test.java)
- [`Solution2460_ApplyOperationsToAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2460_apply_operations_to_an_array/java/Solution2460_ApplyOperationsToAnArray_Approach2Test.java)
- [`Solution2460_ApplyOperationsToAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2460_apply_operations_to_an_array/java/Solution2460_ApplyOperationsToAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
