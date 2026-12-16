<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2164 — Sort Even and Odd Indices Independently

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2164** | 🟢 Easy | Array, Sorting | [`Solution2164_SortEvenAndOddIndicesIndependently.java`](./Solution2164_SortEvenAndOddIndicesIndependently.java) | [Open Problem](https://leetcode.com/problems/sort-even-and-odd-indices-independently/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. Rearrange the values of `nums` according to the following rules:

  1. Sort the values at **odd indices** of `nums` in **non-increasing** order. 
     * For example, if `nums = [4,**_1_** ,2,_**3**_]` before this step, it becomes `[4,_**3**_ ,2,**_1_**]` after. The values at odd indices `1` and `3` are sorted in non-increasing order.
  2. Sort the values at **even indices** of `nums` in **non-decreasing** order. 
     * For example, if `nums = [_**4**_ ,1,_**2**_ ,3]` before this step, it becomes `[_**2**_ ,1,_**4**_ ,3]` after. The values at even indices `0` and `2` are sorted in non-decreasing order.



Return _the array formed after rearranging the values of_ `nums`.

**Example 1:**
    
    
    **Input:** nums = [4,1,2,3]
    **Output:** [2,3,4,1]
    **Explanation:** 
    First, we sort the values present at odd indices (1 and 3) in non-increasing order.
    So, nums changes from [4,**_1_** ,2,**_3_**] to [4,_**3**_ ,2,**_1_**].
    Next, we sort the values present at even indices (0 and 2) in non-decreasing order.
    So, nums changes from [_**4**_ ,1,**_2_** ,3] to [_**2**_ ,3,_**4**_ ,1].
    Thus, the array formed after rearranging the values is [2,3,4,1].
    

**Example 2:**
    
    
    **Input:** nums = [2,1]
    **Output:** [2,1]
    **Explanation:** 
    Since there is exactly one odd index and one even index, no rearrangement of values takes place.
    The resultant array formed is [2,1], which is the same as the initial array. 
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution2164_SortEvenAndOddIndicesIndependently.java`](./Solution2164_SortEvenAndOddIndicesIndependently.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**✨ Code Breakdown: Line by Line**

---

**📝 Table of Iterations (Step-by-Step Walkthrough)**

Let's trace this with the example: `nums = [4, 1, 2, 3]`

**Initialization:**
*   `n = 4`
*   `even` array size: `(4 + 1) / 2 = 2`. So `even = new Integer[2]`.
*   `odd` array size: `4 / 2 = 2`. So `odd = new Integer[2]`.

---

**Phase 1: Separating Even and Odd Indexed Numbers**

| `i` | `i % 2 == 0`? | `i / 2` | Array Update                   | `even` (current state) | `odd` (current state) |
| :-- | :------------ | :------ | :----------------------------- | :--------------------- | :-------------------- |
| 0   | `true`        | 0       | `even[0] = nums[0]` (which is 4) | `[4, null]`            | `[null, null]`        |
| 1   | `false`       | 0       | `odd[0] = nums[1]` (which is 1)  | `[4, null]`            | `[1, null]`           |
| 2   | `true`        | 1       | `even[1] = nums[2]` (which is 2) | `[4, 2]`               | `[1, null]`           |
| 3   | `false`       | 1       | `odd[1] = nums[3]` (which is 3)  | `[4, 2]`               | `[1, 3]`              |

---

**Phase 2: Sorting the Separated Arrays**

*   **Sorting `even`:**
    *   `even` before sort: `[4, 2]`
    *   After `Arrays.sort(even)`: `even` becomes `[2, 4]` (ascending).

*   **Sorting `odd`:**
    *   `odd` before sort: `[1, 3]`
    *   After `Arrays.sort(odd, Collections.reverseOrder())`: `odd` becomes `[3, 1]` (descending).

---

**Phase 3: Merging Sorted Numbers Back**

*   `result = new int[4]` (initially `[0, 0, 0, 0]`)

| `i` | `i % 2 == 0`? | `i / 2` | Array Update                           | `result` (current state) | `even[i/2]` (value used) | `odd[i/2]` (value used) |
| :-- | :------------ | :------ | :------------------------------------- | :----------------------- | :----------------------- | :---------------------- |
| 0   | `true`        | 0       | `result[0] = even[0]` (which is 2)     | `[2, 0, 0, 0]`           | 2                        | -                       |
| 1   | `false`       | 0       | `result[1] = odd[0]` (which is 3)      | `[2, 3, 0, 0]`           | -                        | 3                       |
| 2   | `true`        | 1       | `result[2] = even[1]` (which is 4)     | `[2, 3, 4, 0]`           | 4                        | -                       |
| 3   | `false`       | 1       | `result[3] = odd[1]` (which is 1)      | `[2, 3, 4, 1]`           | -                        | 1                       |

---

**Final Result:** `result` is `[2, 3, 4, 1]`

---

_Explanation source: [original post](https://leetcode.com/problems/sort-even-and-odd-indices-independently/solutions/7179227/)_

```java
import java.util.*;

public class Solution2164_SortEvenAndOddIndicesIndependently {
    public int[] sortEvenOdd(int[] nums) {
        int n = nums.length;

        // We need separate temporary storage for numbers at even and odd positions.
        // Why Integer[] and not int[]? Because Collections.reverseOrder() works with Objects (like Integer), not primitives (like int).
        
        // 'even' will store numbers from even indices (0, 2, 4, ...).
        // The size is (n + 1) / 2. For n=5, it's (5+1)/2 = 3. For n=6, it's (6+1)/2 = 3. This correctly handles both odd and even 'n'.
        Integer[] even = new Integer[(n + 1) / 2];
        
        // 'odd' will store numbers from odd indices (1, 3, 5, ...).
        // The size is n / 2. For n=5, it's 5/2 = 2. For n=6, it's 6/2 = 3. This also correctly handles both cases.
        Integer[] odd = new Integer[n / 2];
    
        // Now, let's go through the input array 'nums' and separate the numbers based on their index.
        // 'i' is the index of the element in the original 'nums' array.
        for (int i = 0; i < n; i++) {
            // If the index 'i' is even (0, 2, 4, ...), the number belongs in the 'even' group.
            if (i % 2 == 0) {
                // We place it in the 'even' array. The index for the 'even' array is 'i / 2'.
                // Example: For index 0, it goes to even[0/2] = even[0]. For index 2, it goes to even[2/2] = even[1].
                even[i / 2] = nums[i];
            } else { // If the index 'i' is odd (1, 3, 5, ...), the number belongs in the 'odd' group.
                // We place it in the 'odd' array. The index for the 'odd' array is also 'i / 2'.
                // Example: For index 1, it goes to odd[1/2] = odd[0]. For index 3, it goes to odd[3/2] = odd[1].
                // This way, we correctly map the original indices to their place in the separated arrays.
                odd[i / 2] = nums[i];
            }
        }
    
        // Time to sort!
        // First, sort the 'even' array in ascending order (smallest to largest).
        Arrays.sort(even); 
        
        // Second, sort the 'odd' array in descending order (largest to smallest).
        // `Collections.reverseOrder()` is a comparator that makes `Arrays.sort` sort in reverse.
        Arrays.sort(odd, Collections.reverseOrder()); 
    
        // Now that we have our sorted 'even' and 'odd' numbers, we need to put them back together
        // into a single result array of the original size 'n'.
        int[] result = new int[n];
        
        // Let's iterate through the final 'result' array positions.
        for (int i = 0; i < n; i++) {
            // If the final index 'i' is even...
            if (i % 2 == 0) {
                // ...we take the next number from our sorted 'even' array.
                // The index in the 'even' array is again 'i / 2'.
                result[i] = even[i / 2];
            } else { // If the final index 'i' is odd...
                // ...we take the next number from our sorted 'odd' array.
                // The index in the 'odd' array is also 'i / 2'.
                result[i] = odd[i / 2];
            }
        }
    
        // Finally, we return the 'result' array, which now has the elements sorted as required.
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2164_SortEvenAndOddIndicesIndependentlyTest.java`](../../../../../../test/java/leetcode/arrays/lc_2164_sort_even_and_odd_indices_independently/java/Solution2164_SortEvenAndOddIndicesIndependentlyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
