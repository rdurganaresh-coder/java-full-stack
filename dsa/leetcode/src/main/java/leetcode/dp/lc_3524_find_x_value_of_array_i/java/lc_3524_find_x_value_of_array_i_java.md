<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3524 — Find X Value of Array I

### *Dynamic Programming · Array, Math, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3524** | 🟡 Medium | Array, Math, Dynamic Programming | [`Solution3524_FindXValueOfArrayI_Approach1.java`](./Solution3524_FindXValueOfArrayI_Approach1.java) · [`Solution3524_FindXValueOfArrayI_Approach2.java`](./Solution3524_FindXValueOfArrayI_Approach2.java) · [`Solution3524_FindXValueOfArrayI_Approach3.java`](./Solution3524_FindXValueOfArrayI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-x-value-of-array-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **positive** integers `nums`, and a **positive** integer `k`.

You are allowed to perform an operation **once** on `nums`, where in each operation you can remove any **non-overlapping** prefix and suffix from `nums` such that `nums` remains **non-empty**.

You need to find the **x-value** of `nums`, which is the number of ways to perform this operation so that the **product** of the remaining elements leaves a _remainder_ of `x` when divided by `k`.

Return an array `result` of size `k` where `result[x]` is the **x-value** of `nums` for `0 <= x <= k - 1`.

A **prefix** of an array is a subarray that starts from the beginning of the array and extends to any point within it.

A **suffix** of an array is a subarray that starts at any point within the array and extends to the end of the array.

**Note** that the prefix and suffix to be chosen for the operation can be **empty**.

**Example 1:**

**Input:** nums = [1,2,3,4,5], k = 3

**Output:** [9,2,4]

**Explanation:**

  * For `x = 0`, the possible operations include all possible ways to remove non-overlapping prefix/suffix that do not remove `nums[2] == 3`.
  * For `x = 1`, the possible operations are: 
    * Remove the empty prefix and the suffix `[2, 3, 4, 5]`. `nums` becomes `[1]`.
    * Remove the prefix `[1, 2, 3]` and the suffix `[5]`. `nums` becomes `[4]`.
  * For `x = 2`, the possible operations are: 
    * Remove the empty prefix and the suffix `[3, 4, 5]`. `nums` becomes `[1, 2]`.
    * Remove the prefix `[1]` and the suffix `[3, 4, 5]`. `nums` becomes `[2]`.
    * Remove the prefix `[1, 2, 3]` and the empty suffix. `nums` becomes `[4, 5]`.
    * Remove the prefix `[1, 2, 3, 4]` and the empty suffix. `nums` becomes `[5]`.



**Example 2:**

**Input:** nums = [1,2,4,8,16,32], k = 4

**Output:** [18,1,2,0]

**Explanation:**

  * For `x = 0`, the only operations that **do not** result in `x = 0` are: 
    * Remove the empty prefix and the suffix `[4, 8, 16, 32]`. `nums` becomes `[1, 2]`.
    * Remove the empty prefix and the suffix `[2, 4, 8, 16, 32]`. `nums` becomes `[1]`.
    * Remove the prefix `[1]` and the suffix `[4, 8, 16, 32]`. `nums` becomes `[2]`.
  * For `x = 1`, the only possible operation is: 
    * Remove the empty prefix and the suffix `[2, 4, 8, 16, 32]`. `nums` becomes `[1]`.
  * For `x = 2`, the possible operations are: 
    * Remove the empty prefix and the suffix `[4, 8, 16, 32]`. `nums` becomes `[1, 2]`.
    * Remove the prefix `[1]` and the suffix `[4, 8, 16, 32]`. `nums` becomes `[2]`.
  * For `x = 3`, there is no possible way to perform the operation.



**Example 3:**

**Input:** nums = [1,1,2,1,1], k = 2

**Output:** [9,6]

**Constraints:**

  * `1 <= nums[i] <= 10^9`
  * `1 <= nums.length <= 10^5`
  * `1 <= k <= 5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3524_FindXValueOfArrayI_Approach1.java`](./Solution3524_FindXValueOfArrayI_Approach1.java)

```java
import java.util.*;

public class Solution3524_FindXValueOfArrayI_Approach1 {

    public long[] resultArray(int[] nums, int k) {
        int n = nums.length;
        long[] result = new long[k];
        long[] dp = new long[k]; // Initial state: no elements have been processed, so no non-empty subarray exists.

        for (int i = 0; i < n; i++) {
            long[] ndp = new long[k]; // Current-layer state (rolling array).
            ndp[nums[i] % k]++;
            for (int r = 0; r < k; r++) {
                ndp[(int) (((long) r * nums[i]) % k)] += dp[r];
            }
            dp = ndp; // Update the state.
            // Accumulate the answer.
            for (int r = 0; r < k; r++) {
                result[r] += dp[r];
            }
        }

        return result;
    }
}
```

