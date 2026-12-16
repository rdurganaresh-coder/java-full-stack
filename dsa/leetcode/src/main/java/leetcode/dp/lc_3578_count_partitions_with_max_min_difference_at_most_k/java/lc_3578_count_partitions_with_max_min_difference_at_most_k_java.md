<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3578 — Count Partitions With Max-Min Difference at Most K

### *Dynamic Programming · Array, Dynamic Programming, Queue, Sliding Window, Prefix Sum, Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3578** | 🟡 Medium | Array, Dynamic Programming, Queue, Sliding Window, Prefix Sum, Monotonic Queue | [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1.java`](./Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1.java) · [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2.java`](./Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2.java) · [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3.java`](./Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-partitions-with-max-min-difference-at-most-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. Your task is to partition `nums` into one or more **non-empty** contiguous segments such that in each segment, the difference between its **maximum** and **minimum** elements is **at most** `k`.

Return the total number of ways to partition `nums` under this condition.

Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [9,4,1,3,7], k = 4

**Output:** 6

**Explanation:**

There are 6 valid partitions where the difference between the maximum and minimum elements in each segment is at most `k = 4`:

  * `[[9], [4], [1], [3], [7]]`
  * `[[9], [4], [1], [3, 7]]`
  * `[[9], [4], [1, 3], [7]]`
  * `[[9], [4, 1], [3], [7]]`
  * `[[9], [4, 1], [3, 7]]`
  * `[[9], [4, 1, 3], [7]]`



**Example 2:**

**Input:** nums = [3,3,4], k = 0

**Output:** 2

**Explanation:**

There are 2 valid partitions that satisfy the given conditions:

  * `[[3], [3], [4]]`
  * `[[3, 3], [4]]`



**Constraints:**

  * `2 <= nums.length <= 5 * 10^4`
  * `1 <= nums[i] <= 10^9`
  * `0 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1.java`](./Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1.java)

```java
import java.util.*;

public class Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1 {

    public int countPartitions(int[] nums, int k) {
        int n = nums.length;
        long mod = (long) 1e9 + 7;
        long[] dp = new long[n + 1];
        long[] prefix = new long[n + 1];
        TreeMap<Integer, Integer> cnt = new TreeMap<>();

        dp[0] = 1;
        prefix[0] = 1;
        for (int i = 0, j = 0; i < n; i++) {
            cnt.put(nums[i], cnt.getOrDefault(nums[i], 0) + 1);
            // adjust window
            while (j <= i && cnt.lastKey() - cnt.firstKey() > k) {
                cnt.put(nums[j], cnt.get(nums[j]) - 1);
                if (cnt.get(nums[j]) == 0) {
                    cnt.remove(nums[j]);
                }
                j++;
            }

            dp[i + 1] = (prefix[i] - (j > 0 ? prefix[j - 1] : 0) + mod) % mod;
            prefix[i + 1] = (prefix[i] + dp[i + 1]) % mod;
        }

        return (int) dp[n];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2.java`](./Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2.java)

```java
import java.util.*;

public class Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2 {

    public int countPartitions(int[] nums, int k) {
        int n = nums.length;
        long mod = (long) 1e9 + 7;
        long[] dp = new long[n + 1];
        long[] prefix = new long[n + 1];
        Deque<Integer> minQ = new LinkedList<>();
        Deque<Integer> maxQ = new LinkedList<>();

        dp[0] = 1;
        prefix[0] = 1;
        for (int i = 0, j = 0; i < n; i++) {
            // maintain the maximum value queue
            while (!maxQ.isEmpty() && nums[maxQ.peekLast()] <= nums[i]) {
                maxQ.pollLast();
            }
            maxQ.offerLast(i);
            // maintain the minimum value queue
            while (!minQ.isEmpty() && nums[minQ.peekLast()] >= nums[i]) {
                minQ.pollLast();
            }
            minQ.offerLast(i);
            // adjust window
            while (
                !maxQ.isEmpty() &&
                !minQ.isEmpty() &&
                nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] > k
            ) {
                if (maxQ.peekFirst() == j) {
                    maxQ.pollFirst();
                }
                if (minQ.peekFirst() == j) {
                    minQ.pollFirst();
                }
                j++;
            }

            dp[i + 1] = (prefix[i] - (j > 0 ? prefix[j - 1] : 0) + mod) % mod;
            prefix[i + 1] = (prefix[i] + dp[i + 1]) % mod;
        }

        return (int) dp[n];
    }
}
```

