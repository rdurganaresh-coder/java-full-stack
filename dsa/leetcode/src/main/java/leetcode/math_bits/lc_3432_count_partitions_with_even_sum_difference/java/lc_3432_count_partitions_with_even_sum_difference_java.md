<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3432 — Count Partitions with Even Sum Difference

### *Bit Manipulation & Math · Array, Math, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3432** | 🟢 Easy | Array, Math, Prefix Sum | [`Solution3432_CountPartitionsWithEvenSumDifference_Approach1.java`](./Solution3432_CountPartitionsWithEvenSumDifference_Approach1.java) · [`Solution3432_CountPartitionsWithEvenSumDifference_Approach2.java`](./Solution3432_CountPartitionsWithEvenSumDifference_Approach2.java) · [`Solution3432_CountPartitionsWithEvenSumDifference_Approach3.java`](./Solution3432_CountPartitionsWithEvenSumDifference_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-partitions-with-even-sum-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n`.

A **partition** is defined as an index `i` where `0 <= i < n - 1`, splitting the array into two **non-empty** subarrays such that:

  * Left subarray contains indices `[0, i]`.
  * Right subarray contains indices `[i + 1, n - 1]`.



Return the number of **partitions** where the **difference** between the **sum** of the left and right subarrays is **even**.

**Example 1:**

**Input:** nums = [10,10,3,7,6]

**Output:** 4

**Explanation:**

The 4 partitions are:

  * `[10]`, `[10, 3, 7, 6]` with a sum difference of `10 - 26 = -16`, which is even.
  * `[10, 10]`, `[3, 7, 6]` with a sum difference of `20 - 16 = 4`, which is even.
  * `[10, 10, 3]`, `[7, 6]` with a sum difference of `23 - 13 = 10`, which is even.
  * `[10, 10, 3, 7]`, `[6]` with a sum difference of `30 - 6 = 24`, which is even.



**Example 2:**

**Input:** nums = [1,2,2]

**Output:** 0

**Explanation:**

No partition results in an even sum difference.

**Example 3:**

**Input:** nums = [2,4,6,8]

**Output:** 3

**Explanation:**

All partitions result in an even sum difference.

**Constraints:**

  * `2 <= n == nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3432_CountPartitionsWithEvenSumDifference_Approach1.java`](./Solution3432_CountPartitionsWithEvenSumDifference_Approach1.java)

```java
import java.util.*;

public class Solution3432_CountPartitionsWithEvenSumDifference_Approach1 {

    public int countPartitions(int[] nums) {
        int totalSum = 0;
        for (int x : nums) {
            totalSum += x;
        }
        return totalSum % 2 == 0 ? nums.length - 1 : 0;
    }
}
```

### 💡 Approach 2: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution3432_CountPartitionsWithEvenSumDifference_Approach2.java`](./Solution3432_CountPartitionsWithEvenSumDifference_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have an array of numbers and we need to count how many ways we can split it into two non-empty parts where the difference between the sums of these parts is an even number.

**Key Insight:** Instead of checking every possible split by calculating both sums each time, we can use a simple mathematical observation that makes everything much faster.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Total sum = 10 + 10 + 3 + 7 + 6 = 36 (even)
- Number of splits = array length - 1 = 5 - 1 = 4
- **Answer:** 4

**💠 **Example 2**

**Analysis:**
- Total sum = 1 + 2 + 2 = 5 (odd)
- When total sum is odd, no split gives even difference
- **Answer:** 0

**💠 **Example 3**

**Analysis:**
- Total sum = 2 + 4 + 6 + 8 = 20 (even)
- Number of splits = 4 - 1 = 3
- **Answer:** 3

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: CALCULATING THE TOTAL SUM</span>**

**What's happening here:**
- We're accumulating all numbers in the array
- For `[10, 10, 3, 7, 6]`, the calculation goes:
  - `total_sum = 0 + 10 = 10`
  - `total_sum = 10 + 10 = 20`
  - `total_sum = 20 + 3 = 23`
  - `total_sum = 23 + 7 = 30`
  - `total_sum = 30 + 6 = 36`

**The point:** We need to know the whole array's sum to apply our mathematical insight.

---

**<span style="color:#1E90FF">STEP 2: APPLYING THE MATHEMATICAL INSIGHT</span>**

**Breaking this down:**
- `total_sum % 2 == 0` checks if the total sum is even
- If true: return `nums.length - 1` (all possible splits work)
- If false: return `0` (no splits work)

**Why `nums.length - 1` splits?**
For an array of length `n`, you can split between any two adjacent elements:
- Position 0: between first and second element
- Position 1: between second and third element
- ...
- Position n-2: between (n-1)th and nth element

That's exactly `n-1` possible split points.

**Example calculation:**
For array of length 5:
- Possible split indices: 0, 1, 2, 3
- That's 4 splits = 5 - 1 ✓

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/count-partitions-with-even-sum-difference/solutions/7393184/)_

```java
import java.util.*;

public class Solution3432_CountPartitionsWithEvenSumDifference_Approach2 {
    public int countPartitions(int[] nums) {
        int total_sum = 0;
        for (int num : nums) {
            total_sum += num;
        }

        return (total_sum % 2 == 0) ? nums.length - 1 : 0;
    }
}
```

### 💡 Approach 3: B K's Solution(1 Line Code🔥|| 100% Beats🎯|| Very Simple Math💢) — [`Solution3432_CountPartitionsWithEvenSumDifference_Approach3.java`](./Solution3432_CountPartitionsWithEvenSumDifference_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/count-partitions-with-even-sum-difference/solutions/7392477/)_

```java
import java.util.*;

public class Solution3432_CountPartitionsWithEvenSumDifference_Approach3 {
    public int countPartitions(int[] nums) {
        int sum = 0;
        for(int i = 0; i < nums.length; i++) sum += nums[i];  
        if(sum % 2 == 0) return nums.length - 1;
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3432_CountPartitionsWithEvenSumDifference_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3432_count_partitions_with_even_sum_difference/java/Solution3432_CountPartitionsWithEvenSumDifference_Approach1Test.java)
- [`Solution3432_CountPartitionsWithEvenSumDifference_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3432_count_partitions_with_even_sum_difference/java/Solution3432_CountPartitionsWithEvenSumDifference_Approach2Test.java)
- [`Solution3432_CountPartitionsWithEvenSumDifference_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3432_count_partitions_with_even_sum_difference/java/Solution3432_CountPartitionsWithEvenSumDifference_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
