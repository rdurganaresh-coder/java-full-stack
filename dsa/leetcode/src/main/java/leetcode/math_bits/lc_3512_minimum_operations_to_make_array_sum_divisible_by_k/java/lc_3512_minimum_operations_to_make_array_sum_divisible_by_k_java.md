<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3512 — Minimum Operations to Make Array Sum Divisible by K

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3512** | 🟢 Easy | Array, Math | [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1.java`](./Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1.java) · [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2.java`](./Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2.java) · [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3.java`](./Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-array-sum-divisible-by-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. You can perform the following operation any number of times:

  * Select an index `i` and replace `nums[i]` with `nums[i] - 1`.



Return the **minimum** number of operations required to make the sum of the array divisible by `k`.

**Example 1:**

**Input:** nums = [3,9,7], k = 5

**Output:** 4

**Explanation:**

  * Perform 4 operations on `nums[1] = 9`. Now, `nums = [3, 5, 7]`.
  * The sum is 15, which is divisible by 5.



**Example 2:**

**Input:** nums = [4,1,3], k = 4

**Output:** 0

**Explanation:**

  * The sum is 8, which is already divisible by 4. Hence, no operations are needed.



**Example 3:**

**Input:** nums = [3,2], k = 6

**Output:** 5

**Explanation:**

  * Perform 3 operations on `nums[0] = 3` and 2 operations on `nums[1] = 2`. Now, `nums = [0, 0]`.
  * The sum is 0, which is divisible by 6.



**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`
  * `1 <= k <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1.java`](./Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1.java)

```java
import java.util.*;

public class Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1 {

    public int minOperations(int[] nums, int k) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return sum % k;
    }
}
```

### 💡 Approach 2: 1-line|beats 100% — [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2.java`](./Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Easy one done in seconds.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. 1-line code C++
2. Add Py3
3. Add C loop solution
4. Add Java loop solution
5. Add Rust code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ Py3  0ms**

**Loop solution|C Rust 0ms**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-sum-divisible-by-k/solutions/7380130/)_

```java
import java.util.*;

public class Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2 {
    public int minOperations(int[] nums, int k) {
        int ans=0, n=nums.length;
        for(int i=0; i<n; i++) ans+=nums[i];
        return ans%k;
    }
}
```

### 💡 Approach 3: B K's Solution (1 Line Solution☠️|| 100% beats🎯|| 0ms💢|| All Languages⚡) — [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3.java`](./Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-sum-divisible-by-k/solutions/7380218/)_

```java
import java.util.*;

public class Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3 {
    public int minOperations(int[] nums, int k) {
        int sum = 0;
        for(int num : nums) sum += num;
        return sum % k;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3512_minimum_operations_to_make_array_sum_divisible_by_k/java/Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1Test.java)
- [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3512_minimum_operations_to_make_array_sum_divisible_by_k/java/Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2Test.java)
- [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3512_minimum_operations_to_make_array_sum_divisible_by_k/java/Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
