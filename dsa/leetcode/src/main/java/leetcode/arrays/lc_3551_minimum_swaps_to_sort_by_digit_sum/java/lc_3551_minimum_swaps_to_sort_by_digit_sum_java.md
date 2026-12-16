<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3551 — Minimum Swaps to Sort by Digit Sum

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3551** | 🟡 Medium | Array, Hash Table, Sorting | [`Solution3551_MinimumSwapsToSortByDigitSum_Approach1.java`](./Solution3551_MinimumSwapsToSortByDigitSum_Approach1.java) · [`Solution3551_MinimumSwapsToSortByDigitSum_Approach2.java`](./Solution3551_MinimumSwapsToSortByDigitSum_Approach2.java) · [`Solution3551_MinimumSwapsToSortByDigitSum_Approach3.java`](./Solution3551_MinimumSwapsToSortByDigitSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-swaps-to-sort-by-digit-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of **distinct** positive integers. You need to sort the array in **increasing** order based on the sum of the digits of each number. If two numbers have the same digit sum, the **smaller** number appears first in the sorted order.

Return the **minimum** number of swaps required to rearrange `nums` into this sorted order.

A **swap** is defined as exchanging the values at two distinct positions in the array.

**Example 1:**

**Input:** nums = [37,100]

**Output:** 1

**Explanation:**

  * Compute the digit sum for each integer: `[3 + 7 = 10, 1 + 0 + 0 = 1] → [10, 1]`
  * Sort the integers based on digit sum: `[100, 37]`. Swap `37` with `100` to obtain the sorted order.
  * Thus, the minimum number of swaps required to rearrange `nums` is 1.



**Example 2:**

**Input:** nums = [22,14,33,7]

**Output:** 0

**Explanation:**

  * Compute the digit sum for each integer: `[2 + 2 = 4, 1 + 4 = 5, 3 + 3 = 6, 7 = 7] → [4, 5, 6, 7]`
  * Sort the integers based on digit sum: `[22, 14, 33, 7]`. The array is already sorted.
  * Thus, the minimum number of swaps required to rearrange `nums` is 0.



**Example 3:**

**Input:** nums = [18,43,34,16]

**Output:** 2

**Explanation:**

  * Compute the digit sum for each integer: `[1 + 8 = 9, 4 + 3 = 7, 3 + 4 = 7, 1 + 6 = 7] → [9, 7, 7, 7]`
  * Sort the integers based on digit sum: `[16, 34, 43, 18]`. Swap `18` with `16`, and swap `43` with `34` to obtain the sorted order.
  * Thus, the minimum number of swaps required to rearrange `nums` is 2.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `nums` consists of **distinct** positive integers.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3551_MinimumSwapsToSortByDigitSum_Approach1.java`](./Solution3551_MinimumSwapsToSortByDigitSum_Approach1.java)

```java
import java.util.*;

public class Solution3551_MinimumSwapsToSortByDigitSum_Approach1 {

    public int minSwaps(int[] nums) {
        int n = nums.length;
        int[] digitSum = new int[n];
        for (int i = 0; i < n; i++) {
            int x = nums[i],
                sum = 0;
            while (x > 0) {
                sum += x % 10;
                x /= 10;
            }
            digitSum[i] = sum;
        }

        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        Arrays.sort(indices, (a, b) -> {
            if (digitSum[a] != digitSum[b]) {
                return Integer.compare(digitSum[a], digitSum[b]);
            }
            return Integer.compare(nums[a], nums[b]);
        });

        int[] targetPos = new int[n];
        for (int pos = 0; pos < n; pos++) {
            targetPos[indices[pos]] = pos;
        }

        boolean[] visited = new boolean[n];
        int cycles = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                cycles++;
                int j = i;
                while (!visited[j]) {
                    visited[j] = true;
                    j = targetPos[j];
                }
            }
        }

        return n - cycles;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3551_MinimumSwapsToSortByDigitSum_Approach2.java`](./Solution3551_MinimumSwapsToSortByDigitSum_Approach2.java)

```java
import java.util.*;

public class Solution3551_MinimumSwapsToSortByDigitSum_Approach2 {

    public int minSwaps(int[] nums) {
        int n = nums.length;
        int[] digitSum = new int[n];
        for (int i = 0; i < n; i++) {
            int x = nums[i],
                sum = 0;
            while (x > 0) {
                sum += x % 10;
                x /= 10;
            }
            digitSum[i] = sum;
        }

        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        Arrays.sort(indices, (a, b) -> {
            if (digitSum[a] != digitSum[b]) {
                return Integer.compare(digitSum[a], digitSum[b]);
            }
            return Integer.compare(nums[a], nums[b]);
        });

        int[] targetPos = new int[n];
        for (int pos = 0; pos < n; pos++) {
            targetPos[indices[pos]] = pos;
        }

        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int components = n;

        for (int i = 0; i < n; i++) {
            int ri = find(parent, i);
            int rj = find(parent, targetPos[i]);
            if (ri != rj) {
                parent[ri] = rj;
                components--;
            }
        }

        return n - components;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}
```

### 💡 Approach 3: ✅ Send Every Value Home | Sort + Cycle Decomposition | O(nlogn) | Beats 100% — [`Solution3551_MinimumSwapsToSortByDigitSum_Approach3.java`](./Solution3551_MinimumSwapsToSortByDigitSum_Approach3.java)

#### 📝 Explanation

**Intuition**

First find where every value must end up: sort by the pair (digit sum, value). The value breaks ties, and since all values are distinct, each one gets exactly one .

Now draw an arrow from every position  to . Each position sends one arrow and receives one, so the arrows split into cycles:
- A value that is already home is a cycle of length $1$ and needs no swaps.
- In a cycle of length $L$, every swap sends one value home for good, and the last swap sends two values home at once, so the cycle takes $L - 1$ swaps.
- We can't do better: each swap raises the number of cycles by at most $1$, and the sorted array has $n$ cycles. Starting from $c$ cycles, we need at least $n - c$ swaps.

So the answer is $n - c$, and "send the value at  home" achieves it.

Example:

- Digit sums are , so the sorted order is :  first by digit sum, then  by value.
- , so the cycles are  and .
- Send  home to : , 1 swap.
- Send  home to , and  lands at  too: , 2 swaps.

Total:  ✅

**Approach: Sort + Cycle Decomposition | O(n log n)**

1. Sort the values by (digit sum, value) and save each value's final position in .
2. Build , the position where the value at  must go.
3. For each , while , swap the value at  with the one at  and count the swap.

Each swap sends one value home for good, so the loop makes at most  swaps in total.

**Complexity:** $O(n \log n)$ time for the sort, $O(n)$ space.

**Bonus: NumPy | Beats 100%**

The same algorithm, with the heavy work moved into C:
- A table of digit sums for  is built once, so each digit sum is two lookups: .
-  puts the digit sum above the value: . Values are below $2^{30}$, so sorting the keys sorts by (digit sum, value).
-  lists the indices in sorted order, and a second  gives each index its position in that list: exactly .
- The swap loop stays in plain Python on a list.

About x6-7 faster than the main solution.

**Cycles in NumPy Too**

Idea by [@Stefan Pochmann](/u/StefanPochmann):
- One  is enough.  is the  arrows reversed, and reversed arrows form the same cycles.
- Pointer doubling labels every position with the smallest index on its cycle.  takes what the jump target has seen, and  doubles the jump, so $\lceil \log_2 n \rceil$ rounds cover every cycle.
- Each cycle has exactly one position with , so the answer is $n$ minus that count.

About x2 faster than the first numpy.

_Explanation source: [original post](https://leetcode.com/problems/minimum-swaps-to-sort-by-digit-sum/solutions/8575948/)_

```java
import java.util.*;

public class Solution3551_MinimumSwapsToSortByDigitSum_Approach3 {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        long[] keyed = new long[n];  // digit sum in the high bits, value in the low bits
        for (int i = 0; i < n; i++) keyed[i] = (long) digitSum(nums[i]) << 32 | nums[i];
        Arrays.sort(keyed);
        Map<Integer, Integer> rank = new HashMap<>();  // final position of each value
        for (int k = 0; k < n; k++) rank.put((int) keyed[k], k);
        int[] home = new int[n];  // where the value at each position must go
        for (int i = 0; i < n; i++) home[i] = rank.get(nums[i]);

        int swaps = 0;
        for (int i = 0; i < n; i++) {
            while (home[i] != i) {  // send the value at i home, take that spot's value in exchange
                int j = home[i];
                home[i] = home[j];
                home[j] = j;
                swaps++;
            }
        }
        return swaps;
    }

    private int digitSum(int x) {
        int s = 0;
        for (; x > 0; x /= 10) s += x % 10;
        return s;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3551_MinimumSwapsToSortByDigitSum_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3551_minimum_swaps_to_sort_by_digit_sum/java/Solution3551_MinimumSwapsToSortByDigitSum_Approach1Test.java)
- [`Solution3551_MinimumSwapsToSortByDigitSum_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3551_minimum_swaps_to_sort_by_digit_sum/java/Solution3551_MinimumSwapsToSortByDigitSum_Approach2Test.java)
- [`Solution3551_MinimumSwapsToSortByDigitSum_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3551_minimum_swaps_to_sort_by_digit_sum/java/Solution3551_MinimumSwapsToSortByDigitSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
