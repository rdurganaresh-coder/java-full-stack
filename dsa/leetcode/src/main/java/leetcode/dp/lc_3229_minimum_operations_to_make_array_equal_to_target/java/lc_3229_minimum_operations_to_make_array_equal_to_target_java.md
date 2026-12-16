<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3229 — Minimum Operations to Make Array Equal to Target

### *Dynamic Programming · Array, Dynamic Programming, Stack, Greedy, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3229** | 🔴 Hard | Array, Dynamic Programming, Stack, Greedy, Monotonic Stack | [`Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach1.java`](./Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach1.java) · [`Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach2.java`](./Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-array-equal-to-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integer arrays `nums` and `target`, of the same length.

In a single operation, you can select any subarray of `nums` and increment each element within that subarray by 1 or decrement each element within that subarray by 1.

Return the **minimum** number of operations required to make `nums` equal to the array `target`.

**Example 1:**

**Input:** nums = [3,5,1,2], target = [4,6,2,4]

**Output:** 2

**Explanation:**

We will perform the following operations to make `nums` equal to `target`:  
\- Increment `nums[0..3]` by 1, `nums = [4,6,2,3]`.  
\- Increment `nums[3..3]` by 1, `nums = [4,6,2,4]`.

**Example 2:**

**Input:** nums = [1,3,2], target = [2,1,4]

**Output:** 5

**Explanation:**

We will perform the following operations to make `nums` equal to `target`:  
\- Increment `nums[0..0]` by 1, `nums = [2,3,2]`.  
\- Decrement `nums[1..1]` by 1, `nums = [2,2,2]`.  
\- Decrement `nums[1..1]` by 1, `nums = [2,1,2]`.  
\- Increment `nums[2..2]` by 1, `nums = [2,1,3]`.  
\- Increment `nums[2..2]` by 1, `nums = [2,1,4]`.

**Constraints:**

  * `1 <= nums.length == target.length <= 10^5`
  * `1 <= nums[i], target[i] <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: O(n) - keep track of how many increments & decrements are done till now — [`Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach1.java`](./Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach1.java)

#### 📝 Explanation

**Intuition**

Start from left or right, loop through array and keep track of possible increments & decrements we can do till current point

**Approach**

- We start from left, and do required incr/decr needed for first number.
- From here on, for each number, if it needs more increment than what we already have, then increase the steps, and also update count of how many extra increments we have done.
- Similarly keep track of decrements.
- If we are changing `incr` then `decr` has to become `0`, and vice versa
- If we encounter an index which has same value in `nums` and `target`, then both `incr` then `decr` become `0` because there is no change
- At the end you will have answer

**Complexity**

- Time complexity: O(n)
- Space complexity: O(1)

**Similar Question**

[1526. Minimum Number of Increments on Subarrays to Form a Target Array](https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array)

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-equal-to-target/solutions/5508919/)_

```java
import java.util.*;

public class Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach1 {
    public long minimumOperations(int[] nums, int[] target) {
        var n = nums.length;
        long incr = 0, decr = 0, ops = 0;

        for (var i = 0; i < n; i++) {
            var diff = target[i] - nums[i];

            if (diff > 0) {
                if (incr < diff)
                    ops += diff - incr;
                incr = diff;
                decr = 0;
            } else if (diff < 0) {
                if (diff < decr)
                    ops += decr - diff;
                decr = diff;
                incr = 0;
            } else {
                incr = decr = 0;
            }
        }

        return ops;
    }
}
```

### 💡 Approach 2: B K's Solution (Easy Solution) — [`Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach2.java`](./Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem aims to find the minimum number of operations required to transform the array nums into target.
Each operation can adjust a continuous subarray of nums by adding or subtracting 1.

The key intuition is to track how much difference each position has (diff[i] = nums[i] - target[i]) and count how many times the "difference" increases or decreases as we move along the array.
Essentially, when the required difference increases, a new operation starts; when it decreases, an operation ends.

**Approach**

1. Compute the difference array:
    * Create an array diff such that diff[i] = nums[i] - target[i].
    * This represents how much nums[i] needs to change to match target[i].

2. Track incremental changes:
    * Use a variable pre to store the previous difference (diff[i-1]).
    * If diff[i] is greater than pre, it means you need to start extra operations to increase nums values — add (diff[i] - pre) to the answer.
    * If it’s smaller, the reduction will be handled naturally in subsequent steps.

3. Handle leftover difference:
    * After processing all elements, if the last value pre is positive (meaning we increased more than needed), subtract it (ans += MAX(-pre, 0)).

4. Return the total count (ans).

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-equal-to-target/solutions/7312875/)_

```java
import java.util.*;

public class Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach2 {
    public long minimumOperations(int[] nums, int[] target) {
        int[] diff = new int[nums.length];
        for(int i = 0; i < nums.length; i++) {
            diff[i] = nums[i] - target[i]; 
        }
        long ans = 0, pre = 0;
        for(int i = 0; i < nums.length; i++) {
            ans += Math.max(diff[i] - pre, 0);
            pre = diff[i];
        }
        ans += Math.max(-pre, 0);
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3229_minimum_operations_to_make_array_equal_to_target/java/Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach1Test.java)
- [`Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3229_minimum_operations_to_make_array_equal_to_target/java/Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
