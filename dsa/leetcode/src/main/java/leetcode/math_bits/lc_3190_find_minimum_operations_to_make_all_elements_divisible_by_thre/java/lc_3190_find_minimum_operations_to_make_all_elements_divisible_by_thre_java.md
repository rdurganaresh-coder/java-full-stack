<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3190 — Find Minimum Operations to Make All Elements Divisible by Three

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3190** | 🟢 Easy | Array, Math | [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1.java`](./Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1.java) · [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2.java`](./Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2.java) · [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3.java`](./Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. In one operation, you can add or subtract 1 from **any** element of `nums`.

Return the **minimum** number of operations to make all elements of `nums` divisible by 3.

**Example 1:**

**Input:** nums = [1,2,3,4]

**Output:** 3

**Explanation:**

All array elements can be made divisible by 3 using 3 operations:

  * Subtract 1 from 1.
  * Add 1 to 2.
  * Subtract 1 from 4.



**Example 2:**

**Input:** nums = [3,6,9]

**Output:** 0

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1.java`](./Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1.java)

```java
import java.util.*;

public class Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1 {

    public int minimumOperations(int[] nums) {
        int sum = 0;
        for (int x : nums) {
            int rem = x % 3;
            sum += Math.min(rem, 3 - rem);
        }
        return sum;
    }
}
```

### 💡 Approach 2: O(n) || Math — [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2.java`](./Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2.java)

#### 📝 Explanation

**Intution**

- The remainder of a number when divided by 3 falls within the range [1, 2]. In either case, we increment the answer by one. Specifically, if the remainder is 2, we increment the answer; otherwise, we perform a decrement operation.
**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/solutions/5352878/)_

```java
import java.util.*;

public class Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2 {
    public int minimumOperations(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 3 != 0) {
                ans++;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: ✅ BEATS 💯 ✅  ⚡ ONE LINE SOLUTION ⚡ C, C++, JAVA, PYTHON — [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3.java`](./Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3.java)

```java
import java.util.*;

public class Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3 {
    public int minimumOperations(int[] nums) {
        int res = 0;
        for (int num : nums) {
            if (num % 3 != 0) res++;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3190_find_minimum_operations_to_make_all_elements_divisible_by_thre/java/Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1Test.java)
- [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3190_find_minimum_operations_to_make_all_elements_divisible_by_thre/java/Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2Test.java)
- [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3190_find_minimum_operations_to_make_all_elements_divisible_by_thre/java/Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
