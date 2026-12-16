<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2354 — Number of Excellent Pairs

### *Binary Search · Array, Hash Table, Binary Search, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2354** | 🔴 Hard | Array, Hash Table, Binary Search, Bit Manipulation | [`Solution2354_NumberOfExcellentPairs.java`](./Solution2354_NumberOfExcellentPairs.java) | [Open Problem](https://leetcode.com/problems/number-of-excellent-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** positive integer array `nums` and a positive integer `k`.

A pair of numbers `(num1, num2)` is called **excellent** if the following conditions are satisfied:

  * **Both** the numbers `num1` and `num2` exist in the array `nums`.
  * The sum of the number of set bits in `num1 OR num2` and `num1 AND num2` is greater than or equal to `k`, where `OR` is the bitwise **OR** operation and `AND` is the bitwise **AND** operation.



Return _the number of**distinct** excellent pairs_.

Two pairs `(a, b)` and `(c, d)` are considered distinct if either `a != c` or `b != d`. For example, `(1, 2)` and `(2, 1)` are distinct.

**Note** that a pair `(num1, num2)` such that `num1 == num2` can also be excellent if you have at least **one** occurrence of `num1` in the array.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,1], k = 3
    **Output:** 5
    **Explanation:** The excellent pairs are the following:
    - (3, 3). (3 AND 3) and (3 OR 3) are both equal to (11) in binary. The total number of set bits is 2 + 2 = 4, which is greater than or equal to k = 3.
    - (2, 3) and (3, 2). (2 AND 3) is equal to (10) in binary, and (2 OR 3) is equal to (11) in binary. The total number of set bits is 1 + 2 = 3.
    - (1, 3) and (3, 1). (1 AND 3) is equal to (01) in binary, and (1 OR 3) is equal to (11) in binary. The total number of set bits is 1 + 2 = 3.
    So the number of excellent pairs is 5.

**Example 2:**
    
    
    **Input:** nums = [5,1,1], k = 10
    **Output:** 0
    **Explanation:** There are no excellent pairs for this array.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 60`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java Solution  — [`Solution2354_NumberOfExcellentPairs.java`](./Solution2354_NumberOfExcellentPairs.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
bit manupulation | prefix sum | Hashset

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(N)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(N)

_Explanation source: [original post](https://leetcode.com/problems/number-of-excellent-pairs/solutions/7281275/)_

```java
import java.util.*;

public class Solution2354_NumberOfExcellentPairs {
    public long countExcellentPairs(int[] nums, int k) {
        int n=nums.length;
        int []bits=new int[32];
        Set<Integer> set=new HashSet<>();
          for(int i=0;i<n;i++){
            set.add(nums[i]);
        }

        for(int num:set){
            int x=setBits(num);
            bits[x]++;
           
        }
        
        for(int i=1;i<32;i++){
            bits[i]+=bits[i-1];

        }
        long total=(long)bits[31];
     
        long ans=0;
        for(int num:set){
            int x=setBits(num);
            int y=k-x;
            long sum=total;
            if(y>0 && y<32){
                sum=total-bits[y-1];

            }
            if(y>31)  sum=0;
           
            ans=ans+sum;
       

        }
        return ans;
    }
    public int setBits(int num){
        int x=num;
        int i=0;
        while(num>0){
            i += (num & 1);
            num=num>>1;
        }
        return i;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2354_NumberOfExcellentPairsTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2354_number_of_excellent_pairs/java/Solution2354_NumberOfExcellentPairsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
