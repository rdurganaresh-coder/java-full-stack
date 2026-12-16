<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3117 — Minimum Sum of Values by Dividing Array

### *Trees & Tries · Array, Binary Search, Dynamic Programming, Bit Manipulation, Segment Tree, Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3117** | 🔴 Hard | Array, Binary Search, Dynamic Programming, Bit Manipulation, Segment Tree, Queue | [`Solution3117_MinimumSumOfValuesByDividingArray.java`](./Solution3117_MinimumSumOfValuesByDividingArray.java) | [Open Problem](https://leetcode.com/problems/minimum-sum-of-values-by-dividing-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two arrays `nums` and `andValues` of length `n` and `m` respectively.

The **value** of an array is equal to the **last** element of that array.

You have to divide `nums` into `m` **disjoint contiguous** subarrays such that for the `i^th` subarray `[l_i, r_i]`, the bitwise `AND` of the subarray elements is equal to `andValues[i]`, in other words, `nums[l_i] & nums[l_i + 1] & ... & nums[r_i] == andValues[i]` for all `1 <= i <= m`, where `&` represents the bitwise `AND` operator.

Return _the**minimum** possible sum of the **values** of the _`m` _subarrays_`nums` _is divided into_. _If it is not possible to divide_`nums` _into_`m` _subarrays satisfying these conditions, return_ `-1`.

**Example 1:**

**Input:** nums = [1,4,3,3,2], andValues = [0,3,3,2]

**Output:** 12

**Explanation:**

The only possible way to divide `nums` is:

  1. `[1,4]` as `1 & 4 == 0`.
  2. `[3]` as the bitwise `AND` of a single element subarray is that element itself.
  3. `[3]` as the bitwise `AND` of a single element subarray is that element itself.
  4. `[2]` as the bitwise `AND` of a single element subarray is that element itself.



The sum of the values for these subarrays is `4 + 3 + 3 + 2 = 12`.

**Example 2:**

**Input:** nums = [2,3,5,7,7,7,5], andValues = [0,7,5]

**Output:** 17

**Explanation:**

There are three ways to divide `nums`:

  1. `[[2,3,5],[7,7,7],[5]]` with the sum of the values `5 + 7 + 5 == 17`.
  2. `[[2,3,5,7],[7,7],[5]]` with the sum of the values `7 + 7 + 5 == 19`.
  3. `[[2,3,5,7,7],[7],[5]]` with the sum of the values `7 + 7 + 5 == 19`.



The minimum possible sum of the values is `17`.

**Example 3:**

**Input:** nums = [1,2,3,4], andValues = [2]

**Output:** -1

**Explanation:**

The bitwise `AND` of the entire array `nums` is `0`. As there is no possible way to divide `nums` into a single subarray to have the bitwise `AND` of elements `2`, return `-1`.

**Constraints:**

  * `1 <= n == nums.length <= 10^4`
  * `1 <= m == andValues.length <= min(n, 10)`
  * `1 <= nums[i] < 10^5`
  * `0 <= andValues[j] < 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Bitwise AND DP | O(m × n × 31) | 100% Beat — [`Solution3117_MinimumSumOfValuesByDividingArray.java`](./Solution3117_MinimumSumOfValuesByDividingArray.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The main challenge is avoiding the O(m × n²) solution, which causes TLE.

For every ending index, we calculate the bitwise AND of subarrays ending there. As we extend a subarray to the left, its AND can only lose bits, so there are only a small number of distinct AND values (at most around 31 for integer values).

Therefore, instead of considering every possible starting position separately, we maintain only the distinct AND values and the minimum cost associated with each one.
**Approach**

<!-- Describe your approach to solving the problem. -->
We use Dynamic Programming.

- prev[i] = minimum sum required to divide the first i elements into j - 1 valid subarrays.
- For every position i, maintain all distinct bitwise AND values of subarrays ending at i.
- For each AND value, store the minimum cost before that subarray started.
- Extend the previous subarrays using:
              **newAnd = oldAnd & nums[i]**

- If the resulting AND equals andValues[j - 1], we can make it the j-th subarray.
- Since the value of a subarray is its last element, add nums[i] to the previous cost.
- After processing all positions, prev[n] contains the minimum answer.

If no valid partition exists, return -1.
**Complexity**

- Time complexity:O(m × n × log(MAX)), approximately O(31 × m × n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n + log(MAX)), approximately O(n + 31)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-sum-of-values-by-dividing-array/solutions/8533810/)_

```java
import java.util.*;

public class Solution3117_MinimumSumOfValuesByDividingArray {
    public int minimumValueSum(int[] nums, int[] andValues) {
        int n = nums.length;
        int m = andValues.length;

        final int INF = Integer.MAX_VALUE / 2;

        // prev[i] = minimum cost to divide first i elements
        // into (j-1) groups
        int[] prev = new int[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        for (int j = 1; j <= m; j++) {

            int[] cur = new int[n + 1];
            Arrays.fill(cur, INF);

            /*
             * Each state:
             * andVal = AND of a subarray ending at current index
             * cost   = minimum cost before that subarray started
             */
            int[] oldAnd = new int[32];
            int[] oldCost = new int[32];
            int oldSize = 0;

            for (int i = 0; i < n; i++) {

                int[] newAnd = new int[32];
                int[] newCost = new int[32];
                int newSize = 0;

                // Start a new subarray at i
                if (prev[i] != INF) {
                    newAnd[newSize] = nums[i];
                    newCost[newSize] = prev[i];
                    newSize++;
                }

                // Extend all previous subarrays
                for (int k = 0; k < oldSize; k++) {

                    int value = oldAnd[k] & nums[i];
                    int cost = oldCost[k];

                    // Merge equal consecutive AND values
                    if (newSize > 0 &&
                        newAnd[newSize - 1] == value) {

                        newCost[newSize - 1] =
                            Math.min(newCost[newSize - 1], cost);

                    } else {
                        newAnd[newSize] = value;
                        newCost[newSize] = cost;
                        newSize++;
                    }
                }

                // If this subarray's AND matches andValues[j - 1]
                for (int k = 0; k < newSize; k++) {

                    if (newAnd[k] == andValues[j - 1]) {
                        cur[i + 1] = Math.min(
                            cur[i + 1],
                            newCost[k] + nums[i]
                        );
                    }
                }

                // Move current states to old states
                System.arraycopy(newAnd, 0, oldAnd, 0, newSize);
                System.arraycopy(newCost, 0, oldCost, 0, newSize);
                oldSize = newSize;
            }

            prev = cur;
        }

        return prev[n] == INF ? -1 : prev[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3117_MinimumSumOfValuesByDividingArrayTest.java`](../../../../../../test/java/leetcode/trees/lc_3117_minimum_sum_of_values_by_dividing_array/java/Solution3117_MinimumSumOfValuesByDividingArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
