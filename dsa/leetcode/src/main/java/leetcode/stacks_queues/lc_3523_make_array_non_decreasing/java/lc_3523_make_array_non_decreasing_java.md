<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #3523 — Make Array Non-decreasing

### *Stacks & Queues · Array, Stack, Greedy, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3523** | 🟡 Medium | Array, Stack, Greedy, Monotonic Stack | [`Solution3523_MakeArrayNonDecreasing_Approach1.java`](./Solution3523_MakeArrayNonDecreasing_Approach1.java) · [`Solution3523_MakeArrayNonDecreasing_Approach2.java`](./Solution3523_MakeArrayNonDecreasing_Approach2.java) · [`Solution3523_MakeArrayNonDecreasing_Approach3.java`](./Solution3523_MakeArrayNonDecreasing_Approach3.java) | [Open Problem](https://leetcode.com/problems/make-array-non-decreasing/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. In one operation, you can select a subarray and replace it with a single element equal to its **maximum** value.

Return the **maximum possible size** of the array after performing zero or more operations such that the resulting array is **non-decreasing**.

**Example 1:**

**Input:** nums = [4,2,5,3,5]

**Output:** 3

**Explanation:**

One way to achieve the maximum size is:

  1. Replace subarray `nums[1..2] = [2, 5]` with `5` → `[4, 5, 3, 5]`.
  2. Replace subarray `nums[2..3] = [3, 5]` with `5` → `[4, 5, 5]`.



The final array `[4, 5, 5]` is non-decreasing with size 3.

**Example 2:**

**Input:** nums = [1,2,3]

**Output:** 3

**Explanation:**

No operation is needed as the array `[1,2,3]` is already non-decreasing.

**Constraints:**

  * `1 <= nums.length <= 2 * 10^5`
  * `1 <= nums[i] <= 2 * 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Do we really need operations to perform? 💁🏻🙅🏻‍♂️🤦🏻‍♂️☹️ — [`Solution3523_MakeArrayNonDecreasing_Approach1.java`](./Solution3523_MakeArrayNonDecreasing_Approach1.java)

#### 📝 Explanation

**Intuition**

How about just count the numbers which are in ascending order? Hmm, we don't need to perform any operations to make an array ascending.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/make-array-non-decreasing/solutions/6668653/)_

```java
import java.util.*;

public class Solution3523_MakeArrayNonDecreasing_Approach1 {
    public int maximumPossibleSize(int[] nums) {

        int size = 0, prev = -1;

        for(int num : nums) {
            if(num >= prev) {
                prev = num;
                size++;
            }
        }

        return size;
    }
}
```

### 💡 Approach 2: [Java/C++/Python] What does not kill me makes me stronger — [`Solution3523_MakeArrayNonDecreasing_Approach2.java`](./Solution3523_MakeArrayNonDecreasing_Approach2.java)

#### 📝 Explanation

**Explanation**

A big number can kill the smaller numbers adjacent to it.

What does not kill me makes me stronger (by Nietzsche).

What doesn't kill you makes you stronger.

Count the number of bigger elements.

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

_Explanation source: [original post](https://leetcode.com/problems/make-array-non-decreasing/solutions/6668751/)_

```java
import java.util.*;

public class Solution3523_MakeArrayNonDecreasing_Approach2 {
    public int maximumPossibleSize(int[] nums) {
            int res = 0, pre = 0;
            for (int a: nums) {
                if (pre <= a) {
                    pre = a;
                    res++;
                }
            }
            return res;
        }
}
```

### 💡 Approach 3: ⌛📌1-LINER🍨|| ✅💻SUPER SIMPLE SOLUTION🗝️|| BEATS 💯【C++/Java/Py3/Js】⭕💌 — [`Solution3523_MakeArrayNonDecreasing_Approach3.java`](./Solution3523_MakeArrayNonDecreasing_Approach3.java)

#### 📝 Explanation

**📘 Problem Summary**

You are given an array `nums[]`.
You can perform the following operation **zero or more times**:

> Choose a **subarray** and replace it with its **maximum element**.

Your task is to return the **maximum possible size** of a **non-decreasing subsequence** from `nums` after applying any number of such operations.

---

**🧠 Intuition**

If we think deeply, any operation that replaces a subarray with its max **shrinks** the array but **never violates the non-decreasing order**—in fact, it can help **preserve or improve it**.

Thus, the optimal move is to **pick as many elements in non-decreasing order** as possible in one pass — simulating the result after all optimal operations are performed.
---
**🧩 Approach**

1. Initialize:
   - `prev = -∞` (to track the last element in our non-decreasing sequence).
   - `count = 0` (length of the resulting sequence).

2. Loop over each element `num` in `nums`:
   - If `num >= prev`, include it in our answer.
   - Update `prev = num` and increment `count`.

3. Done!

---

**⏱️ Complexity**

- **Time Complexity:** `O(n)` — one pass through the array.
- **Space Complexity:** `O(1)` — just a few variables.

---

**💻 Code Implementations**

---

**✅ Example**

---

_Explanation source: [original post](https://leetcode.com/problems/make-array-non-decreasing/solutions/6669362/)_

```java
import java.util.*;

public class Solution3523_MakeArrayNonDecreasing_Approach3 {
    public int maximumPossibleSize(int[] nums) {
        int prev = -1, size = 0; for (int num : nums) if (num >= prev) { prev = num; size++; } return size;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3523_MakeArrayNonDecreasing_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3523_make_array_non_decreasing/java/Solution3523_MakeArrayNonDecreasing_Approach1Test.java)
- [`Solution3523_MakeArrayNonDecreasing_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3523_make_array_non_decreasing/java/Solution3523_MakeArrayNonDecreasing_Approach2Test.java)
- [`Solution3523_MakeArrayNonDecreasing_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3523_make_array_non_decreasing/java/Solution3523_MakeArrayNonDecreasing_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
