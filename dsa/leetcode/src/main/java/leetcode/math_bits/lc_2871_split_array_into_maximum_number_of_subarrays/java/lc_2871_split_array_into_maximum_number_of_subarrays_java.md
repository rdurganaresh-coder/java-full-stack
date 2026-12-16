<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2871 — Split Array Into Maximum Number of Subarrays

### *Bit Manipulation & Math · Array, Greedy, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2871** | 🟡 Medium | Array, Greedy, Bit Manipulation | [`Solution2871_SplitArrayIntoMaximumNumberOfSubarrays.java`](./Solution2871_SplitArrayIntoMaximumNumberOfSubarrays.java) | [Open Problem](https://leetcode.com/problems/split-array-into-maximum-number-of-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of **non-negative** integers.

We define the score of subarray `nums[l..r]` such that `l <= r` as `nums[l] AND nums[l + 1] AND ... AND nums[r]` where **AND** is the bitwise `AND` operation.

Consider splitting the array into one or more subarrays such that the following conditions are satisfied:

  * **E****ach** element of the array belongs to **exactly** one subarray.
  * The sum of scores of the subarrays is the **minimum** possible.



Return _the**maximum** number of subarrays in a split that satisfies the conditions above._

A **subarray** is a contiguous part of an array.

**Example 1:**
    
    
    **Input:** nums = [1,0,2,0,1,2]
    **Output:** 3
    **Explanation:** We can split the array into the following subarrays:
    - [1,0]. The score of this subarray is 1 AND 0 = 0.
    - [2,0]. The score of this subarray is 2 AND 0 = 0.
    - [1,2]. The score of this subarray is 1 AND 2 = 0.
    The sum of scores is 0 + 0 + 0 = 0, which is the minimum possible score that we can obtain.
    It can be shown that we cannot split the array into more than 3 subarrays with a total score of 0. So we return 3.
    

**Example 2:**
    
    
    **Input:** nums = [5,7,1,3]
    **Output:** 1
    **Explanation:** We can split the array into one subarray: [5,7,1,3] with a score of 1, which is the minimum possible score that we can obtain.
    It can be shown that we cannot split the array into more than 1 subarray with a total score of 1. So we return 1.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Greedy + Bitwise AND | Maximum Zero-AND Partitions | O(n) — [`Solution2871_SplitArrayIntoMaximumNumberOfSubarrays.java`](./Solution2871_SplitArrayIntoMaximumNumberOfSubarrays.java)

#### 📝 Explanation

**🟢 Greedy + Bitwise AND | Maximum Zero-AND Partitions | O(n)**

**Intuition**

The bitwise **AND** operation is monotonic:

$$
a \;\&\; b \;\&\; c \le a \;\&\; b
$$

Once a bit becomes `0`, it can never become `1` again after AND-ing more numbers.

Therefore, if the AND of the entire array is non-zero, every subarray partition will also have a non-zero AND, so the array itself must remain as a single subarray.

Otherwise, if the overall AND is `0`, we should create a partition **as soon as the running AND becomes `0`**. Delaying the cut cannot increase the number of partitions because extending the current subarray cannot make its AND non-zero again.

---

**Approach**

**Step 1: Compute the AND of the entire array**

Initialize the AND with all bits set.

Compute:

$$
overall = nums_1 \;\&\; nums_2 \;\&\; \cdots \;\&\; nums_n
$$

If:

$$
overall \ne 0
$$

return `1`, since no partition can produce a smaller AND value.

---

**Step 2: Greedily build partitions**

Maintain the running AND of the current subarray.

For every element:

$$
running \;=\; running \;\&\; nums[i]
$$

Whenever:

$$
running = 0
$$

a valid partition is formed.

Increment the answer and reset the running AND back to all bits set to begin a new subarray.

---

**Step 3: Return the number of partitions**

The greedy strategy always creates the earliest possible partition, leaving the maximum remaining elements for future partitions.

---

**Complexity**

- Time complexity:

$$
O(n)
$$

The array is scanned twice.

- Space complexity:

$$
O(1)
$$

Only a few integer variables are used.

---

**Key Insight**

Because bitwise AND is **monotonic**, extending a subarray can only keep or decrease its AND value—it can never restore cleared bits.

Therefore, once the running AND becomes `0`, making a partition immediately is always optimal, yielding the maximum possible number of zero-AND subarrays.

_Explanation source: [original post](https://leetcode.com/problems/split-array-into-maximum-number-of-subarrays/solutions/8523463/)_

```java
import java.util.*;

public class Solution2871_SplitArrayIntoMaximumNumberOfSubarrays {

    public int maxSubarrays(int[] nums) {

        int all = (1 << 30) - 1;

        int overall = all;

        for (int num : nums)
            overall &= num;

        if (overall != 0)
            return 1;

        int running = all;
        int answer = 0;

        for (int num : nums) {

            running &= num;

            if (running == 0) {
                answer++;
                running = all;
            }
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2871_SplitArrayIntoMaximumNumberOfSubarraysTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2871_split_array_into_maximum_number_of_subarrays/java/Solution2871_SplitArrayIntoMaximumNumberOfSubarraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
