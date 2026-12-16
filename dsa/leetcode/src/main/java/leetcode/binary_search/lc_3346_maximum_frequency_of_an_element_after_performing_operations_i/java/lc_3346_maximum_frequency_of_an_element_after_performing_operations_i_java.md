<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3346 — Maximum Frequency of an Element After Performing Operations I

### *Binary Search · Array, Binary Search, Sliding Window, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3346** | 🟡 Medium | Array, Binary Search, Sliding Window, Sorting, Prefix Sum | [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1.java`](./Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1.java) · [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2.java`](./Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2.java) · [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3.java`](./Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and two integers `k` and `numOperations`.

You must perform an **operation** `numOperations` times on `nums`, where in each operation you:

  * Select an index `i` that was **not** selected in any previous operations.
  * Add an integer in the range `[-k, k]` to `nums[i]`.



Return the **maximum** possible frequency of any element in `nums` after performing the **operations**.

**Example 1:**

**Input:** nums = [1,4,5], k = 1, numOperations = 2

**Output:** 2

**Explanation:**

We can achieve a maximum frequency of two by:

  * Adding 0 to `nums[1]`. `nums` becomes `[1, 4, 5]`.
  * Adding -1 to `nums[2]`. `nums` becomes `[1, 4, 4]`.



**Example 2:**

**Input:** nums = [5,11,20,20], k = 5, numOperations = 1

**Output:** 2

**Explanation:**

We can achieve a maximum frequency of two by:

  * Adding 0 to `nums[1]`.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * `0 <= k <= 10^5`
  * `0 <= numOperations <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1.java`](./Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1.java)

```java
import java.util.*;

public class Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1 {

    public int maxFrequency(int[] nums, int k, int numOperations) {
        Arrays.sort(nums);

        int ans = 0;
        Map<Integer, Integer> numCount = new HashMap<>();

        int lastNumIndex = 0;
        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] != nums[lastNumIndex]) {
                numCount.put(nums[lastNumIndex], i - lastNumIndex);
                ans = Math.max(ans, i - lastNumIndex);
                lastNumIndex = i;
            }
        }

        numCount.put(nums[lastNumIndex], nums.length - lastNumIndex);
        ans = Math.max(ans, nums.length - lastNumIndex);

        for (int i = nums[0]; i <= nums[nums.length - 1]; i++) {
            int l = leftBound(nums, i - k);
            int r = rightBound(nums, i + k);
            int tempAns;
            if (numCount.containsKey(i)) {
                tempAns = Math.min(r - l + 1, numCount.get(i) + numOperations);
            } else {
                tempAns = Math.min(r - l + 1, numOperations);
            }
            ans = Math.max(ans, tempAns);
        }

        return ans;
    }

    private int leftBound(int[] nums, int value) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = (left + right) / 2;
            if (nums[mid] < value) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private int rightBound(int[] nums, int value) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = (left + right + 1) / 2;
            if (nums[mid] > value) {
                right = mid - 1;
            } else {
                left = mid;
            }
        }
        return left;
    }
}
```

### 💡 Approach 2: Maximum Frequency of an Element After Performing Operations I | Prefix Sums | Beats 100% — [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2.java`](./Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2.java)

#### 📝 Explanation

**Approach**

We want to maximize the frequency of a target value $target$, to do that,  we can transform elements in the range $[target - k, target + k]$ to become $target$ by adding appropriate values.

For example, if $target = 5$ and $k = 2$:
- Element $3$ can become $5$ by adding $+2$
- Element $7$ can become $5$ by adding $-2$
- Element $4$ can become $5$ by adding $+1$

Instead of trying all possible transformations, we use a $frequency~counting$ approach combined with prefix sums to efficiently compute how many elements can be transformed to each possible target value.

---

- First, we track how many times each value appears in the original array
- Next, Create a prefix sum array for range queries
- Then, For each potential target value, calculate how many elements can be transformed to it
- he answer is the maximum achievable frequency across all targets

---

For a target value $i$, we can calculate:

$$
\begin{aligned}
total = count[i + k] - count[i - k - 1]
\end{aligned}
$$

This gives us the total number of elements that can be transformed to $i$.

The maximum frequency for target $i$ is:

$$
\begin{aligned}
res = freq + \min(numOps, total - freq)
\end{aligned}
$$

Where:
- $freq$ = elements already equal to $i$
- $total - freq$ = elements in range that can become $i$ (excluding those already equal)

