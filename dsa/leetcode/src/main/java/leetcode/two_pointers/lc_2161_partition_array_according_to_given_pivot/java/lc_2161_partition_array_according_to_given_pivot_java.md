<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2161 — Partition Array According to Given Pivot

### *Sliding Window & Two Pointers · Array, Two Pointers, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2161** | 🟡 Medium | Array, Two Pointers, Simulation | [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach1.java`](./Solution2161_PartitionArrayAccordingToGivenPivot_Approach1.java) · [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach2.java`](./Solution2161_PartitionArrayAccordingToGivenPivot_Approach2.java) · [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach3.java`](./Solution2161_PartitionArrayAccordingToGivenPivot_Approach3.java) | [Open Problem](https://leetcode.com/problems/partition-array-according-to-given-pivot/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `pivot`. Rearrange `nums` such that the following conditions are satisfied:

  * Every element less than `pivot` appears **before** every element greater than `pivot`.
  * Every element equal to `pivot` appears **in between** the elements less than and greater than `pivot`.
  * The **relative order** of the elements less than `pivot` and the elements greater than `pivot` is maintained. 
    * More formally, consider every `p_i`, `p_j` where `p_i` is the new position of the `i^th` element and `p_j` is the new position of the `j^th` element. If `i < j` and **both** elements are smaller (_or larger_) than `pivot`, then `p_i < p_j`.



Return `nums` _after the rearrangement._

**Example 1:**
    
    
    **Input:** nums = [9,12,5,10,14,3,10], pivot = 10
    **Output:** [9,5,3,10,10,12,14]
    **Explanation:** 
    The elements 9, 5, and 3 are less than the pivot so they are on the left side of the array.
    The elements 12 and 14 are greater than the pivot so they are on the right side of the array.
    The relative ordering of the elements less than and greater than pivot is also maintained. [9, 5, 3] and [12, 14] are the respective orderings.
    

**Example 2:**
    
    
    **Input:** nums = [-3,4,3,2], pivot = 2
    **Output:** [-3,2,4,3]
    **Explanation:** 
    The element -3 is less than the pivot so it is on the left side of the array.
    The elements 4 and 3 are greater than the pivot so they are on the right side of the array.
    The relative ordering of the elements less than and greater than pivot is also maintained. [-3] and [4, 3] are the respective orderings.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^6 <= nums[i] <= 10^6`
  * `pivot` equals to an element of `nums`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach1.java`](./Solution2161_PartitionArrayAccordingToGivenPivot_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The key insight here is that we **don't need to build three separate arrays** and concatenate them. Instead, we can directly place elements in their final positions in a result array by processing the original array from both ends simultaneously.

**Approach**

1. Create a result array of the same size as the input array.
2. Use two pointers:
    - `left`: Tracks where to place the next element that's less than the pivot (starting from left)
    - `right`: Tracks where to place the next element that's greater than the pivot (starting from right)
3. Traverse the array from both ends simultaneously:
    - For elements from the left side (`i`): If an element is less than the pivot, place it at position `left` and increment `left`
    - For elements from the right side (`j`): If an element is greater than the pivot, place it at position `right` and decrement `right`
4. After this traversal, all elements less than the pivot are at the beginning of the result array, and all elements greater than the pivot are at the end.
5. The middle section (from position `left` to position `right`) is then filled with the **pivot value**.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)

**Bonus (one line) 🚀**

---

_Explanation source: [original post](https://leetcode.com/problems/partition-array-according-to-given-pivot/solutions/6487991/)_

```java
import java.util.*;

public class Solution2161_PartitionArrayAccordingToGivenPivot_Approach1 {

    public int[] pivotArray(int[] nums, int pivot) {
        LinkedList<Integer> less = new LinkedList<>();
        LinkedList<Integer> equal = new LinkedList<>();
        LinkedList<Integer> greater = new LinkedList<>();
        for (int num : nums) {
            if (num < pivot) {
                less.add(num);
            } else if (num > pivot) {
                greater.add(num);
            } else {
                equal.add(num);
            }
        }
        less.addAll(equal);
        less.addAll(greater);

        int i = 0;
        int[] ans = new int[nums.length];
        for (int num : less) {
            ans[i++] = num;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach2.java`](./Solution2161_PartitionArrayAccordingToGivenPivot_Approach2.java)

```java
import java.util.*;

public class Solution2161_PartitionArrayAccordingToGivenPivot_Approach2 {

    public int[] pivotArray(int[] nums, int pivot) {
        int less = 0;
        int equal = 0;
        for (int num : nums) {
            if (num < pivot) less++;
            else if (num == pivot) equal++;
        }

        int[] ans = new int[nums.length];
        int lessI = 0;
        int equalI = less;
        int greaterI = less + equal;
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (num < pivot) {
                ans[lessI] = num;
                lessI++;
            } else if (num > pivot) {
                ans[greaterI] = num;
                greaterI++;
            } else {
                ans[equalI] = num;
                equalI++;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach3.java`](./Solution2161_PartitionArrayAccordingToGivenPivot_Approach3.java)

```java
import java.util.*;

public class Solution2161_PartitionArrayAccordingToGivenPivot_Approach3 {

    public int[] pivotArray(int[] nums, int pivot) {
        int[] ans = new int[nums.length];
        int lessI = 0;
        int greaterI = nums.length - 1;
        for (int i = 0, j = nums.length - 1; i < nums.length; i++, j--) {
            if (nums[i] < pivot) {
                ans[lessI] = nums[i];
                lessI++;
            }
            if (nums[j] > pivot) {
                ans[greaterI] = nums[j];
                greaterI--;
            }
        }
        while (lessI <= greaterI) {
            ans[lessI] = pivot;
            lessI++;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2161_partition_array_according_to_given_pivot/java/Solution2161_PartitionArrayAccordingToGivenPivot_Approach1Test.java)
- [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2161_partition_array_according_to_given_pivot/java/Solution2161_PartitionArrayAccordingToGivenPivot_Approach2Test.java)
- [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2161_partition_array_according_to_given_pivot/java/Solution2161_PartitionArrayAccordingToGivenPivot_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