### 💡 Approach 3: [Java/C++/Python] Mono Deque + DP — [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3.java`](./Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

subarray min and max => deque

**🔧 Mono Queues**

Two Monotonic Queues minq and maxq
maintain min/max in a sliding window `[i..j]`,
ensure `max - min ≤ k`.

**🔧 DP**

We use `dp[i]` to count the number of ways to partition the first `i` elements.

At each index `j`, we find the earliest `i` such that `A[i..j]` has `max - min ≤ k`.
All valid partitions ending at `j` can be formed by adding `A[i..j]` to partitions ending before `i`.

We use `acc` to get the total `dp[i..j]` range in `O(1)`, and two deques to maintain the min and max in the sliding window.

Finally, `dp[n]` gives the total number of valid partitions.

**⏱️ Complexity**

Time `O(n)`
Space `O(n)`

Each index enters and leaves the queues at most once.
Prefix sums allow constant-time range sum queries.
<br>

**More Good Stack Problems**

Here are some problems that impressed me.
Good luck and have fun.

- [3542. Minimum Operations to Convert All Elements to Zero](https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/solutions/6731340/javacpython-short-stack-on-by-lee215-zbra/)
- [3420. Count Non-Decreasing Subarrays After K Operations](https://leetcode.com/problems/count-non-decreasing-subarrays-after-k-operations/solutions/6267498/java-c-python-mono-decreasing-deque-o-n/)
- [2866. Beautiful Towers II](https://leetcode.com/problems/beautiful-towers-ii/discuss/4082819/JavaC%2B%2BPython-Stack-O(n))
- [2735. Collecting Chocolates](https://leetcode.com/problems/collecting-chocolates/discuss/3651340/JavaC%2B%2BPython-Stack-and-Calculous-O(n))
- [2594. Minimum Time to Repair Cars](https://leetcode.com/problems/minimum-time-to-repair-cars/discuss/3312003/JavaC%2B%2BPython-Binary-Search)
- [2454. Next Greater Element IV](https://leetcode.com/problems/next-greater-element-iv/discuss/2756668/JavaC%2B%2BPython-One-Pass-Stack-Solution)
- [2398. Maximum Number of Robots Within Budget](https://leetcode.com/problems/maximum-number-of-robots-within-budget/discuss/2524838/Python-Sliding-Window-O(n))
- [2289. Steps to Make Array Non-decreasing](https://leetcode.com/problems/steps-to-make-array-non-decreasing/discuss/2085864/)
- [2281. Sum of Total Strength of Wizards](https://leetcode.com/problems/sum-of-total-strength-of-wizards/discuss/2061985/python-solution-on/1405190)
- [1776. Car Fleet II](https://leetcode.com/problems/car-fleet-ii/discuss/1085987/javacpython-on-stack-solution/)
- [1673. Find the Most Competitive Subsequence](https://leetcode.com/problems/find-the-most-competitive-subsequence/discuss/952786/javacpython-one-pass-stack-solution/776191 )
- [1671. Minimum Number of Removals to Make Mountain Array](https://leetcode.com/problems/minimum-number-of-removals-to-make-mountain-array/discuss/952136/Python-LIS-O(nlogn))
- [1475. Final Prices With a Special Discount in a Shop](https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/discuss/685390/javacpython-stack-one-pass/809992)
- [1425. Constrained Subsequence Sum](https://leetcode.com/problems/constrained-subsequence-sum/discuss/597751/JavaC++Python-O(N)-Decreasing-Deque)
- [1130. Minimum Cost Tree From Leaf Values](https://leetcode.com/problems/minimum-cost-tree-from-leaf-values/discuss/339959/One-Pass-O(N)-Time-and-Space)
- [907. Sum of Subarray Minimums](https://leetcode.com/problems/sum-of-subarray-minimums/discuss/170750/C++JavaPython-Stack-Solution)
- [901. Online Stock Span](https://leetcode.com/problems/online-stock-span/discuss/168311/C++JavaPython-O(1))
- [856. Score of Parentheses](https://leetcode.com/problems/score-of-parentheses/discuss/141777/C++JavaPython-O(1)-Space)
- [503. Next Greater Element II](https://leetcode.com/problems/next-greater-element-ii/discuss/98270/JavaC++Python-Loop-Twice)
- 496. Next Greater Element I
- 84. Largest Rectangle in Histogram
- 42. Trapping Rain Water
<br>

**Mono Stack/Deque Problem**

- [3578. Count Partitions With Max-Min Difference at Most K](https://leetcode.com/problems/count-partitions-with-max-min-difference-at-most-k/solutions/6821862/)javacpython-mono-deque-dp-by-lee215-mszo/
- [3542. Minimum Operations to Convert All Elements to Zero](https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/solutions/6731340/javacpython-short-stack-on-by-lee215-zbra/)
- [3420. Count Non-Decreasing Subarrays After K Operations](https://leetcode.com/problems/count-non-decreasing-subarrays-after-k-operations/solutions/6267498/java-c-python-mono-decreasing-deque-o-n/)
- [2866. Beautiful Towers II](https://leetcode.com/problems/beautiful-towers-ii/discuss/4082819/JavaC%2B%2BPython-Stack-O(n))
- [2454. Next Greater Element IV](https://leetcode.com/problems/next-greater-element-iv/discuss/2756668/JavaC%2B%2BPython-One-Pass-Stack-Solution)
- [2398. Maximum Number of Robots Within Budget](https://leetcode.com/problems/maximum-number-of-robots-within-budget/discuss/2524838/Python-Sliding-Window-O(n))

_Explanation source: [original post](https://leetcode.com/problems/count-partitions-with-max-min-difference-at-most-k/solutions/6821862/)_

```java
import java.util.*;

public class Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3 {
    public int countPartitions(int[] A, int k) {
            int n = A.length, mod = 1_000_000_007, acc = 1;
            int[] dp = new int[n + 1];
            dp[0] = 1;
    
            Deque<Integer> minq = new ArrayDeque<>();
            Deque<Integer> maxq = new ArrayDeque<>();
            for (int i = 0, j = 0; j < n; ++j) {
                while (!maxq.isEmpty() && A[j] > A[maxq.peekLast()])
                    maxq.pollLast();
                maxq.addLast(j);
    
                while (!minq.isEmpty() && A[j] < A[minq.peekLast()])
                    minq.pollLast();
                minq.addLast(j);
    
                while (A[maxq.peekFirst()] - A[minq.peekFirst()] > k) {
                    acc = (acc - dp[i++] + mod) % mod;
                    if (minq.peekFirst() < i)
                        minq.pollFirst();
                    if (maxq.peekFirst() < i)
                        maxq.pollFirst();
                }
    
                dp[j + 1] = acc;
                acc = (acc + dp[j + 1]) % mod;
            }
    
            return dp[n];
        }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3578_count_partitions_with_max_min_difference_at_most_k/java/Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1Test.java)
- [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3578_count_partitions_with_max_min_difference_at_most_k/java/Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2Test.java)
- [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3578_count_partitions_with_max_min_difference_at_most_k/java/Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
