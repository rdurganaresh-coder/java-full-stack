<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2221 — Find Triangular Sum of an Array

### *Bit Manipulation & Math · Array, Math, Simulation, Combinatorics, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2221** | 🟡 Medium | Array, Math, Simulation, Combinatorics, Number Theory | [`Solution2221_FindTriangularSumOfAnArray_Approach1.java`](./Solution2221_FindTriangularSumOfAnArray_Approach1.java) · [`Solution2221_FindTriangularSumOfAnArray_Approach2.java`](./Solution2221_FindTriangularSumOfAnArray_Approach2.java) · [`Solution2221_FindTriangularSumOfAnArray_Approach3.java`](./Solution2221_FindTriangularSumOfAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-triangular-sum-of-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`, where `nums[i]` is a digit between `0` and `9` (**inclusive**).

The **triangular sum** of `nums` is the value of the only element present in `nums` after the following process terminates:

  1. Let `nums` comprise of `n` elements. If `n == 1`, **end** the process. Otherwise, **create** a new **0-indexed** integer array `newNums` of length `n - 1`.
  2. For each index `i`, where `0 <= i < n - 1`, **assign** the value of `newNums[i]` as `(nums[i] + nums[i+1]) % 10`, where `%` denotes modulo operator.
  3. **Replace** the array `nums` with `newNums`.
  4. **Repeat** the entire process starting from step 1.



Return _the triangular sum of_ `nums`.

**Example 1:**

![](./images/lc_2221_find_triangular_sum_of_an_array_img1.png)
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 8
    **Explanation:**
    The above diagram depicts the process from which we obtain the triangular sum of the array.

**Example 2:**
    
    
    **Input:** nums = [5]
    **Output:** 5
    **Explanation:**
    Since there is only one element in nums, the triangular sum is the value of that element itself.

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2221_FindTriangularSumOfAnArray_Approach1.java`](./Solution2221_FindTriangularSumOfAnArray_Approach1.java)

```java
import java.util.*;

public class Solution2221_FindTriangularSumOfAnArray_Approach1 {

    public int triangularSum(int[] nums) {
        List<Integer> current = Arrays.stream(nums)
            .boxed()
            .collect(Collectors.toList());
        while (current.size() > 1) {
            List<Integer> newNums = new ArrayList<>();
            for (int i = 0; i < current.size() - 1; ++i) {
                newNums.add((current.get(i) + current.get(i + 1)) % 10);
            }
            current = newNums;
        }
        return current.get(0);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2221_FindTriangularSumOfAnArray_Approach2.java`](./Solution2221_FindTriangularSumOfAnArray_Approach2.java)

```java
import java.util.*;

public class Solution2221_FindTriangularSumOfAnArray_Approach2 {
    public int triangularSum(int[] nums) {
        int n = nums.length;
        int n1 = n - 1;

        // Precompute C(n, k) mod 5 for digits 0..4
        int[][] C5 = new int[5][5];
        for (int i = 0; i < 5; ++i) {
            C5[i][0] = 1;
            C5[i][i] = 1;
            for (int j = 1; j < i; ++j) {
                C5[i][j] = (C5[i - 1][j - 1] + C5[i - 1][j]) % 5;
            }
        }

        int ans = 0;

        for (int i = 0; i <= n1; ++i) {
            int a2 = combMod2(n1, i);
            int a5 = combMod5(n1, i, C5);

            // Combine via CRT
            int coeffMod10 = (5 * a2 + 6 * a5) % 10;

            ans = (ans + coeffMod10 * (nums[i] % 10)) % 10;
        }

        return ans;
    }

    private int combMod2(int n, int k) {
        while (n > 0 || k > 0) {
            int nb = n & 1, kb = k & 1;
            if (kb > nb) return 0;
            n >>= 1; k >>= 1;
        }
        return 1;
    }

    private int combMod5(int n, int k, int[][] C5) {
        int res = 1;
        while (n > 0 || k > 0) {
            int nd = n % 5;
            int kd = k % 5;
            if (kd > nd) return 0;
            res = (res * C5[nd][kd]) % 5;
            n /= 5; k /= 5;
        }
        return res;
    }
}
```

### 💡 Approach 3: Simple & Clean ✅ | Easy Explanation 📘 | Efficient ⚡ | Beats 100% 🚀 | Beginner-Friendly 👶 — [`Solution2221_FindTriangularSumOfAnArray_Approach3.java`](./Solution2221_FindTriangularSumOfAnArray_Approach3.java)

#### 📝 Explanation

**Intuition**

This problem asks us to find the final value after repeatedly reducing an array by creating a new array where each element is the sum of two adjacent elements from the previous array, continuing until a single element remains. The optimized approach uses Pascal's triangle coefficients - each element in the final result is determined by binomial coefficients multiplied by the original array values.

**Approach**

We'll use a mathematical optimization with combinatorics:
1. **Combinatorial insight**: The final value equals the sum of each original element multiplied by its binomial coefficient
2. **Coefficient calculation**: Use `comb(n-1, i)` to get the coefficient for position i
3. **Weighted sum**: Multiply each array element by its corresponding binomial coefficient
4. **Modulo operation**: Apply mod 10 at each step to keep values manageable
5. **Single-pass solution**: Calculate result directly without simulating intermediate arrays

This approach transforms an O(n²) simulation into an O(n) mathematical calculation by recognizing the underlying combinatorial pattern.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the array length, for computing binomial coefficients and weighted sum.

- Space complexity: $$O(1)$$
  We only use constant extra space for the accumulator, as binomial coefficient calculation is handled internally.

**Code (My initial approach but inefficient)**

**Code (Optimised)**

_Explanation source: [original post](https://leetcode.com/problems/find-triangular-sum-of-an-array/solutions/7234998/)_

```java
import java.util.*;

public class Solution2221_FindTriangularSumOfAnArray_Approach3 {
    public int triangularSum(int[] nums) {
        int n = nums.length;
        
        for (int size = n; size > 1; size--) {
            for (int i = 0; i < size - 1; i++) {
                nums[i] = (nums[i] + nums[i + 1]) % 10;
            }
        }

        return nums[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2221_FindTriangularSumOfAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2221_find_triangular_sum_of_an_array/java/Solution2221_FindTriangularSumOfAnArray_Approach1Test.java)
- [`Solution2221_FindTriangularSumOfAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2221_find_triangular_sum_of_an_array/java/Solution2221_FindTriangularSumOfAnArray_Approach2Test.java)
- [`Solution2221_FindTriangularSumOfAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2221_find_triangular_sum_of_an_array/java/Solution2221_FindTriangularSumOfAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
