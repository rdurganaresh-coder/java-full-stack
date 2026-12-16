<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1920 — Build Array from Permutation

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1920** | 🟢 Easy | Array, Simulation | [`Solution1920_BuildArrayFromPermutation_Approach1.java`](./Solution1920_BuildArrayFromPermutation_Approach1.java) · [`Solution1920_BuildArrayFromPermutation_Approach2.java`](./Solution1920_BuildArrayFromPermutation_Approach2.java) · [`Solution1920_BuildArrayFromPermutation_Approach3.java`](./Solution1920_BuildArrayFromPermutation_Approach3.java) | [Open Problem](https://leetcode.com/problems/build-array-from-permutation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **zero-based permutation** `nums` (**0-indexed**), build an array `ans` of the **same length** where `ans[i] = nums[nums[i]]` for each `0 <= i < nums.length` and return it.

A **zero-based permutation** `nums` is an array of **distinct** integers from `0` to `nums.length - 1` (**inclusive**).

**Example 1:**
    
    
    **Input:** nums = [0,2,1,5,3,4]
    **Output:** [0,1,2,4,5,3]**Explanation:** The array ans is built as follows: 
    ans = [nums[nums[0]], nums[nums[1]], nums[nums[2]], nums[nums[3]], nums[nums[4]], nums[nums[5]]]
        = [nums[0], nums[2], nums[1], nums[5], nums[3], nums[4]]
        = [0,1,2,4,5,3]

**Example 2:**
    
    
    **Input:** nums = [5,0,1,2,3,4]
    **Output:** [4,5,0,1,2,3]
    **Explanation:** The array ans is built as follows:
    ans = [nums[nums[0]], nums[nums[1]], nums[nums[2]], nums[nums[3]], nums[nums[4]], nums[nums[5]]]
        = [nums[5], nums[0], nums[1], nums[2], nums[3], nums[4]]
        = [4,5,0,1,2,3]

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] < nums.length`
  * The elements in `nums` are **distinct**.



**Follow-up:** Can you solve it without using an extra space (i.e., `O(1)` memory)?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1920_BuildArrayFromPermutation_Approach1.java`](./Solution1920_BuildArrayFromPermutation_Approach1.java)

```java
import java.util.*;

public class Solution1920_BuildArrayFromPermutation_Approach1 {

    public int[] buildArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            ans[i] = nums[nums[i]];
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1920_BuildArrayFromPermutation_Approach2.java`](./Solution1920_BuildArrayFromPermutation_Approach2.java)

```java
import java.util.*;

public class Solution1920_BuildArrayFromPermutation_Approach2 {

    public int[] buildArray(int[] nums) {
        int n = nums.length;
        // Build the final value on the first iteration
        for (int i = 0; i < n; ++i) {
            nums[i] += 1000 * (nums[nums[i]] % 1000);
        }
        // Modified to final value on the second iteration
        for (int i = 0; i < n; ++i) {
            nums[i] /= 1000;
        }
        return nums;
    }
}
```

### 💡 Approach 3: O(n) / O(1) Space |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution1920_BuildArrayFromPermutation_Approach3.java`](./Solution1920_BuildArrayFromPermutation_Approach3.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given an array `nums` and we need to build an array `ans` and return it such that,
    - `ans[i] = nums[nums[i]]`, for `0 <= i <= n - 1`
---
**💡 Approach 1 → Using O(n)**

- Initialize a different array `temp` and simply implement the condition asked in the problem statement directly for every index in `
- temp`.
- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(n)$$
---
**🛠️ Brute Force Implementation**

---
**🚀 Approach 2 → Using O(1) Space**

- Inorder to solve this problem using $$O(1)$$ space, we need to modify the elements in our given vector, that is, we **cannot use** any other data structures.
- So, we also need to build the result array, while preserving the values given to us as input.
**1️⃣ Step 1 → Updating Elements by Base**

- We can multiply each number with a base let's say `x`.
- So whenever we need to fetch the original or initial value, we can just **divide** by `x`.
- So the approach here is that we **multiply** all the numbers by `x` and keep updating positions.
- Using this, we **don't lose our original values** of the numbers and can restore them later as well.
- This is basically what this looks like :

- **For example :** for any number `x`, we store its value using `x * 1024`.
---
**2️⃣ Step 2 → Restoring their Original Values**

- As we'd multiplied by `x` earlier, we can now simply divide by `x` to get back our original values that we had updated.
- We now use `x / 1024` and get the original value of `x` back.

**💭 What's the general formula here?**

- `nums[i] = original value + 1000 × new value`

---
**🧐 Why did you use 1024 specifically?**

- As the constraints are `1 <= nums.length <= 1000`, therefore we can chose any number larger than `1000`.
- The constraints for selecting the base here are `base >= 1000`.
- Picking a base `< 1000` would give you **wrong answer** verdict.
- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🚶‍♂️Example Walkthrough**

- For `nums = [0, 2, 1, 5, 3, 4]` :
- **Note :** All these updations are happening in `nums` itself I'm just using a different array `nums` to make the visualization appear clearer.
**1️⃣ Step 1 → Updating Elements by Base**

- At `i = 0`,

- At `i = 1`,

- At `i = 2`,

- At `i = 3`,

- At `i = 4`,

- At `i = 5`,

**2️⃣ Step 2 → Restoring their Original Values**

---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/build-array-from-permutation/solutions/6718380/)_

```java
import java.util.*;

public class Solution1920_BuildArrayFromPermutation_Approach3 {
    public int[] buildArray(int[] nums) {
        int[] temp = new int[nums.length];
        for (int i = 0; i < nums.length; i++)
            temp[i] = nums[nums[i]];
        return temp;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1920_BuildArrayFromPermutation_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1920_build_array_from_permutation/java/Solution1920_BuildArrayFromPermutation_Approach1Test.java)
- [`Solution1920_BuildArrayFromPermutation_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1920_build_array_from_permutation/java/Solution1920_BuildArrayFromPermutation_Approach2Test.java)
- [`Solution1920_BuildArrayFromPermutation_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1920_build_array_from_permutation/java/Solution1920_BuildArrayFromPermutation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
