<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3467 — Transform Array by Parity

### *Arrays, Hashing & Greedy · Array, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3467** | 🟢 Easy | Array, Sorting, Counting | [`Solution3467_TransformArrayByParity_Approach1.java`](./Solution3467_TransformArrayByParity_Approach1.java) · [`Solution3467_TransformArrayByParity_Approach2.java`](./Solution3467_TransformArrayByParity_Approach2.java) · [`Solution3467_TransformArrayByParity_Approach3.java`](./Solution3467_TransformArrayByParity_Approach3.java) | [Open Problem](https://leetcode.com/problems/transform-array-by-parity/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. Transform `nums` by performing the following operations in the **exact** order specified:

  1. Replace each even number with 0.
  2. Replace each odd numbers with 1.
  3. Sort the modified array in **non-decreasing** order.



Return the resulting array after performing these operations.

**Example 1:**

**Input:** nums = [4,3,2,1]

**Output:** [0,0,1,1]

**Explanation:**

  * Replace the even numbers (4 and 2) with 0 and the odd numbers (3 and 1) with 1. Now, `nums = [0, 1, 0, 1]`.
  * After sorting `nums` in non-descending order, `nums = [0, 0, 1, 1]`.



**Example 2:**

**Input:** nums = [1,5,1,4,2]

**Output:** [0,0,1,1,1]

**Explanation:**

  * Replace the even numbers (4 and 2) with 0 and the odd numbers (1, 5 and 1) with 1. Now, `nums = [1, 1, 1, 0, 0]`.
  * After sorting `nums` in non-descending order, `nums = [0, 0, 1, 1, 1]`.



**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% | Two pointer | O(N) | C++ — [`Solution3467_TransformArrayByParity_Approach1.java`](./Solution3467_TransformArrayByParity_Approach1.java)

#### 📝 Explanation

**Intuition**

We want to transform an input array so that every even number is replaced by 0 and every odd number is replaced by 1. One way to achieve this is to iterate through the array and, for every even element, place a 0 at the next available index. After processing all even numbers, the remaining indices are filled with 1 (for the odd numbers). Note that this approach groups all 0's (even numbers) first followed by 1's (odd numbers), which works when the order does not matter.

**Approach**

1. **Iterate through the array:**
   Traverse each element and check if it is even.
2. **Place even numbers:**
   If an element is even, assign 0 at the next available index.
3. **Fill remaining indices:**
   After processing, fill the rest of the array with 1's to represent odd numbers.

This method uses two passes over the array: one to process even numbers and another to fill in the odds. Although this changes the original order, it correctly produces an array with 0's for evens and 1's for odds.

**Complexity**

- Time complexity:
  $$O(n)$$ – We iterate through the array a constant number of times.

- Space complexity:
  $$O(1)$$ – The transformation is done in-place without using extra space.

_Explanation source: [original post](https://leetcode.com/problems/transform-array-by-parity/solutions/6482658/)_

```java
import java.util.*;

public class Solution3467_TransformArrayByParity_Approach1 {
    public int[] transformArray(int[] nums) {
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                nums[j++] = 0;
            }
        }
        while (j < nums.length) {
            nums[j++] = 1;
        }
        return nums;
    }
}
```

### 💡 Approach 2: Python3 ||  constant space  || T/S: 99% / 86% — [`Solution3467_TransformArrayByParity_Approach2.java`](./Solution3467_TransformArrayByParity_Approach2.java)

#### 📝 Explanation

We maintain constant space by overwriting the original array.

[https://leetcode.com/problems/transform-array-by-parity/submissions/1577229579/](https://leetcode.com/problems/transform-array-by-parity/submissions/1577229579/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/transform-array-by-parity/solutions/6482301/)_

```java
import java.util.*;

public class Solution3467_TransformArrayByParity_Approach2 {
    public int[] transformArray(int[] nums) {
        int n = nums.length, ptr = 0;

        for (int num : nums) {
            if (num % 2 == 0) {
                nums[ptr++] = 0;} }

        for (int i = ptr; i < n; i++) {
            nums[i] = 1;}

        return nums;
    }
}
```

### 💡 Approach 3: ⚡ Transforming Arrays with Two Pointers — Beats 100% — [`Solution3467_TransformArrayByParity_Approach3.java`](./Solution3467_TransformArrayByParity_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**We want to rearrange the array such that**

- All even numbers are replaced with 0 and placed from the start of the array.
- All odd numbers are replaced with 1 and placed from the end of the array.

This is a classic use case for the two-pointer technique, where we fill the array from both ends simultaneously based on a condition.
**Approach**

<!-- Describe your approach to solving the problem. -->
1) Initialize a result array res of the same length as nums.
2) Use two pointers:
- left starts at the beginning of the array.
- right starts at the end of the array.

3) Traverse the input array:

- If the current number is even, place 0 at res[left] and move left forward.
- If the current number is odd, place 1 at res[right] and move right backward.

4) After the loop, res contains the transformed values with even numbers on the left and odd numbers on the right.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
**O(n)**

We traverse the array once.
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**O(n)**

We use an extra array of the same size to store the result.

_Explanation source: [original post](https://leetcode.com/problems/transform-array-by-parity/solutions/7323185/)_

```java
import java.util.*;

public class Solution3467_TransformArrayByParity_Approach3 {
    public int[] transformArray(int[] nums) {
        int[] res = new int[nums.length];
        int left = 0, right = nums.length - 1;
        for ( int i = 0; i < nums.length; i++) {
            if( nums[i] % 2 == 0 ) {
                res[left] = 0;
                left++;
            }
            else{
                res[right] = 1;
                right--;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3467_TransformArrayByParity_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3467_transform_array_by_parity/java/Solution3467_TransformArrayByParity_Approach1Test.java)
- [`Solution3467_TransformArrayByParity_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3467_transform_array_by_parity/java/Solution3467_TransformArrayByParity_Approach2Test.java)
- [`Solution3467_TransformArrayByParity_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3467_transform_array_by_parity/java/Solution3467_TransformArrayByParity_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
