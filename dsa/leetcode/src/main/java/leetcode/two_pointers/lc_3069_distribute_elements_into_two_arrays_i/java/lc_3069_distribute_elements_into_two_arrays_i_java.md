<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3069 — Distribute Elements Into Two Arrays I

### *Sliding Window & Two Pointers · Array, Two Pointers, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3069** | 🟢 Easy | Array, Two Pointers, Simulation | [`Solution3069_DistributeElementsIntoTwoArraysI_Approach1.java`](./Solution3069_DistributeElementsIntoTwoArraysI_Approach1.java) · [`Solution3069_DistributeElementsIntoTwoArraysI_Approach2.java`](./Solution3069_DistributeElementsIntoTwoArraysI_Approach2.java) · [`Solution3069_DistributeElementsIntoTwoArraysI_Approach3.java`](./Solution3069_DistributeElementsIntoTwoArraysI_Approach3.java) | [Open Problem](https://leetcode.com/problems/distribute-elements-into-two-arrays-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **1-indexed** array of **distinct** integers `nums` of length `n`.

You need to distribute all the elements of `nums` between two arrays `arr1` and `arr2` using `n` operations. In the first operation, append `nums[1]` to `arr1`. In the second operation, append `nums[2]` to `arr2`. Afterwards, in the `i^th` operation:

  * If the last element of `arr1` is**greater** than the last element of `arr2`, append `nums[i]` to `arr1`. Otherwise, append `nums[i]` to `arr2`.



The array `result` is formed by concatenating the arrays `arr1` and `arr2`. Concatenating two arrays appends the second to the end of the first; for example, concatenating `[1,2,3]` with `[4,5,6]` gives `[1,2,3,4,5,6]`.

Return _the array_ `result`.

**Example 1:**
    
    
    **Input:** nums = [2,1,3]
    **Output:** [2,3,1]
    **Explanation:** After the first 2 operations, arr1 = [2] and arr2 = [1].
    In the 3^rd operation, as the last element of arr1 is greater than the last element of arr2 (2 > 1), append nums[3] to arr1.
    After 3 operations, arr1 = [2,3] and arr2 = [1].
    Hence, the array result formed by concatenation is [2,3,1].
    

**Example 2:**
    
    
    **Input:** nums = [5,4,3,8]
    **Output:** [5,3,4,8]
    **Explanation:** After the first 2 operations, arr1 = [5] and arr2 = [4].
    In the 3^rd operation, as the last element of arr1 is greater than the last element of arr2 (5 > 4), append nums[3] to arr1, hence arr1 becomes [5,3].
    In the 4^th operation, as the last element of arr2 is greater than the last element of arr1 (4 > 3), append nums[4] to arr2, hence arr2 becomes [4,8].
    After 4 operations, arr1 = [5,3] and arr2 = [4,8].
    Hence, the array result formed by concatenation is [5,3,4,8].
    

**Constraints:**

  * `3 <= n <= 50`
  * `1 <= nums[i] <= 100`
  * All elements in `nums` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3069_DistributeElementsIntoTwoArraysI_Approach1.java`](./Solution3069_DistributeElementsIntoTwoArraysI_Approach1.java)

```java
import java.util.*;

public class Solution3069_DistributeElementsIntoTwoArraysI_Approach1 {

    public int[] resultArray(int[] nums) {
        int n = nums.length;
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();
        arr1.add(nums[0]);
        arr2.add(nums[1]);
        for (int i = 2; i < n; i++) {
            if (arr1.get(arr1.size() - 1) > arr2.get(arr2.size() - 1)) {
                arr1.add(nums[i]);
            } else {
                arr2.add(nums[i]);
            }
        }
        int[] res = new int[n];
        int idx = 0;
        for (int x : arr1) {
            res[idx++] = x;
        }
        for (int x : arr2) {
            res[idx++] = x;
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3069_DistributeElementsIntoTwoArraysI_Approach2.java`](./Solution3069_DistributeElementsIntoTwoArraysI_Approach2.java)

```java
import java.util.*;

public class Solution3069_DistributeElementsIntoTwoArraysI_Approach2 {

    public int[] resultArray(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        arr[0] = nums[0];
        arr[n - 1] = nums[1];
        int idx = 0,
            revIdx = n - 1;
        for (int i = 2; i < n; i++) {
            if (arr[idx] > arr[revIdx]) {
                arr[++idx] = nums[i];
            } else {
                arr[--revIdx] = nums[i];
            }
        }
        for (int l = revIdx, r = n - 1; l < r; l++, r--) {
            int tmp = arr[l];
            arr[l] = arr[r];
            arr[r] = tmp;
        }
        return arr;
    }
}
```

### 💡 Approach 3: 🧠 Simulation | Greedy Append | O(n) | Beats 100% | 0ms — [`Solution3069_DistributeElementsIntoTwoArraysI_Approach3.java`](./Solution3069_DistributeElementsIntoTwoArraysI_Approach3.java)

#### 📝 Explanation

**🧠 Simulation | Greedy Append | O(n)**

**Intuition**

This is a direct simulation — each element's destination depends only on the current last elements of `arr1` and `arr2`, so we just follow the rule exactly as stated: compare the two tails and append to whichever array is currently ahead.

**💡 Approach**

1. Seed `arr1` with `nums[0]` and `arr2` with `nums[1]`.
2. For every remaining element, compare the last elements of both arrays and append to the larger side.
3. Concatenate `arr1` followed by `arr2` to form the result.

**⏱️ Complexity**

$$
\boxed{\text{Time Complexity: } O(n) \qquad \text{Space Complexity: } O(n)}
$$

---

<div align="center">

</div>

_Explanation source: [original post](https://leetcode.com/problems/distribute-elements-into-two-arrays-i/solutions/8471222/)_

```java
import java.util.*;

public class Solution3069_DistributeElementsIntoTwoArraysI_Approach3 {
    public int[] resultArray(int[] nums) {
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();
        arr1.add(nums[0]);
        arr2.add(nums[1]);

        for (int i = 2; i < nums.length; i++) {
            int last1 = arr1.get(arr1.size() - 1);
            int last2 = arr2.get(arr2.size() - 1);
            if (last1 > last2) arr1.add(nums[i]);
            else arr2.add(nums[i]);
        }

        int[] res = new int[nums.length];
        int idx = 0;
        for (int x : arr1) res[idx++] = x;
        for (int x : arr2) res[idx++] = x;
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3069_DistributeElementsIntoTwoArraysI_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3069_distribute_elements_into_two_arrays_i/java/Solution3069_DistributeElementsIntoTwoArraysI_Approach1Test.java)
- [`Solution3069_DistributeElementsIntoTwoArraysI_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3069_distribute_elements_into_two_arrays_i/java/Solution3069_DistributeElementsIntoTwoArraysI_Approach2Test.java)
- [`Solution3069_DistributeElementsIntoTwoArraysI_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3069_distribute_elements_into_two_arrays_i/java/Solution3069_DistributeElementsIntoTwoArraysI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
