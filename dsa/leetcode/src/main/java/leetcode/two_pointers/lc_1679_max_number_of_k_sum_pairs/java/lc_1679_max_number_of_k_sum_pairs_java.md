<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1679 — Max Number of K-Sum Pairs

### *Sliding Window & Two Pointers · Array, Hash Table, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1679** | 🟡 Medium | Array, Hash Table, Two Pointers, Sorting | [`Solution1679_MaxNumberOfKSumPairs.java`](./Solution1679_MaxNumberOfKSumPairs.java) | [Open Problem](https://leetcode.com/problems/max-number-of-k-sum-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

In one operation, you can pick two numbers from the array whose sum equals `k` and remove them from the array.

Return _the maximum number of operations you can perform on the array_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4], k = 5
    **Output:** 2
    **Explanation:** Starting with nums = [1,2,3,4]:
    - Remove numbers 1 and 4, then nums = [2,3]
    - Remove numbers 2 and 3, then nums = []
    There are no more pairs that sum up to 5, hence a total of 2 operations.

**Example 2:**
    
    
    **Input:** nums = [3,1,3,4,3], k = 6
    **Output:** 1
    **Explanation:** Starting with nums = [3,1,3,4,3]:
    - Remove the first two 3's, then nums = [1,4,3]
    There are no more pairs that sum up to 6, hence a total of 1 operation.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 99.41% 🔥] | Beginner Friendly Explanation and Code 🚀 | Java, Python, C++, JavaScript — [`Solution1679_MaxNumberOfKSumPairs.java`](./Solution1679_MaxNumberOfKSumPairs.java)

#### 📝 Explanation

**🧠 Intuition**

We want to **maximize** the number of pairs `(i, j)` such that `nums[i] + nums[j] == k` and **each element can be used only once**.
This sounds similar to the **Two Sum** problem, but with a constraint of **maximum pairing** and **no reuse**.
Sorting the array and using two pointers from both ends helps us efficiently find valid pairs.

---

**🛠️ Approach**

* Sort the array `nums`.
* Use two pointers:

  * `i` starting from the beginning
  * `j` starting from the end
* While `i < j`:

  * If `nums[i] + nums[j] == k`, we found a valid pair, increment count and move both pointers inward.
  * If sum is too large, move `j` left.
  * If sum is too small, move `i` right.

---

**📈 Complexity**

* **Time complexity:** $O(n \log n)$ — Sorting takes $O(n \log n)$, two-pointer traversal is $O(n)$.
* **Space complexity:** $O(1)$ — No extra space used apart from variables.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/max-number-of-k-sum-pairs/solutions/7020670/)_

```java
import java.util.*;

public class Solution1679_MaxNumberOfKSumPairs {
    public int maxOperations(int[] nums, int k) {
        // Sort the array to use two-pointer technique
        Arrays.sort(nums);
        int count = 0;
        int i = 0;
        int j = nums.length - 1;

        while (i < j) {
            int sum = nums[i] + nums[j];

            if (sum == k) {
                // Found a valid pair
                count++;
                i++;
                j--;
            } else if (sum > k) {
                // Too big, move the end pointer
                j--;
            } else {
                // Too small, move the start pointer
                i++;
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1679_MaxNumberOfKSumPairsTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1679_max_number_of_k_sum_pairs/java/Solution1679_MaxNumberOfKSumPairsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
