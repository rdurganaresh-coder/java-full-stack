<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #396 — Rotate Function

### *Dynamic Programming · Array, Math, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#396** | 🟡 Medium | Array, Math, Dynamic Programming | [`Solution0396_RotateFunction_Approach1.java`](./Solution0396_RotateFunction_Approach1.java) · [`Solution0396_RotateFunction_Approach2.java`](./Solution0396_RotateFunction_Approach2.java) · [`Solution0396_RotateFunction_Approach3.java`](./Solution0396_RotateFunction_Approach3.java) | [Open Problem](https://leetcode.com/problems/rotate-function/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n`.

Assume `arr_k` to be an array obtained by rotating `nums` by `k` positions clock-wise. We define the **rotation function** `F` on `nums` as follow:

  * `F(k) = 0 * arr_k[0] + 1 * arr_k[1] + ... + (n - 1) * arr_k[n - 1].`



Return _the maximum value of_ `F(0), F(1), ..., F(n-1)`.

The test cases are generated so that the answer fits in a **32-bit** integer.

**Example 1:**
    
    
    **Input:** nums = [4,3,2,6]
    **Output:** 26
    **Explanation:**
    F(0) = (0 * 4) + (1 * 3) + (2 * 2) + (3 * 6) = 0 + 3 + 4 + 18 = 25
    F(1) = (0 * 6) + (1 * 4) + (2 * 3) + (3 * 2) = 0 + 4 + 6 + 6 = 16
    F(2) = (0 * 2) + (1 * 6) + (2 * 4) + (3 * 3) = 0 + 6 + 8 + 9 = 23
    F(3) = (0 * 3) + (1 * 2) + (2 * 6) + (3 * 4) = 0 + 2 + 12 + 12 = 26
    So the maximum value of F(0), F(1), F(2), F(3) is F(3) = 26.
    

**Example 2:**
    
    
    **Input:** nums = [100]
    **Output:** 0
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `-100 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0396_RotateFunction_Approach1.java`](./Solution0396_RotateFunction_Approach1.java)

```java
import java.util.*;

public class Solution0396_RotateFunction_Approach1 {

    public int maxRotateFunction(int[] nums) {
        int f = 0;
        int n = nums.length;
        int numSum = Arrays.stream(nums).sum();
        for (int i = 0; i < n; i++) {
            f += i * nums[i];
        }
        int res = f;
        for (int i = n - 1; i > 0; i--) {
            f += numSum - n * nums[i];
            res = Math.max(res, f);
        }
        return res;
    }
}
```

### 💡 Approach 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0396_RotateFunction_Approach2.java`](./Solution0396_RotateFunction_Approach2.java)

#### 📝 Explanation

---

**Approach**

Let me define:

* `F(0)` = sum of `i * nums[i]`
* `sum` = total sum of all elements

Now I want to compute `F(1), F(2), ..., F(n-1)` efficiently.

After observing how rotation works, I realized:

When we move from `F(k)` to `F(k+1)`:

* Every element increases its index contribution by +1
* But the last element moves to index 0, so we need to subtract its contribution

So the formula becomes:

This means:

* Add total sum
* Subtract the element that moved from end to front multiplied by `n`

Steps:

1. Compute total sum of array
2. Compute `F(0)`
3. Use the formula to compute next values
4. Track maximum

---

_Explanation source: [original post](https://leetcode.com/problems/rotate-function/solutions/8120429/)_

```java
import java.util.*;

public class Solution0396_RotateFunction_Approach2 {
    public int maxRotateFunction(int[] nums) {
        int n = nums.length;
        
        long sum = 0;
        long F = 0;
        
        for(int i = 0; i < n; i++) {
            sum += nums[i];
            F += (long)i * nums[i];
        }
        
        long result = F;
        
        for(int k = 1; k < n; k++) {
            F = F + sum - (long)n * nums[n - k];
            result = Math.max(result, F);
        }
        
        return (int)result;
    }
}
```

### 💡 Approach 3: beats 100% | Dynamic Programming + Math | Brute to optimal | video solution available — [`Solution0396_RotateFunction_Approach3.java`](./Solution0396_RotateFunction_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. compute sum = total sum of all elements and F(0) = sum (i*nums[i])
**2. formula: F(k) = F(k-1) + sum - n*nums[n-k] ***(explained in video how we get the formula)**

3. then iterate k from 1 to n-1 and find all values of F
4. update maximum everytime

_Explanation source: [original post](https://leetcode.com/problems/rotate-function/solutions/8120458/)_

```java
import java.util.*;

public class Solution0396_RotateFunction_Approach3 {
    public int maxRotateFunction(int[] nums) {
        int n = nums.length;

        long sum = 0;
        long F = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i];
            F += (long) i * nums[i];
        }

        long ans = F;

        for (int k = 1; k < n; k++) {
            F = F + sum - (long) n * nums[n - k];
            ans = Math.max(ans, F);
        }

        return (int) ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0396_RotateFunction_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0396_rotate_function/java/Solution0396_RotateFunction_Approach1Test.java)
- [`Solution0396_RotateFunction_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0396_rotate_function/java/Solution0396_RotateFunction_Approach2Test.java)
- [`Solution0396_RotateFunction_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0396_rotate_function/java/Solution0396_RotateFunction_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
