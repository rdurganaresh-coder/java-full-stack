<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #978 — Longest Turbulent Subarray

### *Dynamic Programming · Array, Dynamic Programming, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#978** | 🟡 Medium | Array, Dynamic Programming, Sliding Window | [`Solution0978_LongestTurbulentSubarray_Approach1.java`](./Solution0978_LongestTurbulentSubarray_Approach1.java) · [`Solution0978_LongestTurbulentSubarray_Approach2.java`](./Solution0978_LongestTurbulentSubarray_Approach2.java) · [`Solution0978_LongestTurbulentSubarray_Approach3.java`](./Solution0978_LongestTurbulentSubarray_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-turbulent-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `arr`, return _the length of a maximum size turbulent subarray of_ `arr`.

A subarray is **turbulent** if the comparison sign flips between each adjacent pair of elements in the subarray.

More formally, a subarray `[arr[i], arr[i + 1], ..., arr[j]]` of `arr` is said to be turbulent if and only if:

  * For `i <= k < j`: 
    * `arr[k] > arr[k + 1]` when `k` is odd, and
    * `arr[k] < arr[k + 1]` when `k` is even.
  * Or, for `i <= k < j`: 
    * `arr[k] > arr[k + 1]` when `k` is even, and
    * `arr[k] < arr[k + 1]` when `k` is odd.



**Example 1:**
    
    
    **Input:** arr = [9,4,2,10,7,8,8,1,9]
    **Output:** 5
    **Explanation:** arr[1] > arr[2] < arr[3] > arr[4] < arr[5]
    

**Example 2:**
    
    
    **Input:** arr = [4,8,12,16]
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** arr = [100]
    **Output:** 1
    

**Constraints:**

  * `1 <= arr.length <= 4 * 10^4`
  * `0 <= arr[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0978_LongestTurbulentSubarray_Approach1.java`](./Solution0978_LongestTurbulentSubarray_Approach1.java)

```java
import java.util.*;

public class Solution0978_LongestTurbulentSubarray_Approach1 {
    public int maxTurbulenceSize(int[] A) {
        int N = A.length;
        int ans = 1;
        int anchor = 0;

        for (int i = 1; i < N; ++i) {
            int c = Integer.compare(A[i-1], A[i]);
            if (c == 0) {
                anchor = i;
            } else if (i == N-1 || c * Integer.compare(A[i], A[i+1]) != -1) {
                ans = Math.max(ans, i - anchor + 1);
                anchor = i;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Easiest Approach 0ms runtime | Beats 100% 💯 | All language Codes✅ — [`Solution0978_LongestTurbulentSubarray_Approach2.java`](./Solution0978_LongestTurbulentSubarray_Approach2.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use two pointers (sliding window) with indices l (left) and r (right).

1. Keep a sign variable (0 for >, 1 for <).

1. Traverse the array:

    - If current relation alternates, continue.

    - If equal, reset.

    - If same as before, reset l.

4. Keep updating max length.

**Complexity**

- Time complexity: O(n) (single pass).
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1) (just variables).
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-turbulent-subarray/solutions/8648328/)_

```java
import java.util.*;

public class Solution0978_LongestTurbulentSubarray_Approach2 {
    public int maxTurbulenceSize(int[] arr) {
        int len = 1, l = 0, sign = -1;
        for (int r = 1; r < arr.length; r++) {
            if (arr[r-1] > arr[r] && sign != 0)
                sign = 0;
            else if (arr[r] > arr[r-1] && sign != 1)
                sign = 1;
            else if (arr[r] == arr[r-1])
                l = r;
            else {
                l = r - 1;
                sign = arr[r-1] > arr[r] ? 0 : 1;
            }
            len = Math.max(len, r - l + 1);
        }
        return len;
    }
```

### 💡 Approach 3: Kadane's Algorithm — [`Solution0978_LongestTurbulentSubarray_Approach3.java`](./Solution0978_LongestTurbulentSubarray_Approach3.java)

#### 📝 Explanation

**Intuition**

A turbulent subarray requires the comparison sign between consecutive elements to strictly alternate (greater than, less than, greater than, and so on). This means that at every index, we must determine whether the current comparison continues the alternating pattern or breaks it.

Instead of checking every possible subarray (which would be inefficient), we observe that the turbulence property only depends on the relationship between adjacent elements. Therefore, we can maintain running lengths of valid turbulent sequences ending at each index.

**Approach**

We use a dynamic programming strategy with two variables:

* `up`: length of the turbulent subarray ending at the current index where the last comparison was increasing (`arr[i] > arr[i-1]`).
* `down`: length of the turbulent subarray ending at the current index where the last comparison was decreasing (`arr[i] < arr[i-1]`).

We iterate through the array starting from index 1:

1. If `arr[i] > arr[i-1]`, then we can extend a previous decreasing sequence:

   * `up = down + 1`
   * Reset `down = 1`

2. If `arr[i] < arr[i-1]`, then we can extend a previous increasing sequence:

   * `down = up + 1`
   * Reset `up = 1`

3. If `arr[i] == arr[i-1]`, both sequences reset to 1 because turbulence breaks.

At every step, we update the result with the maximum of `up` and `down`.

This ensures we compute the maximum turbulent subarray length in a single pass.

**Complexity**

* **Time complexity:** O(n)

  We traverse the array once.

* **Space complexity:** O(1)

  We use only constant extra variables (`up`, `down`, `res`).

_Explanation source: [original post](https://leetcode.com/problems/longest-turbulent-subarray/solutions/7575274/)_

```java
import java.util.*;

public class Solution0978_LongestTurbulentSubarray_Approach3 {
    public int maxTurbulenceSize(int[] arr) {
        long n = arr.length;
        if (n == 1) return 1;
        
        int up = 1, down = 1, res = 1;
        
        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[i-1]) {
                up = down + 1;
                down = 1;
            } else if (arr[i] < arr[i-1]) {
                down = up + 1;
                up = 1;
            } else {
                up = down = 1;
            }
            
            res = Math.max(res, Math.max(up, down));
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0978_LongestTurbulentSubarray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0978_longest_turbulent_subarray/java/Solution0978_LongestTurbulentSubarray_Approach1Test.java)
- [`Solution0978_LongestTurbulentSubarray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0978_longest_turbulent_subarray/java/Solution0978_LongestTurbulentSubarray_Approach2Test.java)
- [`Solution0978_LongestTurbulentSubarray_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0978_longest_turbulent_subarray/java/Solution0978_LongestTurbulentSubarray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
