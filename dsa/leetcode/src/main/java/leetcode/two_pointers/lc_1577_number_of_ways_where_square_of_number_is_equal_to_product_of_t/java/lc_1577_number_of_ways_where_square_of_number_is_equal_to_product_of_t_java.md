<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1577 — Number of Ways Where Square of Number Is Equal to Product of Two Numbers

### *Sliding Window & Two Pointers · Array, Hash Table, Math, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1577** | 🟡 Medium | Array, Hash Table, Math, Two Pointers | [`Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers.java`](./Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-where-square-of-number-is-equal-to-product-of-two-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two arrays of integers `nums1` and `nums2`, return the number of triplets formed (type 1 and type 2) under the following rules:

  * Type 1: Triplet (i, j, k) if `nums1[i]^2 == nums2[j] * nums2[k]` where `0 <= i < nums1.length` and `0 <= j < k < nums2.length`.
  * Type 2: Triplet (i, j, k) if `nums2[i]^2 == nums1[j] * nums1[k]` where `0 <= i < nums2.length` and `0 <= j < k < nums1.length`.



**Example 1:**
    
    
    **Input:** nums1 = [7,4], nums2 = [5,2,8,9]
    **Output:** 1
    **Explanation:** Type 1: (1, 1, 2), nums1[1]^2 = nums2[1] * nums2[2]. (4^2 = 2 * 8). 
    

**Example 2:**
    
    
    **Input:** nums1 = [1,1], nums2 = [1,1,1]
    **Output:** 9
    **Explanation:** All Triplets are valid, because 1^2 = 1 * 1.
    Type 1: (0,0,1), (0,0,2), (0,1,2), (1,0,1), (1,0,2), (1,1,2).  nums1[i]^2 = nums2[j] * nums2[k].
    Type 2: (0,0,1), (1,0,1), (2,0,1). nums2[i]^2 = nums1[j] * nums1[k].
    

**Example 3:**
    
    
    **Input:** nums1 = [7,7,8,3], nums2 = [1,2,9,7]
    **Output:** 2
    **Explanation:** There are 2 valid triplets.
    Type 1: (3,0,2).  nums1[3]^2 = nums2[0] * nums2[2].
    Type 2: (3,0,1).  nums2[3]^2 = nums1[0] * nums1[1].
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 1000`
  * `1 <= nums1[i], nums2[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: hashMap and counting | Java — [`Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers.java`](./Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**1. Store the value of num1*num1 from the first Array in a map.
2. Using two for loops generate all possible combination of num2 and check if the set contains those value.
3. If it contains add it to the sum and return it.**

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-where-square-of-number-is-equal-to-product-of-two-numbers/solutions/831722/)_

```java
import java.util.*;

public class Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers {
    public int numTriplets(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        Map<Long,Integer> mp1 = new HashMap<>();
        Map<Long,Integer> mp2 = new HashMap<>(); 
        for(int i=0;i<n1;i++){
            long sq = 1L * nums1[i] * nums1[i];
            int temp = mp1.getOrDefault(sq, 0);
            mp1.put(sq, temp + 1);
        }
        for(int i=0;i<n2;i++){
            long sq = 1L * nums2[i] * nums2[i];
            int temp = mp2.getOrDefault(sq, 0);
            mp2.put(sq, temp + 1);
        }
        int cnt=0;
        for(int i=0;i<n1-1;i++){
            for(int j=i+1;j<n1;j++){
                long prod = 1L * nums1[i] * nums1[j];
                cnt += mp2.getOrDefault(prod, 0);
            }
        }
        for(int i=0;i<n2-1;i++){
            for(int j=i+1;j<n2;j++){
                long prod = 1L * nums2[i] * nums2[j];
                cnt += mp1.getOrDefault(prod, 0);
            }
        }
        return cnt;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbersTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1577_number_of_ways_where_square_of_number_is_equal_to_product_of_t/java/Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
