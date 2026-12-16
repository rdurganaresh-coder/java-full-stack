<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3364 — Minimum Positive Sum Subarray

### *Sliding Window & Two Pointers · Array, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3364** | 🟢 Easy | Array, Sliding Window, Prefix Sum | [`Solution3364_MinimumPositiveSumSubarray_Approach1.java`](./Solution3364_MinimumPositiveSumSubarray_Approach1.java) · [`Solution3364_MinimumPositiveSumSubarray_Approach2.java`](./Solution3364_MinimumPositiveSumSubarray_Approach2.java) · [`Solution3364_MinimumPositiveSumSubarray_Approach3.java`](./Solution3364_MinimumPositiveSumSubarray_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-positive-sum-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and **two** integers `l` and `r`. Your task is to find the **minimum** sum of a **subarray** whose size is between `l` and `r` (inclusive) and whose sum is greater than 0.

Return the **minimum** sum of such a subarray. If no such subarray exists, return -1.

A **subarray** is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**

**Input:** nums = [3, -2, 1, 4], l = 2, r = 3

**Output:** 1

**Explanation:**

The subarrays of length between `l = 2` and `r = 3` where the sum is greater than 0 are:

  * `[3, -2]` with a sum of 1
  * `[1, 4]` with a sum of 5
  * `[3, -2, 1]` with a sum of 2
  * `[-2, 1, 4]` with a sum of 3



Out of these, the subarray `[3, -2]` has a sum of 1, which is the smallest positive sum. Hence, the answer is 1.

**Example 2:**

**Input:** nums = [-2, 2, -3, 1], l = 2, r = 3

**Output:** -1

**Explanation:**

There is no subarray of length between `l` and `r` that has a sum greater than 0. So, the answer is -1.

**Example 3:**

**Input:** nums = [1, 2, 3, 4], l = 2, r = 4

**Output:** 3

**Explanation:**

The subarray `[1, 2]` has a length of 2 and the minimum sum greater than 0. So, the answer is 3.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= l <= r <= nums.length`
  * `-1000 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Prefix Sum | Enumerate Windows | Smallest Positive Sum | Beats 100% | 0ms — [`Solution3364_MinimumPositiveSumSubarray_Approach1.java`](./Solution3364_MinimumPositiveSumSubarray_Approach1.java)

#### 📝 Explanation

**🐢 Approach 1: Brute Force**

**⚡ Approach 2: Prefix Sum**

**🚀 Approach 3: Fixed-Length Sliding Window**

**Intuition**

The problem asks for the **smallest sum that is strictly greater than 0** among all subarrays whose length lies in $[l, r]$.

There is no clever trick that skips the search. Since $n \le 100$, we are allowed to look at every valid subarray. The real question is how cheaply we can compute the sum of each one.

**Step 1: Describe every candidate.** A candidate subarray is fixed by two things: its length $\text{len} \in [l, r]$ and its start index $i$ (so it covers $\text{nums}[i \dots i+\text{len}-1]$). That gives at most $(r - l + 1) \cdot n$ candidates.

$$
\boxed{\text{answer} = \min\Big\{\, S(i, \text{len}) \;:\; l \le \text{len} \le r,\ S(i, \text{len}) > 0 \,\Big\}}
$$

**Step 2: Filter on the sum.** A sum of $0$ or below is never valid, even if it is "smaller". So we only compare sums that are $> 0$, and keep the minimum of those. If nothing passes the filter, `best` stays at its sentinel `INT_MAX` and we return $-1$.

**Step 3: Make each sum cheap.** All three approaches visit the *same* candidates. Only the cost of computing $S(i, \text{len})$ changes.

**🔍 Key Observation**

**Approach 1, Brute Force.** For every window, add its $\text{len}$ elements from scratch. Simple and obviously correct, but it repeats work: two neighbouring windows overlap in $\text{len}-1$ elements, and we add those again and again.

**Approach 2, Prefix Sum.** Precompute once:

$$
\text{prefix}[i] = \sum_{k=0}^{i-1} \text{nums}[k]
$$