### 💡 Approach 2: 100% beat || 2D Dp to 1D DP || O(n*k) TC & O(k) space || Recursion + Memo to linear || Intuitive — [`Solution3524_FindXValueOfArrayI_Approach2.java`](./Solution3524_FindXValueOfArrayI_Approach2.java)

#### 📝 Explanation

**Top-Down DP (Recursion + Memo)**

**Intuition**
--
- We want to count, for each remainder `req ∈ [0, k-1]`, the number of contiguous subarrays whose product modulo `k` equals `req`
- Instead of checking all start/end pairs (O(n²)), track at each index whether we’re **inside** a building subarray and its current product modulo `k`
- Two scenarios at index `i`:
  1. **Not started** any subarray yet → we can either start one at `i`, or skip
  2. **Already in** a subarray → we must extend it by multiplying by `nums[i]`
- Whenever the running product equals `req`, that represents one valid subarray ending at `i`
- Memoize by `(i, productState)` to reuse overlapping work and achieve **O(n·k·k)** time

**Bottom-up DP O(k) Space – Detailed Example**

**Intuition**
--
- Every subarray’s product modulo `k` is in the range `[0…k-1]`.
- We keep a rolling count of how many subarrays ending at each index produce each possible remainder.
- At index `i`, with `current = nums[i] % k`:
  1. Single-element subarray `[i…i]` produces `current`.
  2. Any subarray ending at `i-1` with remainder `j` can be extended to ending at `i` with remainder `(j * current) % k`.
- We maintain three arrays of length `k`:
  - **lastProducedProducts[j]**: count of subarrays ending at index `i-1` with product % k = `j`.
- **temp[j]**: count of new subarrays ending at `i` with product % k = `j`. Computed by iterating every possible previous remainder `p` in `lastProducedProducts`: for each `p`, compute `newProd = (p * current) % k` and add `lastProducedProducts[p]` to `temp[newProd]`.
- **totalProducedProducts[j]**: cumulative count of all subarrays up to index `i` with product % k = `j`.
- This runs in **O(n·k)** time and uses **O(k)** extra space.

**Example Walkthrough**

Given:

At each step, we record:
- `lastProducedProducts`: before processing index `i`, counts of remainders from subarrays ending at `i-1`.
- `temp`: new counts for subarrays ending exactly at `i`.
- `totalProducedProducts`: cumulative counts so far.

| i | current | lastProducedProducts | temp               | totalProducedProducts |
|---|---------|----------------------|--------------------|-----------------------|
| 0 | 1       | [0, 0, 0, 0]         | [0, 1, 0, 0]       | [0, 1, 0, 0]          |
| 1 | 2       | [0, 1, 0, 0]         | [0, 0, 2, 0]       | [0, 1, 2, 0]          |
| 2 | 1       | [0, 0, 2, 0]         | [0, 1, 2, 0]       | [0, 2, 4, 0]          |
| 3 | 0       | [0, 1, 2, 0]         | [4, 0, 0, 0]       | [4, 2, 4, 0]          |
| 4 | 3       | [4, 0, 0, 0]         | [4, 0, 0, 1]       | [8, 2, 4, 1]          |
| 5 | 2       | [4, 0, 0, 1]         | [4, 0, 2, 0]       | [12, 2, 6, 1]         |
| 6 | 1       | [4, 0, 2, 0]         | [4, 1, 2, 0]       | [16, 3, 8, 1]         |

