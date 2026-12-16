<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2874 — Maximum Value of an Ordered Triplet II

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2874** | 🟡 Medium | Array, Prefix Sum | [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1.java`](./Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1.java) · [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2.java`](./Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2.java) · [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3.java`](./Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-value-of-an-ordered-triplet-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

Return _**the maximum value over all triplets of indices**_ `(i, j, k)` _such that_ `i < j < k` _._ If all such triplets have a negative value, return `0`.

The **value of a triplet of indices** `(i, j, k)` is equal to `(nums[i] - nums[j]) * nums[k]`.

**Example 1:**
    
    
    **Input:** nums = [12,6,1,2,7]
    **Output:** 77
    **Explanation:** The value of the triplet (0, 2, 4) is (nums[0] - nums[2]) * nums[4] = 77.
    It can be shown that there are no ordered triplets of indices with a value greater than 77. 
    

**Example 2:**
    
    
    **Input:** nums = [1,10,3,4,19]
    **Output:** 133
    **Explanation:** The value of the triplet (1, 2, 4) is (nums[1] - nums[2]) * nums[4] = 133.
    It can be shown that there are no ordered triplets of indices with a value greater than 133.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 0
    **Explanation:** The only ordered triplet of indices (0, 1, 2) has a negative value of (nums[0] - nums[1]) * nums[2] = -3. Hence, the answer would be 0.
    

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1.java`](./Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1.java)

```java
import java.util.*;

public class Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1 {

    public long maximumTripletValue(int[] nums) {
        int n = nums.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], nums[i - 1]);
            rightMax[n - 1 - i] = Math.max(rightMax[n - i], nums[n - i]);
        }
        long res = 0;
        for (int j = 1; j < n - 1; j++) {
            res = Math.max(res, (long) (leftMax[j] - nums[j]) * rightMax[j]);
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2.java`](./Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2.java)

```java
import java.util.*;

public class Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2 {

    public long maximumTripletValue(int[] nums) {
        int n = nums.length;
        long res = 0, imax = 0, dmax = 0;
        for (int k = 0; k < n; k++) {
            res = Math.max(res, dmax * nums[k]);
            dmax = Math.max(dmax, imax - nums[k]);
            imax = Math.max(imax, nums[k]);
        }
        return res;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3.java`](./Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3.java)

#### 📝 Explanation

-----

------

**Intuition**

The problem requires us to find the maximum triplet value in a list, where the triplet consists of three elements such that their computed value is maximized. The idea is to use precomputed prefix and suffix arrays to track the maximum values on the left and right sides of each element.

**Approach**

1. **Precompute left maximums:**
   - Create an array `leftMax` where `leftMax[i]` stores the maximum element from `nums[0]` to `nums[i]`.

2. **Precompute right maximums:**
   - Create an array `rightMax` where `rightMax[i]` stores the maximum element from `nums[i]` to `nums[n-1]`.

3. **Iterate through the middle elements:**
   - For each middle element `nums[i]`, find the maximum value triplet using `leftMax[i-1] - nums[i] * rightMax[i+1]`.

4. **Update the result:**
   - Keep track of the maximum computed value.

**Complexity**

- **Time complexity:** \(O(n)\)
  - We traverse the array three times, which is linear in time.

- **Space complexity:** \(O(n)\)
  - Two additional arrays (`leftMax` and `rightMax`) are used.

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-of-an-ordered-triplet-ii/solutions/6609149/)_

```java
import java.util.*;

public class Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3 {
    public long maximumTripletValue(int[] nums) {
        int n = nums.length;
        if (n < 3) return 0;

        int[] leftMax = new int[n];
        leftMax[0] = nums[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], nums[i]);
        }

        int[] rightMax = new int[n];
        rightMax[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], nums[i]);
        }

        long ans = 0;  
        for (int i = 1; i < n - 1; i++) {
            int left = leftMax[i - 1];
            int right = rightMax[i + 1];
            ans = Math.max(ans, (long)(left - nums[i]) * right); 
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2874_maximum_value_of_an_ordered_triplet_ii/java/Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1Test.java)
- [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2874_maximum_value_of_an_ordered_triplet_ii/java/Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2Test.java)
- [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2874_maximum_value_of_an_ordered_triplet_ii/java/Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
