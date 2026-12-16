<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1846 — Maximum Element After Decreasing and Rearranging

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1846** | 🟡 Medium | Array, Greedy, Sorting | [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1.java`](./Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1.java) · [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2.java`](./Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2.java) · [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3.java`](./Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-element-after-decreasing-and-rearranging/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of positive integers `arr`. Perform some operations (possibly none) on `arr` so that it satisfies these conditions:

  * The value of the **first** element in `arr` must be `1`.
  * The absolute difference between any 2 adjacent elements must be **less than or equal to**`1`. In other words, `abs(arr[i] - arr[i - 1]) <= 1` for each `i` where `1 <= i < arr.length` (**0-indexed**). `abs(x)` is the absolute value of `x`.



There are 2 types of operations that you can perform any number of times:

  * **Decrease** the value of any element of `arr` to a **smaller positive integer**.
  * **Rearrange** the elements of `arr` to be in any order.



Return _the**maximum** possible value of an element in _`arr` _after performing the operations to satisfy the conditions_.

**Example 1:**
    
    
    **Input:** arr = [2,2,1,2,1]
    **Output:** 2
    **Explanation:** 
    We can satisfy the conditions by rearranging arr so it becomes [1,2,2,2,1].
    The largest element in arr is 2.
    

**Example 2:**
    
    
    **Input:** arr = [100,1,1000]
    **Output:** 3
    **Explanation:** 
    One possible way to satisfy the conditions is by doing the following:
    1. Rearrange arr so it becomes [1,100,1000].
    2. Decrease the value of the second element to 2.
    3. Decrease the value of the third element to 3.
    Now arr = [1,2,3], which satisfies the conditions.
    The largest element in arr is 3.
    

**Example 3:**
    
    
    **Input:** arr = [1,2,3,4,5]
    **Output:** 5
    **Explanation:** The array already satisfies the conditions, and the largest element is 5.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1.java`](./Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1.java)

```java
import java.util.*;

public class Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1 {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        Arrays.sort(arr);
        int ans = 1;
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] >= ans + 1) {
                ans++;
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2.java`](./Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2.java)

```java
import java.util.*;

public class Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2 {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        int n = arr.length;
        int[] counts = new int[n + 1];
        
        for (int num : arr) {
            counts[Math.min(num, n)]++;
        }
        
        int ans = 1;
        for (int num = 2; num <= n; num++) {
            ans = Math.min(ans + counts[num], num);
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: 3ms | Beats 94.63% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3.java`](./Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3.java)

#### 📝 Explanation

---

**Approach**

First, I sort the array in increasing order.

Then I set the first element to `1` because the problem requires it.

Now I go through the remaining elements one by one.

For each element, there are two possibilities:

* If it is already small enough, I keep it.
* If it is too large, I decrease it to `previous + 1`.

So the new value becomes:

`arr[i] = min(arr[i], arr[i - 1] + 1)`

This guarantees two things:

* The array always satisfies the adjacent difference condition.
* Every element is as large as possible, so the last element becomes the maximum possible answer.

Finally, I return the last element of the array.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-element-after-decreasing-and-rearranging/solutions/8362298/)_

```java
import java.util.*;

public class Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3 {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {

        Arrays.sort(arr);

        arr[0] = 1;

        for (int i = 1; i < arr.length; i++) {

            arr[i] = Math.min(arr[i], arr[i - 1] + 1);
        }

        return arr[arr.length - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1846_maximum_element_after_decreasing_and_rearranging/java/Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1Test.java)
- [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1846_maximum_element_after_decreasing_and_rearranging/java/Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2Test.java)
- [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1846_maximum_element_after_decreasing_and_rearranging/java/Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
