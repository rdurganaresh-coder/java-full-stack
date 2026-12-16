<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3139 — Minimum Cost to Equalize Array

### *Arrays, Hashing & Greedy · Array, Greedy, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3139** | 🔴 Hard | Array, Greedy, Enumeration | [`Solution3139_MinimumCostToEqualizeArray.java`](./Solution3139_MinimumCostToEqualizeArray.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-equalize-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and two integers `cost1` and `cost2`. You are allowed to perform **either** of the following operations **any** number of times:

  * Choose an index `i` from `nums` and **increase** `nums[i]` by `1` for a cost of `cost1`.
  * Choose two **different** indices `i`, `j`, from `nums` and **increase** `nums[i]` and `nums[j]` by `1` for a cost of `cost2`.



Return the **minimum** **cost** required to make all elements in the array **equal** _._

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [4,1], cost1 = 5, cost2 = 2

**Output:** 15

**Explanation:**

The following operations can be performed to make the values equal:

  * Increase `nums[1]` by 1 for a cost of 5. `nums` becomes `[4,2]`.
  * Increase `nums[1]` by 1 for a cost of 5. `nums` becomes `[4,3]`.
  * Increase `nums[1]` by 1 for a cost of 5. `nums` becomes `[4,4]`.



The total cost is 15.

**Example 2:**

**Input:** nums = [2,3,3,3,5], cost1 = 2, cost2 = 1

**Output:** 6

**Explanation:**

The following operations can be performed to make the values equal:

  * Increase `nums[0]` and `nums[1]` by 1 for a cost of 1. `nums` becomes `[3,4,3,3,5]`.
  * Increase `nums[0]` and `nums[2]` by 1 for a cost of 1. `nums` becomes `[4,4,4,3,5]`.
  * Increase `nums[0]` and `nums[3]` by 1 for a cost of 1. `nums` becomes `[5,4,4,4,5]`.
  * Increase `nums[1]` and `nums[2]` by 1 for a cost of 1. `nums` becomes `[5,5,5,4,5]`.
  * Increase `nums[3]` by 1 for a cost of 2. `nums` becomes `[5,5,5,5,5]`.



The total cost is 6.

**Example 3:**

**Input:** nums = [3,5,3], cost1 = 1, cost2 = 3

**Output:** 4

**Explanation:**

The following operations can be performed to make the values equal:

  * Increase `nums[0]` by 1 for a cost of 1. `nums` becomes `[4,5,3]`.
  * Increase `nums[0]` by 1 for a cost of 1. `nums` becomes `[5,5,3]`.
  * Increase `nums[2]` by 1 for a cost of 1. `nums` becomes `[5,5,4]`.
  * Increase `nums[2]` by 1 for a cost of 1. `nums` becomes `[5,5,5]`.



The total cost is 4.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`
  * `1 <= cost1 <= 10^6`
  * `1 <= cost2 <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [C++/Python/Java] Clean O(N) Greedy Pairing & Bounded Target Search | 100% Speed ⚡ — [`Solution3139_MinimumCostToEqualizeArray.java`](./Solution3139_MinimumCostToEqualizeArray.java)

#### 📝 Explanation

**💡 Intuition**

To make all elements equal, every element must reach some common target $T \ge \max(nums)$.
Two available operations:
1. Increase 1 element by 1 with cost `cost1`.
2. Increase 2 distinct elements by 1 with cost `cost2`.
- If $2 \cdot cost1 \le cost2$ or $N \le 2$: Pair operations offer zero savings or cannot close gaps. We only use single operations targeting $\max(nums)$.
- If $2 \cdot cost1 > cost2$: Pair operations save cost!
  - Total increments needed: $S = N \cdot T - \sum nums$.
  - Maximum gap: $d_{max} = T - \min(nums)$ (belongs to the minimum element).
  - Sum of all other gaps: $s_{other} = S - d_{max}$.
  - **Case A ($d_{max} > s_{other}$)**: The minimum element dominates and cannot be completely paired. We make $s_{other}$ pairs of cost `cost2`, and the leftover $(d_{max} - s_{other})$ increments are done singly with cost `cost1`.
  - **Case B ($d_{max} \le s_{other}$)**: Every increment can be paired up except at most 1 single due to parity! Cost is $\lfloor S / 2 \rfloor \cdot cost2 + (S \bmod 2) \cdot cost1$.
