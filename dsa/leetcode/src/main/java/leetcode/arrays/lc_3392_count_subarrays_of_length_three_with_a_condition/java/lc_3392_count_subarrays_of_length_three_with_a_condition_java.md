<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3392 — Count Subarrays of Length Three With a Condition

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3392** | 🟢 Easy | Array | [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1.java`](./Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1.java) · [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2.java`](./Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2.java) · [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3.java`](./Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-subarrays-of-length-three-with-a-condition/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return the number of subarrays of length 3 such that the sum of the first and third numbers equals _exactly_ half of the second number.

**Example 1:**

**Input:** nums = [1,2,1,4,1]

**Output:** 1

**Explanation:**

Only the subarray `[1,4,1]` contains exactly 3 elements where the sum of the first and third numbers equals half the middle number.

**Example 2:**

**Input:** nums = [1,1,1]

**Output:** 0

**Explanation:**

`[1,1,1]` is the only subarray of length 3. However, its first and third numbers do not add to half the middle number.

**Constraints:**

  * `3 <= nums.length <= 100`
  * `-100 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1.java`](./Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1.java)

```java
import java.util.*;

public class Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1 {

    public int countSubarrays(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 1; i < n - 1; ++i) {
            if (nums[i] == (nums[i - 1] + nums[i + 1]) * 2) {
                ++ans;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: One Pass O(N) |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2.java`](./Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given an array `nums` and we need to count the number of subarrays of size `3` in it such that the sum of the 1st and 3rd number is equal to the half of the second number.
- **For example :** Some **valid subarrays** are
    - `[1, 4, 1]` as `1 + 1 == 4/2 => 2 == 2` so **valid**.
    - `[2, 6, 1]` as `2 + 1 == 6/2 => 3 == 3` so **valid**.
    - And so on...
- Some **invalid subarrays** are
    - `[1, 5, 1]` as `1 + 1 == 5/2 => 2 != 2.5` so **invalid**.
    - `[3, 4, 1]` as `3 + 1 == 4/2 => 4 != 2`so **invalid**.
    - And so on...
---
**💡 Using Brute Force**

- We simply **traverse through all the elements** of the array and check for the condition given in the problem.

- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🚶‍♂️ Example Walkthrough**

- For the **test case 1 :** `nums = [1,2,1,4,1]`
- Here is our initial setup,

- At `i = 0`,

- At `i = 1`,

- At `i = 2`,

- Therefore out of the 3 subarrays of size `3`, only **1 is valid**.
---
**🛠️ Brute Force Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-of-length-three-with-a-condition/solutions/6690259/)_

```java
import java.util.*;

public class Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2 {
    public int countSubarrays(int[] nums) {
        int count = 0;
        for (int i = 0; i + 2 < nums.length; i++) {
            if (2 * (nums[i] + nums[i + 2]) == nums[i + 1]) {
                count++;
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Simple Solution ||📏✨ Count Arithmetic Triplets in Array — [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3.java`](./Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

We are asked to find triplets of consecutive elements where the middle element is exactly the average of the two outer elements. This hints directly at checking **if three numbers form an arithmetic sequence**.

**🔍 Approach**

1. Loop through the array from index `0` to `n-3` (as we need three elements).
2. For each triplet `nums[i], nums[i+1], nums[i+2]`, check:
   - If `nums[i] + nums[i+2] == 2 * nums[i+1]`.
3. If true, increment the result counter.
4. Return the total count after the loop.

**📊 Complexity**

- **Time complexity:** $$O(n)$$
  Single pass through the array.

- **Space complexity:** $$O(1)$$
  Only constant space for counters.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-of-length-three-with-a-condition/solutions/6690433/)_

```java
import java.util.*;

public class Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3 {
    public int countSubarrays(int[] nums) {
        int res = 0;
        for (int i = 0; i < nums.length - 2; i++) {
            if ((nums[i] + nums[i + 2]) * 2 == nums[i + 1]) {
                res++;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3392_count_subarrays_of_length_three_with_a_condition/java/Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1Test.java)
- [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3392_count_subarrays_of_length_three_with_a_condition/java/Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2Test.java)
- [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3392_count_subarrays_of_length_three_with_a_condition/java/Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