_Explanation source: [original post](https://leetcode.com/problems/find-x-value-of-array-i/solutions/6668815/)_

```java
import java.util.*;

public class Solution3524_FindXValueOfArrayI_Approach2 {
    static public long[] resultArray(int[] nums, int k) {
        long[] ans = new long[k];
        int n = nums.length;
        for (int i = 0; i < n; i++) nums[i] %= k;
        Long[][] dp;
        for (int req = 0; req < k; req++) {
            dp = new Long[n][k + 1];
            ans[req] = solve(0, req, -1, k, nums, dp);
        }
        return ans;
    }

    static long solve(int i, int req, int pro, int k, int[] arr, Long[][] dp) {
        if (i == arr.length) return 0;
        if (dp[i][pro + 1] != null) return dp[i][pro + 1];

        long take = 0, notTake = 0, count = 0;
        if (pro == -1) {
            if (arr[i] == req) count = 1;
            take = count + solve(i + 1, req, arr[i], k, arr, dp);
            notTake = solve(i + 1, req, -1, k, arr, dp);
        } else {
            int newPro = (pro * arr[i]) % k;
            if (newPro == req) count = 1;
            take = count + solve(i + 1, req, newPro, k, arr, dp);
        }

        return dp[i][pro + 1] = take + notTake;
    }
}
```

### 💡 Approach 3: ᯓ★ Trust me it's not Hard! • (Take/Skip) DP Rec+Memo | FlowChart ⚡︎ • Easy Explanation!✈︎ — [`Solution3524_FindXValueOfArrayI_Approach3.java`](./Solution3524_FindXValueOfArrayI_Approach3.java)

#### 📝 Explanation

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

- After removing a prefix and suffix, the remaining array is always a **contiguous subarray**.

So the problem becomes:
> Count every subarray according to its product `% k`.

- Since `k <= 5`, we can keep track of only the **product remainder** instead of the actual (potentially huge) product.

**⧉ FlowChar**

**⧉ Approach : Step by Step!**

*The steps below follow the code from top to bottom.*

**Step 1 : Try every target remainder**
- Run the whole process once per remainder `req` (`0` to `k-1`)
- Store each result in `res[req]`

**Step 2 : The DP state**

**Step 3 : The sentinel: `prevProd == k`**
- `prevProd = k` means *"no subarray started yet"*
- It's just a flag value outside the normal `0..k-1` range

**Step 4 : Two choices at every index**
- **Skip `nums[i]`** → only allowed if `prevProd == k` (nothing started) lets the start point move later
- **Take `nums[i]`** → always allowed  starts a new subarray, or extends the current one

**Step 5 : Updating the running product**

- Numbers were pre-reduced (`nums[i] %= k`), so `curProd` always stays a small remainder  never a huge product

**Step 6 : Checking for a match**

- Every time `curProd == req`, one valid subarray ending *here* is found

**Step 7 : Forced continuation**
- After taking `nums[i]`, recursion moves to `solve(i+1, curProd, ...)`
- This automatically walks through every ending point — no explicit end-loop needed

**Step 8 : Why every subarray gets counted**
- Fixed start `s` → forced continuation covers `[s,s]`, `[s,s+1]`, . . . . , `[s,n-1]`
- The "skip" branch (only before starting) is what tries **every possible start** `0..n-1`
- No double-counting: skip and take are never both active at the same state

---
**ᯓ★ Complexity**

**Time complexity:**

**Space complexity:**

Since `k <= 5`, this is easily manageable.

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/find-x-value-of-array-i/solutions/8532311/)_

```java
import java.util.*;

public class Solution3524_FindXValueOfArrayI_Approach3 {
    int n;

    public long[] resultArray(int[] nums, int k) {
        n = nums.length;
        long[] res = new long[k];

        for (int i = 0; i < n; i++)
            nums[i] %= k;

        for (int r = 0; r < k; r++) {
            long[][] dp = new long[n][k + 1];
            for (long[] row : dp) Arrays.fill(row, -1);
            res[r] = solve(0, k, r, k, nums, dp);
        }

        return res;
    }

    long solve(int i, int prevProd, int req, int k,
               int[] nums, long[][] dp) {

        if (i >= nums.length)
            return 0;

        if (dp[i][prevProd] != -1)
            return dp[i][prevProd];

        long skip = 0, take = 0;

        // Skip current element (only if no subarray started yet)
        if (prevProd == k) {
            skip = solve(i + 1, k, req, k, nums, dp);
        }

        // Take current element
        long curProd;
        if (prevProd == k)
            curProd = nums[i];
        else
            curProd = ((long) prevProd * nums[i]) % k;

        take += (curProd == req) ? 1 : 0;
        take += solve(i + 1, (int) curProd, req, k, nums, dp);

        return dp[i][prevProd] = take + skip;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3524_FindXValueOfArrayI_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3524_find_x_value_of_array_i/java/Solution3524_FindXValueOfArrayI_Approach1Test.java)
- [`Solution3524_FindXValueOfArrayI_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3524_find_x_value_of_array_i/java/Solution3524_FindXValueOfArrayI_Approach2Test.java)
- [`Solution3524_FindXValueOfArrayI_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3524_find_x_value_of_array_i/java/Solution3524_FindXValueOfArrayI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
