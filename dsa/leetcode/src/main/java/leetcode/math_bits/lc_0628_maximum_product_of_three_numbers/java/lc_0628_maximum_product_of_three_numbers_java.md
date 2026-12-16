<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #628 — Maximum Product of Three Numbers

### *Bit Manipulation & Math · Array, Math, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#628** | 🟢 Easy | Array, Math, Sorting | [`Solution0628_MaximumProductOfThreeNumbers_Approach1.java`](./Solution0628_MaximumProductOfThreeNumbers_Approach1.java) · [`Solution0628_MaximumProductOfThreeNumbers_Approach2.java`](./Solution0628_MaximumProductOfThreeNumbers_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-product-of-three-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

Find three numbers whose product is **maximum** and return the **maximum** product.

**Example 1:**

**Input:** nums = [1,2,-3]

**Output:** -6

**Explanation:**

The only three numbers are 1, 2, and -3, so the maximum product is `1 * 2 * -3 = -6`.

**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** 24

**Explanation:**

The largest product comes from the three greatest numbers: `2 * 3 * 4 = 24`.

**Example 3:**

**Input:** nums = [-1,-2,-3]

**Output:** -6

**Explanation:**

The only three numbers are -1, -2, and -3, so the maximum product is `(-1) * (-2) * (-3) = -6`.

**Constraints:**

  * `3 <= nums.length <= 10^4`
  * `-1000 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Brute Force O(n³) → Sorting O(NlogN) →  Optimal O(n) ✅ | 3 Max + 2 Min Trick 🔥| Intuition + Dry Run — [`Solution0628_MaximumProductOfThreeNumbers_Approach1.java`](./Solution0628_MaximumProductOfThreeNumbers_Approach1.java)

#### 📝 Explanation

**Approach 1: Brute Force (TLE)**

**Intuition**

The simplest approach is to try every possible combination of **three different elements**.

For every triplet `(i, j, k)`, calculate:

and keep track of the maximum product.

This approach is easy to understand, but it becomes too slow for large arrays because it checks all possible triplets.

**Approach**

1. Use three nested loops.
2. Select every possible combination of three indices.
3. Calculate the product of the three selected numbers.
4. Update the maximum product.
5. Return the maximum product.

**Complexity**

- **Time complexity:** `O(n³)`
- **Space complexity:** `O(1)`

**Approach 2: Sorting**

**Intuition**

After sorting the array in ascending order, we know the positions of the smallest and largest elements.

The maximum product of three numbers can only be one of these two possibilities:

**Case 1: Three largest numbers**

**Case 2: Two smallest numbers and the largest number**

The second case is important when the two smallest numbers are negative.

For example:

Therefore, after sorting, we only need to check these two possibilities.

**Approach**

1. Sort the array in ascending order.
2. Take the three largest elements and calculate their product.
3. Take the two smallest elements and the largest element and calculate their product.
4. Return the maximum of these two products.

**Dry Run**

**Input**

After sorting:

**Possibility 1: Three largest**

**Possibility 2: Two smallest + largest**

Therefore:

**Complexity**

- **Time complexity:** `O(n log n)`
  - Sorting takes `O(n log n)`.
  - Calculating the two products takes `O(1)`.

- **Space complexity:** `O(log n)`
  - Java's primitive array sorting uses stack space internally.

**Approach 3: One Pass - Track 3 Maximums and 2 Minimums (Optimal)**

**Intuition**

We can avoid sorting completely.

The maximum product of three numbers can come from only two possibilities:

**Case 1: Three largest numbers**

**Case 2: Two smallest numbers and the largest number**

The second case is important because two negative numbers produce a positive product.

For example:

So, while traversing the array, we only need to maintain:

- The **three largest** numbers.
- The **two smallest** numbers.

Then calculate both possible products and take the maximum.

**Approach**

1. Maintain `max1`, `max2`, and `max3` for the three largest elements.
2. Maintain `min1` and `min2` for the two smallest elements.
3. Traverse the array only once.
4. Update the maximum values whenever necessary.
5. Update the minimum values whenever necessary.
6. Calculate:

and

7. Return the larger product.

**Dry Run**

**Input**

**Tracking Values**

| Element | max1 | max2 | max3 | min1 | min2 |
|--------:|-----:|-----:|-----:|-----:|-----:|
| -10 | -10 | -1000 | -1000 | -10 | 0 |
| -10 | -10 | -10 | -1000 | -10 | -10 |
| 5 | 5 | -10 | -10 | -10 | -10 |
| 2 | 5 | 2 | -10 | -10 | -10 |

Now calculate:

Therefore:

**Complexity**

- **Time complexity:** `O(n)`
  - We traverse the array only once.

- **Space complexity:** `O(1)`
  - Only five variables are used.

**Comparison**

| Approach | Time | Space | Result |
|---|---:|---:|---|
| Brute Force | `O(n³)` | `O(1)` | ❌ TLE |
| Sorting | `O(n log n)` | `O(log n)` | ✅ Accepted |
| One Pass | `O(n)` | `O(1)` | 🚀 Optimal |
---

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-three-numbers/solutions/8420316/)_

```java
import java.util.*;

public class Solution0628_MaximumProductOfThreeNumbers_Approach1 {
    public int maximumProduct(int[] nums) {
        int max = Integer.MIN_VALUE;

        for(int i = 0; i < nums.length; i++){
            for(int j = i + 1; j < nums.length; j++){
                for(int k = j + 1; k < nums.length; k++){
                    max = Math.max(max, nums[i] * nums[j] * nums[k]);
                }
            }
        }

        return max;
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% | 2-Liner 📝| Easy to Understand 💡  — [`Solution0628_MaximumProductOfThreeNumbers_Approach2.java`](./Solution0628_MaximumProductOfThreeNumbers_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to find the maximum product of any three numbers in an array. The key insight is that the maximum product can come from either the three largest numbers (all positive or mixed), or the two smallest numbers (most negative) multiplied by the largest number (negative × negative × positive = large positive). Sorting helps identify these extremes.

**Approach**

We'll use a sorting with extreme comparison strategy:
1. **Sorting**: Arrange array in ascending order to access extremes easily
2. **Case 1 - Three largest**: Product of last three elements (nums[-1] × nums[-2] × nums[-3])
3. **Case 2 - Two smallest + largest**: Product of first two and last (nums[0] × nums[1] × nums[-1])
4. **Maximum selection**: Return the larger of these two products
5. **Edge handling**: This approach handles negative numbers, zeros, and all-positive arrays

This approach considers both scenarios where maximum product can occur.

**Complexity**

- Time complexity: $$O(n \log n)$$
  Where n is the array length, dominated by the sorting operation.

- Space complexity: $$O(1)$$
  We use constant extra space (sorting is typically in-place).

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-three-numbers/solutions/7561765/)_

```java
import java.util.*;

public class Solution0628_MaximumProductOfThreeNumbers_Approach2 {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        int prod1 = nums[n-1] * nums[n-2] * nums[n-3];
        int prod2 = nums[n-1] * nums[0] * nums[1];

        return Math.max(prod1, prod2);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0628_MaximumProductOfThreeNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0628_maximum_product_of_three_numbers/java/Solution0628_MaximumProductOfThreeNumbers_Approach1Test.java)
- [`Solution0628_MaximumProductOfThreeNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0628_maximum_product_of_three_numbers/java/Solution0628_MaximumProductOfThreeNumbers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
