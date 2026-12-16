<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #31 — Next Permutation

### *Sliding Window & Two Pointers · Array, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#31** | 🟡 Medium | Array, Two Pointers | [`Solution0031_NextPermutation_Approach1.java`](./Solution0031_NextPermutation_Approach1.java) · [`Solution0031_NextPermutation_Approach2.java`](./Solution0031_NextPermutation_Approach2.java) · [`Solution0031_NextPermutation_Approach3.java`](./Solution0031_NextPermutation_Approach3.java) | [Open Problem](https://leetcode.com/problems/next-permutation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **permutation** of an array of integers is an arrangement of its members into a sequence or linear order.

  * For example, for `arr = [1, 2, 3]`, the following are all the permutations of `arr`: `[1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1]`.



The **next permutation** of an array of integers is the next lexicographically greater permutation of its integer. More formally, if all the permutations of the array are sorted in one container according to their lexicographical order, then the **next permutation** of that array is the permutation that follows it in the sorted container. If such arrangement is not possible, the array must be rearranged as the lowest possible order (i.e., sorted in ascending order).

Examples:

  * The next permutation of `arr = [1, 2, 3]` is `[1, 3, 2]`.
  * The next permutation of `arr = [2, 3, 1]` is `[3, 1, 2]`.
  * The next permutation of `arr = [3, 2, 1]` is `[1, 2, 3]` because `[3, 2, 1]` does not have a lexicographical larger rearrangement.



Given an array of integers `nums`, _find the next permutation of_ `nums`.

The replacement must be **[in place](http://en.wikipedia.org/wiki/In-place_algorithm)** and use only constant extra memory.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** [1,3,2]
    

**Example 2:**
    
    
    **Input:** nums = [3,2,1]
    **Output:** [1,2,3]
    

**Example 3:**
    
    
    **Input:** nums = [1,1,5]
    **Output:** [1,5,1]
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0031_NextPermutation_Approach1.java`](./Solution0031_NextPermutation_Approach1.java)

```java
import java.util.*;

public class Solution0031_NextPermutation_Approach1 {
    public void nextPermutation(int[] nums) {
        int i = nums.length - 2;
        while (i >= 0 && nums[i + 1] <= nums[i]) {
            i--;
        }
        if (i >= 0) {
            int j = nums.length - 1;
            while (nums[j] <= nums[i]) {
                j--;
            }
            swap(nums, i, j);
        }
        reverse(nums, i + 1);
    }

    private void reverse(int[] nums, int start) {
        int i = start, j = nums.length - 1;
        while (i < j) {
            swap(nums, i, j);
            i++;
            j--;
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
```

### 💡 Approach 2: 【Video】Don't worry if you can't solve this question. — [`Solution0031_NextPermutation_Approach2.java`](./Solution0031_NextPermutation_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

Honestly, I think this is just a matter of whether you know it or not, so don't worry too much if you can't do it.

---

⭐️ Points

1. We need to find the first decreasing element from the right of the list.
2. Then, we need to find the smallest element from the right side that is greater than the first decreasing element.
3. We swap these two elements
4. Finally we reverse the sublist from the first decreasing element to the end of the list.
---

**Solution Video Link**

You can check the algorithm above with visualization.

**[⭐️ 31. Next Permutation video is available from here](https://youtu.be/BbJ3vlrEAH0)**

Thank you for your support!

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/next-permutation/solutions/6750829/)_

```java
import java.util.*;

public class Solution0031_NextPermutation_Approach2 {
    public void nextPermutation(int[] nums) {
        int i = nums.length - 1;
        while (i > 0 && nums[i-1] >= nums[i]) {
            i--;
        }
        if (i == 0) {
            reverse(nums, 0, nums.length-1);
            return;
        }
        int j = nums.length - 1;
        while (j >= i && nums[j] <= nums[i-1]) {
            j--;
        }
        swap(nums, i-1, j);
        reverse(nums, i, nums.length-1);
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

}
```

### 💡 Approach 3: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0031_NextPermutation_Approach3.java`](./Solution0031_NextPermutation_Approach3.java)

#### 📝 Explanation

**Intuition**

1. **Understanding Permutations**:
   - Permutations are arranged in lexicographical order based on their elements.
   - For a given permutation, the next permutation is the smallest permutation larger than the current one.

2. **Key Insight**:
   - Starting from the right, find the first position where the elements are not in descending order. This is the "breakpoint."
   - Swap the breakpoint with the smallest element larger than it, found to the right.
   - Reverse the subarray to the right of the breakpoint to get the smallest possible order.

3. **Example Walkthrough**:
   - \( nums = [1,2,3] \): Breakpoint is 2. Swap 2 and 3, then reverse to get \( [1,3,2] \).
   - \( nums = [3,2,1] \): Fully descending. Reverse the entire array to \( [1,2,3] \).

---

**Algorithm**

1. **Find the Breakpoint**:
   - Traverse the array from right to left and find the first index \( i \) such that \( nums[i] < nums[i+1] \). This is the breakpoint.
   - If no such index exists, the array is in descending order; reverse it and return.

2. **Find the Smallest Larger Element**:
   - Starting from the rightmost element, find the smallest element larger than \( nums[i] \). Let this index be \( j \).

3. **Swap**:
   - Swap \( nums[i] \) and \( nums[j] \).

4. **Reverse the Subarray**:
   - Reverse the subarray to the right of \( i \) to get the smallest possible order.

---

**Complexity**

- **Time Complexity**: \( O(n) \)
  - Traverse the array to find the breakpoint (\( O(n) \)).
  - Find the smallest larger element (\( O(n) \)).
  - Reverse the subarray (\( O(n) \)).
- **Space Complexity**: \( O(1) \)
  - In-place operations require constant extra memory.

---

**Implementation** Bro**

**C++**

---

**Java**

---

**Python 3**

---

**Examples**

**Example 1**

- **Input**: \( nums = [1,2,3] \)
- **Output**: \( [1,3,2] \)

**Example 2**

- **Input**: \( nums = [3,2,1] \)
- **Output**: \( [1,2,3] \)

**Example 3**

- **Input**: \( nums = [1,1,5] \)
- **Output**: \( [1,5,1] \)

_Explanation source: [original post](https://leetcode.com/problems/next-permutation/solutions/6073646/)_

```java
import java.util.*;

public class Solution0031_NextPermutation_Approach3 {
    public void nextPermutation(int[] nums) {
        int n = nums.length, i = n - 2;
        
        // Step 1: Find the breakpoint
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        
        if (i >= 0) {
            // Step 2: Find the smallest element larger than nums[i]
            int j = n - 1;
            while (nums[j] <= nums[i]) {
                j--;
            }
            // Swap nums[i] and nums[j]
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
        
        // Step 3: Reverse the subarray to the right of i
        reverse(nums, i + 1, n - 1);
    }
    
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0031_NextPermutation_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0031_next_permutation/java/Solution0031_NextPermutation_Approach1Test.java)
- [`Solution0031_NextPermutation_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0031_next_permutation/java/Solution0031_NextPermutation_Approach2Test.java)
- [`Solution0031_NextPermutation_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0031_next_permutation/java/Solution0031_NextPermutation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