Then any window is a difference of two stored values:

$$
S(i, \text{len}) = \text{prefix}[i + \text{len}] - \text{prefix}[i]
$$

Why this works: $\text{prefix}[i+\text{len}]$ contains everything up to the end of the window, and $\text{prefix}[i]$ contains everything before it. Subtracting leaves exactly the window. Each window now costs $O(1)$, at the price of an $O(n)$ array.

**Approach 3, Sliding Window.** Fix $\text{len}$ and slide the window one step right. Only two elements change: one enters on the right, one leaves on the left.

$$
S(i+1, \text{len}) = S(i, \text{len}) + \text{nums}[i+\text{len}] - \text{nums}[i]
$$

So we keep a single running `sum`, update it in $O(1)$, and need **no array at all**.

**Which one to use?** Prefix sum is the better tool when you must answer arbitrary range queries (different starts *and* lengths in any order). Here the windows of a given length are visited in order, so the sliding window achieves the same speed with $O(1)$ space.

$$
\begin{array}{|c|c|c|}
\hline
\textbf{Approach} & \textbf{Cost per window} & \textbf{Extra space} \\
\hline
\text{Brute force} & O(\text{len}) & O(1) \\
\hline
\text{Prefix sum} & O(1) & O(n) \\
\hline
\text{Sliding window} & O(1) & O(1) \\
\hline
\end{array}
$$

**📊 Visual**

**💡 Approach**

1. For each length $\text{len}$ from $l$ to $r$, consider every window of that length.
2. Compute the window sum using one of the three methods (re-add, prefix difference, or slide).
3. If the sum is $> 0$ and smaller than `best`, update `best`.
4. Return $-1$ if `best` is still `INT_MAX`, otherwise return `best`.

**⏱️ Complexity**

$$
\boxed{\text{Approach 1: } O\big(n \cdot (r-l+1) \cdot r\big),\ O(1) \text{ space}}
$$

$$
\boxed{\text{Approach 2: } O\big(n \cdot (r-l+1)\big),\ O(n) \text{ space}}
$$

$$
\boxed{\text{Approach 3: } O\big(n \cdot (r-l+1)\big),\ O(1) \text{ space}}
$$

---

<div align="center">

</div>

