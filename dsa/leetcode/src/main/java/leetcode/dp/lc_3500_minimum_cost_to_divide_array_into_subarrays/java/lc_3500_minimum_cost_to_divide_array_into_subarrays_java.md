<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3500 — Minimum Cost to Divide Array Into Subarrays

### *Dynamic Programming · Array, Dynamic Programming, Prefix Sum, Li Chao Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3500** | 🔴 Hard | Array, Dynamic Programming, Prefix Sum, Li Chao Tree | [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1.java`](./Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1.java) · [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2.java`](./Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2.java) · [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3.java`](./Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays, `nums` and `cost`, of the same size, and an integer `k`.

You can divide `nums` into subarrays. The cost of the `i^th` subarray consisting of elements `nums[l..r]` is:

  * `(nums[0] + nums[1] + ... + nums[r] + k * i) * (cost[l] + cost[l + 1] + ... + cost[r])`.



**Note** that `i` represents the order of the subarray: 1 for the first subarray, 2 for the second, and so on.

Return the **minimum** total cost possible from any valid division.

**Example 1:**

**Input:** nums = [3,1,4], cost = [4,6,6], k = 1

**Output:** 110

**Explanation:**

The minimum total cost possible can be achieved by dividing `nums` into subarrays `[3, 1]` and `[4]`. 

  * The cost of the first subarray `[3,1]` is `(3 + 1 + 1 * 1) * (4 + 6) = 50`.
  * The cost of the second subarray `[4]` is `(3 + 1 + 4 + 1 * 2) * 6 = 60`.



**Example 2:**

**Input:** nums = [4,8,5,1,14,2,2,12,1], cost = [7,2,8,4,2,2,1,1,2], k = 7

**Output:** 985

**Explanation:**

The minimum total cost possible can be achieved by dividing `nums` into subarrays `[4, 8, 5, 1]`, `[14, 2, 2]`, and `[12, 1]`. 

  * The cost of the first subarray `[4, 8, 5, 1]` is `(4 + 8 + 5 + 1 + 7 * 1) * (7 + 2 + 8 + 4) = 525`.
  * The cost of the second subarray `[14, 2, 2]` is `(4 + 8 + 5 + 1 + 14 + 2 + 2 + 7 * 2) * (2 + 2 + 1) = 250`.
  * The cost of the third subarray `[12, 1]` is `(4 + 8 + 5 + 1 + 14 + 2 + 2 + 12 + 1 + 7 * 3) * (1 + 2) = 210`.



**Constraints:**

  * `1 <= nums.length <= 1000`
  * `cost.length == nums.length`
  * `1 <= nums[i], cost[i] <= 1000`
  * `1 <= k <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1.java`](./Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1.java)

```java
import java.util.*;

public class Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1 {

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] s = new long[n + 1];
        long[] c = new long[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] f = new long[n + 1];
        Arrays.fill(f, Long.MAX_VALUE);
        f[0] = 0;
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < i; ++j) {
                long val =
                    f[j] + s[i] * (c[i] - c[j]) + (long) k * (c[n] - c[j]);
                f[i] = Math.min(f[i], val);
            }
        }
        return f[n];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2.java`](./Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2.java)

```java
import java.util.*;

public class Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2 {

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] s = new long[n + 1];
        long[] c = new long[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] f = new long[n + 1];
        int[] q = new int[n + 1];
        int head = 0,
            tail = 0;
        q[tail++] = 0;

        for (int i = 1; i <= n; ++i) {
            long slope = s[i] + k;
            while (tail - head >= 2) {
                int a = q[head],
                    b = q[head + 1];
                if (f[b] - f[a] <= slope * (c[b] - c[a])) {
                    ++head;
                } else {
                    break;
                }
            }

            int j = q[head];
            f[i] = f[j] + s[i] * (c[i] - c[j]) + (long) k * (c[n] - c[j]);

            while (tail - head >= 2) {
                int a = q[tail - 2],
                    b = q[tail - 1];
                if (
                    (f[b] - f[a]) * (c[i] - c[b]) >=
                    (f[i] - f[b]) * (c[b] - c[a])
                ) {
                    --tail;
                } else {
                    break;
                }
            }
            q[tail++] = i;
        }
        return f[n];
    }
}
```

### 💡 Approach 3: Trick is, see from how many elems of cost arr, a ele of nums is multiplied || 2D dP | Explained well — [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3.java`](./Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3.java)

#### 📝 Explanation

**Approach and logic**

lets take this example
 nums = [4,8,5,1,14,2,2,12,1], cost = [7,2,8,4,2,2,1,1,2], k = 7

