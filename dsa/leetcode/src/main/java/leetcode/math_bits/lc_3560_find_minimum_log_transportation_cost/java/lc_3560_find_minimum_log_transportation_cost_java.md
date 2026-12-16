<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3560 — Find Minimum Log Transportation Cost

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3560** | 🟢 Easy | Math | [`Solution3560_FindMinimumLogTransportationCost_Approach1.java`](./Solution3560_FindMinimumLogTransportationCost_Approach1.java) · [`Solution3560_FindMinimumLogTransportationCost_Approach2.java`](./Solution3560_FindMinimumLogTransportationCost_Approach2.java) · [`Solution3560_FindMinimumLogTransportationCost_Approach3.java`](./Solution3560_FindMinimumLogTransportationCost_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-minimum-log-transportation-cost/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given integers `n`, `m`, and `k`.

There are two logs of lengths `n` and `m` units, which need to be transported in three trucks where each truck can carry one log with length **at most** `k` units.

You may cut the logs into smaller pieces, where the cost of cutting a log of length `x` into logs of length `len1` and `len2` is `cost = len1 * len2` such that `len1 + len2 = x`.

Return the **minimum total cost** to distribute the logs onto the trucks. If the logs don't need to be cut, the total cost is 0.

**Example 1:**

**Input:** n = 6, m = 5, k = 5

**Output:** 5

**Explanation:**

Cut the log with length 6 into logs with length 1 and 5, at a cost equal to `1 * 5 == 5`. Now the three logs of length 1, 5, and 5 can fit in one truck each.

**Example 2:**

**Input:** n = 4, m = 4, k = 6

**Output:** 0

**Explanation:**

The two logs can fit in the trucks already, hence we don't need to cut the logs.

**Constraints:**

  * `2 <= k <= 10^5`
  * `1 <= n, m <= 2 * k`
  * The input is generated such that it is always possible to transport the logs.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅Simple O(1) Solution | Explanation | Java | C++ | Python |✨ — [`Solution3560_FindMinimumLogTransportationCost_Approach1.java`](./Solution3560_FindMinimumLogTransportationCost_Approach1.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->

**Step 1: If any dimension is zero (invalid bar or cut), return 0 as no cost is incurred.**

---

**Step 2: Initialize `ans` to store the total cutting cost.**

---

**Step 3: If both `n` and `m` are less than or equal to `k`, the logs already fit — no cut needed.**

---

**Step 4: If only the first log `m` exceeds `k`, calculate the cost for cutting it.**

- Need `(m - k)` cut units to bring length to `k`.
- Each cut costs `k`.

---

**Step 5: If only the second log `n` exceeds `k`, calculate the cost for cutting it similarly.**

---

---

**Step 6: Return the total cost.**

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**Upvote Buddy If helps...**

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-log-transportation-cost/solutions/6778424/)_

```java
import java.util.*;

public class Solution3560_FindMinimumLogTransportationCost_Approach1 {
    public long minCuttingCost(int n, int m, int k) {

        long ans = 0;

        if (m<=k && n<=k) return 0;

        if (m>k && n<=k) {
            ans += (long)(m-k)*k;
        }
        if (n>k && m<=k) {
            ans += (long)(n-k)*k;
        }

        return ans;
    }
}
```

### 💡 Approach 2: 🔥 Blazing Fast O(1) Solution! | 💥 Minimum Log Cutting Cost for Truck Transport 🚚✂️ — [`Solution3560_FindMinimumLogTransportationCost_Approach2.java`](./Solution3560_FindMinimumLogTransportationCost_Approach2.java)

#### 📝 Explanation

**Intuition**

To load the logs into trucks, we must ensure no log piece is longer than k. If either `n` or `m` is already ≤ `k`, no cutting is needed.

If a log needs to be cut, we must find a way to cut it into parts of `size ≤ k`, and at the same time minimize the total cutting cost.

The cutting cost formula `len1 * len2` tells us that uneven cuts are more expensive. So ideally, we want cuts that are as equal as possible, and we must use at most 3 trucks in total between both logs.

**Approach**

1. Initialize total `cost` as `0`.

2. For each log (`n` and `m`):

    - If the **log** is `≤` **k**, no cutting is required.

    - If the log is divisible by k, then cut it evenly. Use
    `pow(k,(log_length / k))` as a proxy for cost (custom logic).

    - If it’s not divisible:

        - Let `rem = log_length % k` and `main_part = log_length - rem`

        - `Cost = rem * main_part` (cost of a single cut to remove the excess)

Add up the costs for both logs and return.

**Complexity**

- Time Complexity: 𝑂(1)
    - Only a few arithmetic and condition checks are performed.

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: 𝑂(1)
    - No extra memory is used.

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-log-transportation-cost/solutions/6778723/)_

```java
import java.util.*;

public class Solution3560_FindMinimumLogTransportationCost_Approach2 {
    public long minCuttingCost(int n, int m, int k) {
        long cost = 0;

        // Check if length `n` is greater than the cut size `k`
        if (n > k) {
            // If n is exactly divisible by k
            if (n % k == 0) {
                // Then we assume the cost is k raised to (n/k) times
                cost += (long) Math.pow(k, (n / k));
            } else {
                // Else, multiply the leftover part with the remaining part to estimate cost
                cost += (long)(n % k) * (n - (n % k));
            }
        }

        // Same logic for length `m` greater than cut size `k`
        if (m > k) {
            if (m % k == 0) {
                cost += (long) Math.pow(k, (m / k));
            } else {
                cost += (long)(m % k) * (m - (m % k));
            }
        }

        // Return the total calculated cost
        return cost;
    }
}
```

### 💡 Approach 3: Easy Solution 3 lines | Beats 100% — [`Solution3560_FindMinimumLogTransportationCost_Approach3.java`](./Solution3560_FindMinimumLogTransportationCost_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-log-transportation-cost/solutions/6778356/)_

```java
import java.util.*;

public class Solution3560_FindMinimumLogTransportationCost_Approach3 {
    public long minCuttingCost(int n, int m, int k){
        long a = n<=k ? 0 : (long) k*(n-k);
        long b = m<=k ? 0 : (long) k*(m-k);
        return a+b;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3560_FindMinimumLogTransportationCost_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3560_find_minimum_log_transportation_cost/java/Solution3560_FindMinimumLogTransportationCost_Approach1Test.java)
- [`Solution3560_FindMinimumLogTransportationCost_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3560_find_minimum_log_transportation_cost/java/Solution3560_FindMinimumLogTransportationCost_Approach2Test.java)
- [`Solution3560_FindMinimumLogTransportationCost_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3560_find_minimum_log_transportation_cost/java/Solution3560_FindMinimumLogTransportationCost_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
