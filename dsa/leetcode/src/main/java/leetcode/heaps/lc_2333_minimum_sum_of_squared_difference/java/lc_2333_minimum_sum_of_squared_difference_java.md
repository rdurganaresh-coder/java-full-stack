<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2333 — Minimum Sum of Squared Difference

### *Heaps & Priority Queues · Array, Binary Search, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2333** | 🟡 Medium | Array, Binary Search, Greedy, Sorting, Heap (Priority Queue) | [`Solution2333_MinimumSumOfSquaredDifference_Approach1.java`](./Solution2333_MinimumSumOfSquaredDifference_Approach1.java) · [`Solution2333_MinimumSumOfSquaredDifference_Approach2.java`](./Solution2333_MinimumSumOfSquaredDifference_Approach2.java) · [`Solution2333_MinimumSumOfSquaredDifference_Approach3.java`](./Solution2333_MinimumSumOfSquaredDifference_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-sum-of-squared-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive **0-indexed** integer arrays `nums1` and `nums2`, both of length `n`.

The **sum of squared difference** of arrays `nums1` and `nums2` is defined as the **sum** of `(nums1[i] - nums2[i])^2` for each `0 <= i < n`.

You are also given two non-negative integers `k1` and `k2`. You can modify any of the elements of `nums1` by `+1` or `-1` at most `k1` times. Similarly, you can modify any of the elements of `nums2` by `+1` or `-1` at most `k2` times.

Return _the minimum**sum of squared difference** after modifying array _`nums1` _at most_`k1` _times and modifying array_`nums2` _at most_`k2` _times_.

**Note** : You are allowed to modify the array elements to become **negative** integers.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,3,4], nums2 = [2,10,20,19], k1 = 0, k2 = 0
    **Output:** 579
    **Explanation:** The elements in nums1 and nums2 cannot be modified because k1 = 0 and k2 = 0. 
    The sum of square difference will be: (1 - 2)^2 + (2 - 10)^2 + (3 - 20)^2 + (4 - 19)^2 = 579.
    

**Example 2:**
    
    
    **Input:** nums1 = [1,4,10,12], nums2 = [5,8,6,9], k1 = 1, k2 = 1
    **Output:** 43
    **Explanation:** One way to obtain the minimum sum of square difference is: 
    - Increase nums1[0] once.
    - Increase nums2[2] once.
    The minimum of the sum of square difference will be: 
    (2 - 5)^2 + (4 - 8)^2 + (10 - 7)^2 + (12 - 9)^2 = 43.
    Note that, there are other ways to obtain the minimum of the sum of square difference, but there is no way to obtain a sum smaller than 43.

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `1 <= n <= 10^5`
  * `0 <= nums1[i], nums2[i] <= 10^5`
  * `0 <= k1, k2 <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2333_MinimumSumOfSquaredDifference_Approach1.java`](./Solution2333_MinimumSumOfSquaredDifference_Approach1.java)

```java
import java.util.*;

public class Solution2333_MinimumSumOfSquaredDifference_Approach1 {

    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        long k = (long) k1 + k2;
        int n = nums1.length;

        long sum = 0;
        for (int i = 0; i < n; i++) {
            nums1[i] = Math.abs(nums1[i] - nums2[i]);
            sum += nums1[i];
        }
        if (sum <= k) {
            return 0;
        }

        Arrays.sort(nums1);
        int[] d = new int[n + 1];
        for (int i = 0; i < n; i++) {
            d[i] = nums1[n - 1 - i];
        }

        for (int i = 1; i <= n; i++) {
            long cost = (long) (d[i - 1] - d[i]) * i;
            if (cost > k) {
                long q = k / i,
                    r = k % i,
                    hi = d[i - 1] - q;
                long ans = hi * hi * (i - r) + (hi - 1) * (hi - 1) * r;
                for (int j = i; j < n; j++) {
                    ans += (long) d[j] * d[j];
                }
                return ans;
            }
            k -= cost;
        }
        return 0;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2333_MinimumSumOfSquaredDifference_Approach2.java`](./Solution2333_MinimumSumOfSquaredDifference_Approach2.java)

```java
import java.util.*;

public class Solution2333_MinimumSumOfSquaredDifference_Approach2 {

    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n = nums1.length;
        int k = k1 + k2;
        int maxDif = 0;
        for (int i = 0; i < n; i++) {
            nums1[i] = Math.abs(nums1[i] - nums2[i]);
            maxDif = Math.max(maxDif, nums1[i]);
        }

        int l = 0,
            r = maxDif,
            res = 0;
        while (l <= r) {
            int mid = (l + r) >>> 1;
            long sum = 0;
            for (int num : nums1) {
                sum += num > mid ? num - mid : 0;
            }
            if (sum <= k) {
                r = mid - 1;
                res = mid;
            } else {
                l = mid + 1;
            }
        }

        for (int num : nums1) {
            if (num > res) {
                k -= num - res;
            }
        }

        Arrays.sort(nums1);
        long ans = 0;
        for (int i = n - 1; i >= 0; i--) {
            long diff = Math.min(nums1[i], res);
            if (k > 0 && diff > 0) {
                diff--;
                k--;
            }
            ans += diff * diff;
        }
        return ans;
    }
}
```

### 💡 Approach 3: 16ms | Beats 59.22% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2333_MinimumSumOfSquaredDifference_Approach3.java`](./Solution2333_MinimumSumOfSquaredDifference_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Create a difference array `d` using `abs(nums1[i] - nums2[i])`.
2. Combine `k1` and `k2` into one budget `k`. If the sum of all differences is at most `k`, return `0`.
3. Use binary search to find the smallest possible maximum difference. For each `mid`, calculate the operations needed to make every difference at most `mid`.
   - If the required operations are at most `k`, search for a smaller maximum.
   - Otherwise, search for a larger maximum.
4. Reduce every difference above the minimum maximum to that value and update the remaining budget.
5. Use the leftover operations to decrease the remaining maximum values by `1`.
6. Calculate and return the sum of squares of all final differences.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-sum-of-squared-difference/solutions/8565031/)_

```java
import java.util.*;

public class Solution2333_MinimumSumOfSquaredDifference_Approach3 {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n = nums1.length;
        int[] d = new int[n];
        long total = 0;
        int mx = 0;
        for (int i = 0; i < n; ++i) {
            d[i] = Math.abs(nums1[i] - nums2[i]);
            total += d[i];
            mx = Math.max(mx, d[i]);
        }
        long k = (long)k1 + k2;
        if (total <= k) return 0;
        int left = 0, right = mx;
        while (left < right) {
            int mid = left + (right - left) / 2;
            long need = 0;
            for (int v : d) need += Math.max(0, v - mid);
            if (need <= k) right = mid;
            else left = mid + 1;
        }
        for (int i = 0; i < n; ++i) {
            k -= Math.max(0, d[i] - left);
            d[i] = Math.min(d[i], left);
        }
        for (int i = 0; i < n && k > 0; ++i) {
            if (d[i] == left) {
                --d[i];
                --k;
            }
        }
        long ans = 0;
        for (int v : d) ans += (long)v * v;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2333_MinimumSumOfSquaredDifference_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2333_minimum_sum_of_squared_difference/java/Solution2333_MinimumSumOfSquaredDifference_Approach1Test.java)
- [`Solution2333_MinimumSumOfSquaredDifference_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2333_minimum_sum_of_squared_difference/java/Solution2333_MinimumSumOfSquaredDifference_Approach2Test.java)
- [`Solution2333_MinimumSumOfSquaredDifference_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2333_minimum_sum_of_squared_difference/java/Solution2333_MinimumSumOfSquaredDifference_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