_Explanation source: [original post](https://leetcode.com/problems/minimum-positive-sum-subarray/solutions/8612107/)_

```java
import java.util.*;

public class Solution3364_MinimumPositiveSumSubarray_Approach1 {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();
        int best = Integer.MAX_VALUE;

        for (int len = l; len <= r; len++) {
            for (int i = 0; i + len <= n; i++) {
                int sum = 0;
                for (int k = i; k < i + len; k++)
                    sum += nums.get(k);
                if (sum > 0 && sum < best) best = sum;
            }
        }

        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
```

### 💡 Approach 2: ✅ Just Above Zero | From Brute Force to O(n log n) | Beats 100% — [`Solution3364_MinimumPositiveSumSubarray_Approach2.java`](./Solution3364_MinimumPositiveSumSubarray_Approach2.java)

#### 📝 Explanation

**1. Brute Force | O(nr)**

Let's start from a brute force: try every subarray. Fix the start  and extend the end  one number at a time, so the sum grows by one number per step instead of being recomputed. A subarray counts once its length  reaches , and there's no point extending it past .

**Complexity**

$$O(nr)$$ Time and $$O(1)$$ Space.

----

**2. One Window per Length | O(nr) -> O(n(r - l + 1))**

**The brute force walks every length below , and those never count.**
So fix the length  first, from  to . All subarrays of length  form one window sliding to the right: each step adds the number that comes in and subtracts the one that leaves.

**Complexity**

$$O(n \cdot (r - l + 1))$$ Time, $$O(1)$$ Space.

**With prefix sums, every subarray is one subtraction.**
Let , the sum of the first  numbers. The subarray of length  that starts at  sums to , so two loops cover all of them: every length  from  to , and every start . What's left is to take the smallest positive sum, or  if there is none.

**Complexity**

$$O(n \cdot (r - l + 1))$$ Time, $$O(n)$$ Space for the prefix sums.

----

**3. Sorted Window of Starts | O(nlogn)**

**Prefix sums turn a subarray into a pair of indices.**
The subarray sums toand its length is .

**Fix the end .**
The starts that fit are  from  to . We want  positive and as small as possible, so  should be the largest value still below .

**That's a lookup in a sorted list.**
Keep the prefix sums of all starts that fit in a  and bisect for . The value right before that position is the largest one below it.  also stops before any value equal to , which would give a sum of . As  moves one step right, one start comes in () and one drops out ().

Example 1, , , :

The list holds the prefix sums of the starts, not indices. The smallest is .

Go, JavaScript and TypeScript have no built-in sorted set, so I dropped them here. With , the $$O(nr)$$ solutions above are fast enough anyway.

**Complexity**

$$O(n \log n)$$ Time and $$O(n)$$ Space.

**Bonus: The Fastest in Python | Beats 100%**

[submission](https://leetcode.com/problems/minimum-positive-sum-subarray/submissions/2195548442/)

**Same idea, different container.**
The sorted window of starts doesn't need a . A plain list kept sorted with the  module does the same job:  puts the start that enters in its place,  finds the start that leaves, and  drops it.

**The window moves the same way.**
Here  hands over  and , so the start that enters is . Let  be how many starts fit one end. Once , the start , which is , leaves.

**Why it's the fastest in Python.**
In CPython, most of the time goes into Python-level steps, not into the big-O.  is written in Python, so every ,  and  runs a chain of Python code.  and  from  are single C calls. Inserting into the middle of a list does shift the values after it, but that's one  in C, and here it moves about  pointers at most.

**The catch: it only wins while the window is small.**
The shifts make the worst case $$O(n \cdot (r - l + 1))$$. With ,  and , it takes about , against  for . Here , so the shifts never matter.

**Complexity**

$$O(n \cdot (r - l + 1))$$ Time in the worst case ($$O(n \log n)$$ comparisons, the rest is shifting) and $$O(n)$$ Space.

_Explanation source: [original post](https://leetcode.com/problems/minimum-positive-sum-subarray/solutions/8611914/)_

```java
import java.util.*;

public class Solution3364_MinimumPositiveSumSubarray_Approach2 {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int[] pre = new int[nums.size() + 1];  // pre[i] = sum(nums[:i])
        for (int i = 0; i < nums.size(); i++) pre[i + 1] = pre[i] + nums.get(i);
        return IntStream.rangeClosed(l, r)
            .flatMap(k -> IntStream.range(0, pre.length - k).map(i -> pre[i + k] - pre[i]))
            .filter(s -> s > 0)
            .min()
            .orElse(-1);
    }
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3364_MinimumPositiveSumSubarray_Approach3.java`](./Solution3364_MinimumPositiveSumSubarray_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Initialize `ans` with `INT_MAX` to store the smallest valid sum.
2. Use the outer loop to pick each starting index `i`.
3. Set `sum = 0` and use the inner loop to extend the subarray.
4. Add each element to the running sum.
5. Calculate the current subarray length.
6. If the length is between `l` and `r` and the sum is positive, update `ans`.
7. Return `-1` if no valid sum is found; otherwise, return `ans`.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-positive-sum-subarray/solutions/8611975/)_

```java
import java.util.*;

public class Solution3364_MinimumPositiveSumSubarray_Approach3 {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += nums.get(j);
                int len = j - i + 1;
                if (len >= l && len <= r && sum > 0) {
                    ans = Math.min(ans, sum);
                }
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3364_MinimumPositiveSumSubarray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3364_minimum_positive_sum_subarray/java/Solution3364_MinimumPositiveSumSubarray_Approach1Test.java)
- [`Solution3364_MinimumPositiveSumSubarray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3364_minimum_positive_sum_subarray/java/Solution3364_MinimumPositiveSumSubarray_Approach2Test.java)
- [`Solution3364_MinimumPositiveSumSubarray_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3364_minimum_positive_sum_subarray/java/Solution3364_MinimumPositiveSumSubarray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
