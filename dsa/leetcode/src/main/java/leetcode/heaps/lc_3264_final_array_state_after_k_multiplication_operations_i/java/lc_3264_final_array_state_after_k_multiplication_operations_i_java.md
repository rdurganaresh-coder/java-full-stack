<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3264 — Final Array State After K Multiplication Operations I

### *Heaps & Priority Queues · Array, Math, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3264** | 🟢 Easy | Array, Math, Heap (Priority Queue), Simulation | [`Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1.java`](./Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1.java) · [`Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2.java`](./Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2.java) | [Open Problem](https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`, an integer `k`, and an integer `multiplier`.

You need to perform `k` operations on `nums`. In each operation:

  * Find the **minimum** value `x` in `nums`. If there are multiple occurrences of the minimum value, select the one that appears **first**.
  * Replace the selected minimum value `x` with `x * multiplier`.



Return an integer array denoting the _final state_ of `nums` after performing all `k` operations.

**Example 1:**

**Input:** nums = [2,1,3,5,6], k = 5, multiplier = 2

**Output:** [8,4,6,5,6]

**Explanation:**

Operation | Result  
---|---  
After operation 1 | [2, 2, 3, 5, 6]  
After operation 2 | [4, 2, 3, 5, 6]  
After operation 3 | [4, 4, 3, 5, 6]  
After operation 4 | [4, 4, 6, 5, 6]  
After operation 5 | [8, 4, 6, 5, 6]  
  
**Example 2:**

**Input:** nums = [1,2], k = 3, multiplier = 4

**Output:** [16,8]

**Explanation:**

Operation | Result  
---|---  
After operation 1 | [4, 2]  
After operation 2 | [4, 8]  
After operation 3 | [16, 8]  
  
**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`
  * `1 <= k <= 10`
  * `1 <= multiplier <= 5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1.java`](./Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Dry Run few examples and observe how you can optimize further

***Easy Video Explanation***

**Brute Force**

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(N*K)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(1)

**Using Priority Queue**

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(K*log(N))

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(N)

**If you like the solution Please Upvote and subscribe to my youtube channel**

***It Motivates me to record more videos***

*Thank you* \uD83D\uDE00

_Explanation source: [original post](https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-i/solutions/5687544/)_

```java
import java.util.*;

public class Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1 {

    public int[] getFinalState(int[] nums, int k, int multiplier) {
        int n = nums.length;

        for (int j = 0; j < k; j++) {
            // Find the index of the smallest element in the array
            int minIndex = 0;
            for (int i = 0; i < n; i++) {
                if (nums[i] < nums[minIndex]) {
                    minIndex = i;
                }
            }

            // Multiply the smallest element by the multiplier
            nums[minIndex] *= multiplier;
        }

        return nums;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2.java`](./Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2.java)

```java
import java.util.*;

public class Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2 {

    public int[] getFinalState(int[] nums, int k, int multiplier) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> {
            int valueComparison = Integer.compare(a[0], b[0]);
            if (valueComparison == 0) {
                return Integer.compare(a[1], b[1]);
            }
            return valueComparison;
        });

        for (int i = 0; i < nums.length; i++) {
            heap.offer(new int[] { nums[i], i });
        }

        while (k-- > 0) {
            int[] smallest = heap.poll();
            int index = smallest[1];

            nums[index] *= multiplier;
            heap.offer(new int[] { nums[index], index });
        }

        return nums;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3264_final_array_state_after_k_multiplication_operations_i/java/Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1Test.java)
- [`Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3264_final_array_state_after_k_multiplication_operations_i/java/Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