here is how leetcode provided us explanation:
The minimum total cost possible can be achieved by dividing nums into subarrays [4, 8, 5, 1], [14, 2, 2], and [12, 1].
The cost of the first subarray [4, 8, 5, 1] is (4 + 8 + 5 + 1 + 7 * 1) * (7 + 2 + 8 + 4) = 525.
The cost of the second subarray [14, 2, 2] is (4 + 8 + 5 + 1 + 14 + 2 + 2 + 7 * 2) * (2 + 2 + 1) = 250.
The cost of the third subarray [12, 1] is (4 + 8 + 5 + 1 + 14 + 2 + 2 + 12 + 1 + 7 * 3) * (1 + 2) = 210.

 - Now key points here to observe
 The cost of the first subarray [4, 8, 5, 1] is given in form (4 + 8 + 5 + 1 + 7 * 1) * (7 + 2 + 8 + 4) = 525.

 Ok now lets divide it into simple maths, here i am taking ex of 0th index element of nums as for explaining things better

 (4 * 7) + (4 * 2) + (4 * 8) + (4 * 4) + ... it occurs when we took The cost of the first subarray [4, 8, 5, 1] this first segment into consideration

 now when we took The cost of the second subarray [14, 2, 2] this segment into consideration then,

 again 0th index ele is multiplied with cost array ele and summed later on..

 (4 * 2) + (4 * 2) + (4 * 1) +.... for second subarray

 hence 0th index ele is multiplied with cost array ele and summed,  till now after combining

(4 * 7) + (4 * 2) + (4 * 8) + (4 * 4) + (4 * 2) + (4 * 2) + (4 * 1) +.....

 now when we took The cost of the third subarray [12, 1] this segment into consideration then,

 again 0th index ele is multiplied with cost array ele and summed later on..

(4 * 1) + (4 * 2)

hence 0th index ele is multiplied with cost array ele and summed,  till now after combining

(4 * 7) + (4 * 2) + (4 * 8) + (4 * 4) + (4 * 2) + (4 * 2) + (4 * 1) + (4 * 1) + (4 * 2)

we can take 4 as common then
4 * (7 + 2 + 8 + 4 + 2 + 2 + 1 + 1 + 2) // this is suffix sum of cost array

hence in this way every ele in nums array is multiplied and summed with some suffix of cost array

go through for else element of nums array in the same way and draw pattern from that

Now the last ques could be arrising k*i remains

again go throgh leetcode explanation of 2nd test case

The cost of the first subarray [4, 8, 5, 1] is (4 + 8 + 5 + 1 + 7 * 1) * (7 + 2 + 8 + 4) = 525.
The cost of the second subarray [14, 2, 2] is (4 + 8 + 5 + 1 + 14 + 2 + 2 + 7 * 2) * (2 + 2 + 1) = 250.
The cost of the third subarray [12, 1] is (4 + 8 + 5 + 1 + 14 + 2 + 2 + 12 + 1 + 7 * 3) * (1 + 2) = 210.

now tell me can't we write (btw here k = 7(given in ques))
7 * 1 = 7
7 * 2 = (7 + 7)
7 * 3 = (7 + 7 + 7)
and so on..

so can we frame above explantion by replacing 7 * i ~ 7 + 7 + 7+ ....

The cost of the first subarray [4, 8, 5, 1] is (4 + 8 + 5 + 1 + 7 ) * (7 + 2 + 8 + 4) = 525.
The cost of the second subarray [14, 2, 2] is (4 + 8 + 5 + 1 + 14 + 2 + 2 + (7 + 7)) * (2 + 2 + 1) = 250.
The cost of the third subarray [12, 1] is (4 + 8 + 5 + 1 + 14 + 2 + 2 + 12 + 1 + (7 + 7 + 7)) * (1 + 2) = 210.

now you can see here clearly how 7(k) is being multiplied and summed with how much suffix of cost array

---

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n^2)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n^2)$$

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/solutions/6593317/)_

```java
import java.util.*;

public class Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3 {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n];
        long[] prefixCosts = new long[n];
        prefixNums[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixNums[i] = prefixNums[i - 1] + nums[i];
        }

        prefixCosts[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefixCosts[i] = prefixCosts[i - 1] + cost[i];
        }

        Long[][] dp = new Long[n][n];
        long ans = solve(0, 0, k, prefixNums, prefixCosts, dp);
        return ans;
    }

    public long solve(int start, int end, int k, long[] prefixNums, long[] prefixCosts, Long[][] dp) {
        int n = prefixNums.length;
        if (end == n) {
            if (start == n) return 0;
            return Long.MAX_VALUE;
        }
        
        if (dp[start][end] != null) return dp[start][end];

        long currentNumsSum = prefixNums[end], currentCostSum = prefixCosts[n - 1];

        if (start != 0){
            currentNumsSum = prefixNums[end] - prefixNums[start - 1];
            currentCostSum = prefixCosts[n - 1] - prefixCosts[start - 1];
        }

        long currentSubarrayCost = (currentNumsSum + k) * currentCostSum;

        long costIfCutHere = currentSubarrayCost + solve(end + 1, end + 1, k, prefixNums, prefixCosts, dp);
        long costIfExtend = solve(start, end + 1, k, prefixNums, prefixCosts, dp);

        return dp[start][end] = Math.min(costIfCutHere, costIfExtend);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3500_minimum_cost_to_divide_array_into_subarrays/java/Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1Test.java)
- [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3500_minimum_cost_to_divide_array_into_subarrays/java/Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2Test.java)
- [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3500_minimum_cost_to_divide_array_into_subarrays/java/Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