Try all possible target values:
- For each potential target $i$ from $0$ to $maxVal-1$:

---
**Algorithm**

Define range boundaries:

$$
\begin{aligned}
left &= \max(0, i - k)\\
right &= \min(maxVal - 1, i + k)
\end{aligned}
$$

Compute total elements in range:

$$
\begin{aligned}
total = count[right] - count[left - 1]
\end{aligned}
$$

This gives us all elements in:
$$
\begin{aligned}
[i - k, i + k]
\end{aligned}
$$

Calculate original frequency:
$$
\begin{aligned}
freq = count[i] - count[i - 1]
\end{aligned}
$$

This gives us elements already equal to $i$.

Update maximum frequency:
$$
\begin{aligned}
res = \max(res, freq + \min(numOps, total - freq))
\end{aligned}
$$

Finally, return the maximum frequency across all target values.

---

**Time Complexity**: $O(n + m)$
**Space Complexity**: $O(m)$

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-i/solutions/7289396/)_

```java
import java.util.*;

public class Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2 {
    public int maxFrequency(int[] nums, int k, int numOps) {
        int maxVal = Arrays.stream(nums).max().getAsInt() + k + 2;
        int[] count = new int[maxVal];

        for (int v : nums)
            count[v]++;

        for (int i = 1; i < maxVal; i++)
            count[i] += count[i - 1];

        int res = 0;
        for (int i = 0; i < maxVal; i++) {
            int left = Math.max(0, i - k);
            int right = Math.min(maxVal - 1, i + k);
            int total = count[right] - (left > 0 ? count[left - 1] : 0);
            int freq = count[i] - (i > 0 ? count[i - 1] : 0);
            res = Math.max(res, freq + Math.min(numOps, total - freq));
        }

        return res;
    }
}
```

### 💡 Approach 3: Maximum Freq of Element After Operations | Most Efficient | Java | C++ | C | C | C# | Go | Python3 — [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3.java`](./Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3.java)

#### 📝 Explanation

**Intuition**

- We want to maximize the frequency of any number after performing a limited number of operations.
- Each operation allows us to change a number `nums[i]` by ±`k`, and each element can be used at most once.
Thus, an element can be shifted within a range `[nums[i] - k, nums[i] + k]`.
- Our goal is to find which target value `t` can gather the most numbers (including those shifted) within its range using at most `numOperations` operations.

**Approach**

- Frequency Count
  - Find the frequency `f[x]` of each element `x` in `nums`.
  - Determine the maximum possible value in `nums`, `mx`, and create an array `f` up to `mx + k` (since elements can increase by `k`).

- Prefix Sum
  - Build a prefix sum array `pre` so that `pre[i]` gives the total number of elements ≤ `i`.

- Iterate Possible Targets
  - For each possible target value `t`:
    - Determine how many numbers can be converted into `t` (within `[t - k, t + k]`).
    - The total count in that range is `tot = pre[r] - pre[l - 1]`.
    - `adj = tot - f[t]` is the number of other numbers that can be turned into `t`.
    - We can only adjust up to `ops` numbers, so the possible frequency for `t` is `f[t] + min(ops, adj)`.

- Maximize Answer
  - Track the maximum possible frequency among all target values `t`.

**Complexity**

- Time complexity:$$O(n + mx + k)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(mx + k)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-i/solutions/7289410/)_

```java
import java.util.*;

public class Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3 {
    public int maxFrequency(int[] nums, int k, int ops) {
        int mx = Arrays.stream(nums).max().getAsInt();
        int n = mx + k + 2;
        int[] f = new int[n];
        for (int x : nums) f[x]++;

        int[] pre = new int[n];
        pre[0] = f[0];
        for (int i = 1; i < n; i++) pre[i] = pre[i - 1] + f[i];

        int ans = 0;
        for (int t = 0; t < n; t++) {
            if (f[t] == 0 && ops == 0) continue;
            int l = Math.max(0, t - k), r = Math.min(n - 1, t + k);
            int tot = pre[r] - (l > 0 ? pre[l - 1] : 0);
            int adj = tot - f[t];
            int val = f[t] + Math.min(ops, adj);
            ans = Math.max(ans, val);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3346_maximum_frequency_of_an_element_after_performing_operations_i/java/Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1Test.java)
- [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3346_maximum_frequency_of_an_element_after_performing_operations_i/java/Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2Test.java)
- [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3346_maximum_frequency_of_an_element_after_performing_operations_i/java/Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
