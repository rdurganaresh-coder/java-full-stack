<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2256 — Minimum Average Difference

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2256** | 🟡 Medium | Array, Prefix Sum | [`Solution2256_MinimumAverageDifference_Approach1.java`](./Solution2256_MinimumAverageDifference_Approach1.java) · [`Solution2256_MinimumAverageDifference_Approach2.java`](./Solution2256_MinimumAverageDifference_Approach2.java) · [`Solution2256_MinimumAverageDifference_Approach3.java`](./Solution2256_MinimumAverageDifference_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-average-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of length `n`.

The **average difference** of the index `i` is the **absolute** **difference** between the average of the **first** `i + 1` elements of `nums` and the average of the **last** `n - i - 1` elements. Both averages should be **rounded down** to the nearest integer.

Return _the index with the**minimum average difference**_. If there are multiple such indices, return the **smallest** one.

**Note:**

  * The **absolute difference** of two numbers is the absolute value of their difference.
  * The **average** of `n` elements is the **sum** of the `n` elements divided (**integer division**) by `n`.
  * The average of `0` elements is considered to be `0`.



**Example 1:**
    
    
    **Input:** nums = [2,5,3,9,5,3]
    **Output:** 3
    **Explanation:**
    - The average difference of index 0 is: |2 / 1 - (5 + 3 + 9 + 5 + 3) / 5| = |2 / 1 - 25 / 5| = |2 - 5| = 3.
    - The average difference of index 1 is: |(2 + 5) / 2 - (3 + 9 + 5 + 3) / 4| = |7 / 2 - 20 / 4| = |3 - 5| = 2.
    - The average difference of index 2 is: |(2 + 5 + 3) / 3 - (9 + 5 + 3) / 3| = |10 / 3 - 17 / 3| = |3 - 5| = 2.
    - The average difference of index 3 is: |(2 + 5 + 3 + 9) / 4 - (5 + 3) / 2| = |19 / 4 - 8 / 2| = |4 - 4| = 0.
    - The average difference of index 4 is: |(2 + 5 + 3 + 9 + 5) / 5 - 3 / 1| = |24 / 5 - 3 / 1| = |4 - 3| = 1.
    - The average difference of index 5 is: |(2 + 5 + 3 + 9 + 5 + 3) / 6 - 0| = |27 / 6 - 0| = |4 - 0| = 4.
    The average difference of index 3 is the minimum average difference so return 3.
    

**Example 2:**
    
    
    **Input:** nums = [0]
    **Output:** 0
    **Explanation:**
    The only index is 0 so return 0.
    The average difference of index 0 is: |0 / 1 - 0| = |0 - 0| = 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: ⚖️ Sliding Balance: Easy Explanation 📷 | Prefix Suffix — [`Solution2256_MinimumAverageDifference_Approach1.java`](./Solution2256_MinimumAverageDifference_Approach1.java)

#### 📝 Explanation

**Why recompute range totals when the pivot slides?** — Each index $i$ partitions elements into a prefix of size $i + 1$ and a suffix of size $n - 1 - i$. Instead of recalculating sums repeatedly, tracking the global sum lets elements migrate from suffix to prefix in $O(1)$ time.

**How do running sums yield each average difference?**

Initialize `right_sum` to the total sum and `left_sum` to $0$. As index $i$ advances, add `nums[i]` to `left_sum` and subtract it from `right_sum`:

$$\text{diff} = \left| \lfloor \text{left\_sum} / (i + 1) \rfloor - \begin{cases} \lfloor \text{right\_sum} / (n - 1 - i) \rfloor & i < n - 1 \\ 0 & i = n - 1 \end{cases} \right|$$

Strict inequality `diff < min_diff` guarantees retaining the smallest index on ties.

*Elements transfer from right sum to left sum in O\(1\) time per step.*

**Why does strict inequality preserve the earliest tie index?**

Updating the recorded best index only when encountering a strictly smaller absolute difference guarantees the earliest candidate remains untouched.

**How does the running partition evaluate nums = [4, 2, 0, 2]?**

**Input:** `nums = [4, 2, 0, 2]`

Total sum is $8$. Start with `left_sum = 0`, `right_sum = 8`.

- $i = 0$: `left` $= 4/1 = 4$, `right` $= 4/3 = 1$; $\text{diff} = |4 - 1| = 3$; `best_index` $= 0$.
- $i = 1$: `left` $= 6/2 = 3$, `right` $= 2/2 = 1$; $\text{diff} = |3 - 1| = 2$; `best_index` $= 1$.
- $i = 2$: `left` $= 6/3 = 2$, `right` $= 2/1 = 2$; $\text{diff} = |2 - 2| = 0$; `best_index` $= 2$.
- $i = 3$: `left` $= 8/4 = 2$, `right` $= 0$; $\text{diff} = |2 - 0| = 2$.

**Output:** `2`

*Tracking min\_diff across candidate split positions.*

**Resources**

- **Time:** $O(n)$. One pass sums all elements and a second pass checks every split across the array of length n.
- **Space:** $O(1)$. Only scalar accumulators and index pointers are maintained during execution.

**Optimization**

Maintaining running prefix and suffix sums in scalar variables eliminates the O(n) auxiliary memory required by separate prefix and suffix arrays.

**Code in full**

> **What is the key takeaway of running sum partitioning?**
>
> Precomputing total sum transforms two-pass range sum queries into constant-space prefix and suffix transitions.

_Explanation source: [original post](https://leetcode.com/problems/minimum-average-difference/solutions/8638112/)_

```java
import java.util.*;

public class Solution2256_MinimumAverageDifference_Approach1 {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long rightSum = 0;
        for (int x : nums) {
            rightSum += x;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int bestIndex = 0;

        for (int i = 0; i < n; ++i) {
            leftSum += nums[i];
            rightSum -= nums[i];

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - 1 - i);
            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                bestIndex = i;
            }
        }

        return bestIndex;
    }
}
```

### 💡 Approach 2: ✅ One Step, One Number | Running Sum in O(1) Space | Beats 100% — [`Solution2256_MinimumAverageDifference_Approach2.java`](./Solution2256_MinimumAverageDifference_Approach2.java)

#### 📝 Explanation

The problem is pretty straightforward: just do what it says.

**Running Sum**

Summing both parts again for every index is too slow. But moving the index one step to the right only moves one number from the right part to the left part. So keep the sum of the left part, and the right part is the total minus it.

**Two Special Cases**

**Nothing on the right.**
At the last index the right part is empty, and its average must be 0. Its sum is 0 as well, so it is enough to divide by 1 instead of 0. That is what  does.

**Several minimums.**
We need the smallest index. The answer changes only when the difference is strictly smaller, so the first minimum stays.

**Complexity**

**Time** $$O(n)$$ and **Space** $$O(1)$$

**Pythonic Versions**

All differences in one comprehension, and  of the minimum is the first place where it occurs.

The answer is the index with the smallest difference, so ask  for it directly: on ties it returns the first one.

No loop at all: the averages are built from both ends the same way, and the empty right part is the 0 at the front.

**Bonus: NumPy | Beats 100%**

The same formula on whole arrays, and  also returns the first minimum.

_Explanation source: [original post](https://leetcode.com/problems/minimum-average-difference/solutions/8638165/)_

```java
import java.util.*;

public class Solution2256_MinimumAverageDifference_Approach2 {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length, ans = 0;
        long total = 0, left = 0, best = Long.MAX_VALUE;
        for (int x : nums)
            total += x;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long diff = Math.abs(left / (i + 1) - (total - left) / Math.max(n - i - 1, 1));  // nothing on the right: 0 / 1 = 0
            if (diff < best) {
                best = diff;
                ans = i;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: 🌟 3ms | Beats 77.09% || Easy Approach || C++, Java, JavaScript, TypeScript, Python3, Go — [`Solution2256_MinimumAverageDifference_Approach3.java`](./Solution2256_MinimumAverageDifference_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Calculate the total sum of the array.
2. Traverse the array while maintaining a running `leftSum`.
3. At each index:
   - Calculate the left average using `leftSum / (i + 1)`.
   - Calculate the right average using `(totalSum - leftSum) / remainingElements`. If no elements remain, use `0`.
   - Find the absolute difference between the two averages.
4. If the current difference is smaller than the minimum difference, update the minimum difference and store the current index.
5. Return the index with the minimum average difference.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-average-difference/solutions/8638276/)_

```java
import java.util.*;

public class Solution2256_MinimumAverageDifference_Approach3 {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) total += x;
        long left = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long leftAvg = left / (i + 1);
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = (total - left) / (n - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2256_MinimumAverageDifference_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2256_minimum_average_difference/java/Solution2256_MinimumAverageDifference_Approach1Test.java)
- [`Solution2256_MinimumAverageDifference_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2256_minimum_average_difference/java/Solution2256_MinimumAverageDifference_Approach2Test.java)
- [`Solution2256_MinimumAverageDifference_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2256_minimum_average_difference/java/Solution2256_MinimumAverageDifference_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
