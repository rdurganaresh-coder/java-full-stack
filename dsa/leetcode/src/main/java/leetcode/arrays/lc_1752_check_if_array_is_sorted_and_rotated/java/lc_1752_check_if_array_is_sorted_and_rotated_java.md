<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1752 — Check if Array Is Sorted and Rotated

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1752** | 🟢 Easy | Array | [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach1.java`](./Solution1752_CheckIfArrayIsSortedAndRotated_Approach1.java) · [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach2.java`](./Solution1752_CheckIfArrayIsSortedAndRotated_Approach2.java) · [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach3.java`](./Solution1752_CheckIfArrayIsSortedAndRotated_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums`, return `true` _if the array was originally sorted in non-decreasing order, then rotated**some** number of positions (including zero)_. Otherwise, return `false`.

There may be **duplicates** in the original array.

**Note:** An array `A` rotated by `x` positions results in an array `B` of the same length such that `B[i] == A[(i+x) % A.length]` for every valid index `i`.

**Example 1:**
    
    
    **Input:** nums = [3,4,5,1,2]
    **Output:** true
    **Explanation:** [1,2,3,4,5] is the original sorted array.
    You can rotate the array by x = 2 positions to begin on the element of value 3: [3,4,5,1,2].
    

**Example 2:**
    
    
    **Input:** nums = [2,1,3,4]
    **Output:** false
    **Explanation:** There is no sorted array once rotated that can make nums.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** true
    **Explanation:** [1,2,3] is the original sorted array.
    You can rotate the array by x = 0 positions (i.e. no rotation) to make nums.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach1.java`](./Solution1752_CheckIfArrayIsSortedAndRotated_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

In a non-decreasing sorted $nums$ array, every element is $less~than$ or $equal~to$ the next element.

<div align=center>

</div>

$$
\begin{aligned}
nums[i] \le nums[i + 1]
\end{aligned}
$$

---
If the array is allowed to $rotate$, this ordering can break only once:
- between the last and the first element,
- which is the point where the array wraps from the largest value back to the smallest value.

<div align=center>

</div>

---

In a valid $sorted$ and $rotated$ array, there can be at most one index such that:

$$
\begin{aligned}
nums[i] > nums[i + 1]
\end{aligned}
$$

<div align=center>

</div>

---

Since we also need to check the boundary $nums[n-1] > nums[0]$,
it is simpler to check everything in a single line:

$$
\begin{aligned}
\boxed{nums[i] > nums[(i + 1)
~\text{mod}~n]}
\end{aligned}
$$

---

If this condition occurs more than once, $nums$ cannot be obtained from a sorted array by rotation.

<div align=center>

</div>

At this point, we can return $false$ immediately without checking the rest of the array.

---

**Time complexity**: $$\mathcal{O}(n)$$
**Space complexity**: $$\mathcal{O}(1)$$

**PLEASE UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/solutions/8287138/)_

```java
import java.util.*;

public class Solution1752_CheckIfArrayIsSortedAndRotated_Approach1 {

    public boolean check(int[] nums) {
        int n = nums.length;

        // Construct the rotated array
        int[] checkSorted = new int[n];

        // Iterate through all possible rotation offsets
        for (int rotationOffset = 0; rotationOffset < n; ++rotationOffset) {
            int currIndex = 0;
            for (int index = rotationOffset; index < n; ++index) {
                checkSorted[currIndex++] = nums[index];
            }
            for (int index = 0; index < rotationOffset; ++index) {
                checkSorted[currIndex++] = nums[index];
            }

            // Check if the constructed array is sorted
            boolean isSorted = true;
            for (int index = 0; index < n - 1; ++index) {
                if (checkSorted[index] > checkSorted[index + 1]) {
                    isSorted = false;
                    break;
                }
            }

            // If sorted, return true
            if (isSorted) {
                return true;
            }
        }

        // If no rotation makes the array sorted, return false
        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach2.java`](./Solution1752_CheckIfArrayIsSortedAndRotated_Approach2.java)

```java
import java.util.*;

public class Solution1752_CheckIfArrayIsSortedAndRotated_Approach2 {

    public boolean check(int[] nums) {
        int size = nums.length;

        // Create a sorted copy of the array
        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);

        // Compare the original array with the sorted array, considering all possible rotations
        for (int rotationOffset = 0; rotationOffset < size; ++rotationOffset) {
            boolean isMatch = true;
            for (int index = 0; index < size; ++index) {
                if (
                    nums[(rotationOffset + index) % size] != sortedNums[index]
                ) {
                    isMatch = false;
                    break;
                }
            }
            if (isMatch) {
                return true;
            }
        }

        return false;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach3.java`](./Solution1752_CheckIfArrayIsSortedAndRotated_Approach3.java)

```java
import java.util.*;

public class Solution1752_CheckIfArrayIsSortedAndRotated_Approach3 {

    public boolean check(int[] nums) {
        int n = nums.length;
        if (n <= 1) return true;

        int inversionCount = 0;

        // For every pair, count the number of inversions.
        for (int i = 1; i < n; ++i) {
            if (nums[i] < nums[i - 1]) {
                ++inversionCount;
                if (inversionCount > 1) return false;
            }
        }

        // Also check between the last and the first element due to rotation
        if (nums[0] < nums[n - 1]) {
            ++inversionCount;
        }

        return inversionCount <= 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1752_check_if_array_is_sorted_and_rotated/java/Solution1752_CheckIfArrayIsSortedAndRotated_Approach1Test.java)
- [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1752_check_if_array_is_sorted_and_rotated/java/Solution1752_CheckIfArrayIsSortedAndRotated_Approach2Test.java)
- [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1752_check_if_array_is_sorted_and_rotated/java/Solution1752_CheckIfArrayIsSortedAndRotated_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