Increasing $T$ beyond $\max(nums)$ increases $s_{other}$ by $N - 1 \ge 2$ while $d_{max}$ only increases by 1. Once $d_{max} \le s_{other}$, increasing $T$ strictly worsens the cost. Checking $T \in [\max(nums), \min(2 \max(nums), T_{bal} + 2)]$ guarantees finding the global minimum in $\mathcal{O}(N)$ time!

**🛠️ Approach**

1. 🔍 **Find Extremes**: In one pass, compute $\min(nums), \max(nums)$, and $\sum nums$.
2. 🚫 **Trivial Check**: If $2 \cdot cost1 \le cost2$ or $N \le 2$, return $(N \cdot \max(nums) - \sum nums) \cdot cost1 \pmod{10^9 + 7}$.
3. 🎯 **Balance Target**:
   $$T_{bal} = \max\left(\max(nums), \left\lceil \frac{\sum nums - 2 \cdot \min(nums)}{N - 2} \right\rceil\right)$$
4. 🔄 **Search Window**: Iterate $T \in [\max(nums), \min(2 \cdot \max(nums), T_{bal} + 2)]$, evaluate cost in $\mathcal{O}(1)$, and return the minimum cost modulo $10^9 + 7$.

**📊 Complexity Analysis**

- ⏱️ **Time Complexity**: $\mathcal{O}(N)$ — One linear pass to compute sum and extremes, followed by at most 3 loop iterations for large $N$ ($\approx 2\text{ms}$).
- 💾 **Space Complexity**: $\mathcal{O}(1)$ — Constant extra space.

**⚖️ Comparison of Approaches**

| Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- |
| Ternary Search over Target | $\mathcal{O}(N \log(\max V))$ | $\mathcal{O}(1)$ | ❌ Fails (parity causes fluctuations) |
| **Bounded Target Search** | **$\mathcal{O}(N)$** | **$\mathcal{O}(1)$** | **✅ Accepted (~2ms, 100%)** |

**💻 Code**

**C++ (with fast I/O speed hack)**

**Python 3**

**Java**

**🛡️ Edge Cases & Pitfalls**

- ⚠️ **$N = 2$ Trap**: With 2 numbers, pair increments increase both numbers simultaneously without closing the difference. Operation 2 is completely useless.
- ⚠️ **Modulo Timing**: Take modulo only at the very end of computation; taking modulo inside the loop corrupts minimum comparisons!

**🌟 Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-equalize-array/solutions/8516928/)_

```java
import java.util.*;

public class Solution3139_MinimumCostToEqualizeArray {
    public int minCostToEqualizeArray(int[] nums, int cost1, int cost2) {
        int n = nums.length;
        if (n <= 1) return 0;

        int minVal = Integer.MAX_VALUE, maxVal = Integer.MIN_VALUE;
        long sumNums = 0;
        for (int x : nums) {
            minVal = Math.min(minVal, x);
            maxVal = Math.max(maxVal, x);
            sumNums += x;
        }

        long MOD = 1_000_000_007L;
        if (2L * cost1 <= cost2 || n <= 2) {
            long totalOps = (long) n * maxVal - sumNums;
            return (int) ((totalOps % MOD * cost1) % MOD);
        }

        long ans = Long.MAX_VALUE;
        long tBal = Math.max((long) maxVal, (sumNums - 2L * minVal + (n - 2) - 1) / (n - 2));
        long maxT = Math.min(2L * maxVal, tBal + 2L);

        for (long T = maxVal; T <= maxT; T++) {
            long S = (long) n * T - sumNums;
            long dMax = T - minVal;
            long sOther = S - dMax;
            long cost = (dMax > sOther)
                ? (sOther * cost2 + (dMax - sOther) * cost1)
                : ((S / 2) * cost2 + (S % 2) * cost1);
            ans = Math.min(ans, cost);
        }

        return (int) (ans % MOD);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3139_MinimumCostToEqualizeArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_3139_minimum_cost_to_equalize_array/java/Solution3139_MinimumCostToEqualizeArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
