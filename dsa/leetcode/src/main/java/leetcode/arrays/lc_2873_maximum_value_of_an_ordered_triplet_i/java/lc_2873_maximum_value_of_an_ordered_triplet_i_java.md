<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2873 — Maximum Value of an Ordered Triplet I

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2873** | 🟢 Easy | Array, Prefix Sum | [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach1.java`](./Solution2873_MaximumValueOfAnOrderedTripletI_Approach1.java) · [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach2.java`](./Solution2873_MaximumValueOfAnOrderedTripletI_Approach2.java) · [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach3.java`](./Solution2873_MaximumValueOfAnOrderedTripletI_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-value-of-an-ordered-triplet-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

Return _**the maximum value over all triplets of indices**_ `(i, j, k)` _such that_ `i < j < k`. If all such triplets have a negative value, return `0`.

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

  * `3 <= nums.length <= 100`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach1.java`](./Solution2873_MaximumValueOfAnOrderedTripletI_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**🐢 Brute Force → O(n^3)**

- This is the simplest approach using 3 nested loops and traversing through all possible triplets.
- **Time Complexity:** $$O(n^3)$$
- **Space Complexity:** $$O(1)$$

**📝 Implementation**

---
**💡 One Pass → O(n)**

- Here as we keep traversing the array we store,
    - The value of the largest element we've meet so far.
    - The largest difference between any two elements we've found so far.
    - Using these two we can calculate the largest triplet value and return it.
- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(1)$$

**✅ How does this ensure i < j < k**

- As we're traversing through the array in one pass, so every element that we encounter is larger from the last element that we've encountered i.e the indexes keep increasing from left to right, so $$i < j < k$$ is already maintained by the ordering of our statements  and we do not need to check for it separately.

**🤔 Why is the order of statements important?**

- So in order to maintain $$i < j < k$$, you need to perform the multiplication operation first.
- If you update `maxElement` first and it becomes `nums[j]`, then when you check for the largest triplet using `nums[j]`, you're basically using the same number for both `j` and `k` conditions. This violates the index order condition and leads to $$j == k$$ & therefore the incorrect solution.

**💻 Implementation**

---
**Similar Questions You Can Try**

1. [Best Time to buy and sell stocks 1](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-i/description/)
2. [Best time to buy and sell stocks 2](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/description/)
3. [Gas station](https://leetcode.com/problems/gas-station/)
4. [Jump Game 1](https://leetcode.com/problems/jump-game/description/)
5. [Jump Game 2](https://leetcode.com/problems/jump-game-ii/description/)
6. [Candy](https://leetcode.com/problems/candy/)

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-of-an-ordered-triplet-i/solutions/6605475/)_

```java
import java.util.*;

public class Solution2873_MaximumValueOfAnOrderedTripletI_Approach1 {

    public long maximumTripletValue(int[] nums) {
        int n = nums.length;
        long res = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    res = Math.max(res, (long) (nums[i] - nums[j]) * nums[k]);
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach2.java`](./Solution2873_MaximumValueOfAnOrderedTripletI_Approach2.java)

```java
import java.util.*;

public class Solution2873_MaximumValueOfAnOrderedTripletI_Approach2 {

    public long maximumTripletValue(int[] nums) {
        int n = nums.length;
        long res = 0;
        for (int k = 2; k < n; k++) {
            int maxPrefix = nums[0];
            for (int j = 1; j < k; j++) {
                res = Math.max(res, (long) (maxPrefix - nums[j]) * nums[k]);
                maxPrefix = Math.max(maxPrefix, nums[j]);
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach3.java`](./Solution2873_MaximumValueOfAnOrderedTripletI_Approach3.java)

```java
import java.util.*;

public class Solution2873_MaximumValueOfAnOrderedTripletI_Approach3 {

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

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2873_maximum_value_of_an_ordered_triplet_i/java/Solution2873_MaximumValueOfAnOrderedTripletI_Approach1Test.java)
- [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2873_maximum_value_of_an_ordered_triplet_i/java/Solution2873_MaximumValueOfAnOrderedTripletI_Approach2Test.java)
- [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2873_maximum_value_of_an_ordered_triplet_i/java/Solution2873_MaximumValueOfAnOrderedTripletI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
