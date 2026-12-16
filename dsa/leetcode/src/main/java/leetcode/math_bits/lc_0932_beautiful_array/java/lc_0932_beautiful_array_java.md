<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #932 — Beautiful Array

### *Bit Manipulation & Math · Array, Math, Divide and Conquer*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#932** | 🟡 Medium | Array, Math, Divide and Conquer | [`Solution0932_BeautifulArray_Approach1.java`](./Solution0932_BeautifulArray_Approach1.java) · [`Solution0932_BeautifulArray_Approach2.java`](./Solution0932_BeautifulArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/beautiful-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An array `nums` of length `n` is **beautiful** if:

  * `nums` is a permutation of the integers in the range `[1, n]`.
  * For every `0 <= i < j < n`, there is no index `k` with `i < k < j` where `2 * nums[k] == nums[i] + nums[j]`.



Given the integer `n`, return _any**beautiful** array _`nums` _of length_`n`. There will be at least one valid answer for the given `n`.

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** [2,1,4,3]
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** [3,1,2,5,4]
    

**Constraints:**

  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0932_BeautifulArray_Approach1.java`](./Solution0932_BeautifulArray_Approach1.java)

```java
import java.util.*;

public class Solution0932_BeautifulArray_Approach1 {
    Map<Integer, int[]> memo;
    public int[] beautifulArray(int N) {
        memo = new HashMap();
        return f(N);
    }

    public int[] f(int N) {
        if (memo.containsKey(N))
            return memo.get(N);

        int[] ans = new int[N];
        if (N == 1) {
            ans[0] = 1;
        } else {
            int t = 0;
            for (int x: f((N+1)/2))  // odds
                ans[t++] = 2*x - 1;
            for (int x: f(N/2))  // evens
                ans[t++] = 2*x;
        }
        memo.put(N, ans);
        return ans;
    }
}
```

### 💡 Approach 2: Beats 100% 🔥 Divide & Conquer Approach! [Java, C++, JavaScript, Python] — [`Solution0932_BeautifulArray_Approach2.java`](./Solution0932_BeautifulArray_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem asks us to construct a **beautiful array** of size `n`.
An array is called **beautiful** if for every pair `i < j`, there is **no index `k`** such that:

**nums[k] * 2 = nums[i] + nums[j]**

In simple words, **no element should be the average of two other elements**.

Instead of checking this condition for every possible triple (which would be very slow), we can **build the array in a clever way so that this condition is automatically satisfied**.

A key observation is:

If an array `A` is beautiful, then the following arrays are also beautiful:

* **Odd transformation:** `2 * A[i] - 1`
* **Even transformation:** `2 * A[i]`

Why does this help?

* The **odd transformation** produces only odd numbers.
* The **even transformation** produces only even numbers.

Since an **odd number cannot be the average of two even numbers and vice versa**, combining these two groups preserves the beautiful property.

---

**Approach**

We solve the problem using **Divide and Conquer with recursion**.

**Step 1: Base Case**

If `n == 1`, the only beautiful array possible is:

---

**Step 2: Divide the Problem**

We divide the array into two parts:

1. **Odd part**
2. **Even part**

Sizes:

We recursively generate beautiful arrays for these sizes:

---

**Step 3: Transform the Values**

Now we transform the values to ensure one group contains **only odd numbers** and the other contains **only even numbers**.

For the **odd group**:

For the **even group**:

Now:

* `left` contains odd numbers
* `right` contains even numbers

---

**Step 4: Merge the Arrays**

Finally, we combine both arrays:

This ensures the final array:

* contains all numbers from `1` to `n`
* maintains the **beautiful array property**

---

**Example (n = 5)**

Recursively we build:

Transform:

Final beautiful array:

This satisfies the condition that **no element is the average of two others**.

---

**Complexity**

**Time complexity**

$$O(n \log n)$$

Each recursive call splits the problem roughly in half, and we perform `O(n)` work to transform and merge the arrays.

---

**Space complexity**

$$O(n)$$

Additional space is used to store the resulting arrays and recursion stack.

---

_Explanation source: [original post](https://leetcode.com/problems/beautiful-array/solutions/7634097/)_

```java
import java.util.*;

public class Solution0932_BeautifulArray_Approach2 {
    public int[] beautifulArray(int n) {
        if(n == 1){
            return new int[]{1};
        }

        int[] left = beautifulArray((n+1)/2);  // odd part
        int[] right = beautifulArray(n/2);     // even part

        for(int i = 0; i < left.length; i++){
            left[i] = 2 * left[i] - 1;
        }

        for(int i = 0; i < right.length; i++){
            right[i] = 2 * right[i];
        }

        int[] res = new int[n];

        for(int i = 0; i < left.length; i++){
            res[i] = left[i];
        }

        for(int i = 0; i < right.length; i++){
            res[i + left.length] = right[i];
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0932_BeautifulArray_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0932_beautiful_array/java/Solution0932_BeautifulArray_Approach1Test.java)
- [`Solution0932_BeautifulArray_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0932_beautiful_array/java/Solution0932_BeautifulArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
