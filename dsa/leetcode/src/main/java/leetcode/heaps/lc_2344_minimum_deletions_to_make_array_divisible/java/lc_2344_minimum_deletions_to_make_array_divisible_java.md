<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2344 — Minimum Deletions to Make Array Divisible

### *Heaps & Priority Queues · Array, Math, Sorting, Heap (Priority Queue), Number Theory, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2344** | 🔴 Hard | Array, Math, Sorting, Heap (Priority Queue), Number Theory, Euclidean Algorithm, Greatest Common Divisor | [`Solution2344_MinimumDeletionsToMakeArrayDivisible.java`](./Solution2344_MinimumDeletionsToMakeArrayDivisible.java) | [Open Problem](https://leetcode.com/problems/minimum-deletions-to-make-array-divisible/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integer arrays `nums` and `numsDivide`. You can delete any number of elements from `nums`.

Return _the**minimum** number of deletions such that the **smallest** element in _`nums` _**divides** all the elements of _`numsDivide`. If this is not possible, return `-1`.

Note that an integer `x` divides `y` if `y % x == 0`.

**Example 1:**
    
    
    **Input:** nums = [2,3,2,4,3], numsDivide = [9,6,9,3,15]
    **Output:** 2
    **Explanation:** 
    The smallest element in [2,3,2,4,3] is 2, which does not divide all the elements of numsDivide.
    We use 2 deletions to delete the elements in nums that are equal to 2 which makes nums = [3,4,3].
    The smallest element in [3,4,3] is 3, which divides all the elements of numsDivide.
    It can be shown that 2 is the minimum number of deletions needed.
    

**Example 2:**
    
    
    **Input:** nums = [4,3,6], numsDivide = [8,2,6,10]
    **Output:** -1
    **Explanation:** 
    We want the smallest element in nums to divide all the elements of numsDivide.
    There is no way to delete elements from nums to allow this.

**Constraints:**

  * `1 <= nums.length, numsDivide.length <= 10^5`
  * `1 <= nums[i], numsDivide[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java Solution  — [`Solution2344_MinimumDeletionsToMakeArrayDivisible.java`](./Solution2344_MinimumDeletionsToMakeArrayDivisible.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Brute Force :-**

    public int minOperations(int[] nums, int[] numsDivide) {
        Arrays.sort(nums);

        int count = 0;

        for(int i = 0;i<nums.length;i++){

            if(divisible(numsDivide,nums[i])) return count;
            else
            count++;

        }

        return -1;
    }

    public boolean divisible(int[] nums,int min){

        for(int num:nums){
            if(num%min != 0) return false;
        }

        return true;
    }

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-to-make-array-divisible/solutions/6577680/)_

```java
import java.util.*;

public class Solution2344_MinimumDeletionsToMakeArrayDivisible {
    public int minOperations(int[] nums, int[] numsDivide) {
        Arrays.sort(nums);  

        int gcd = numsDivide[0];  
        for (int num : numsDivide) {
            gcd = gcd(gcd, num);  
        }

     
        for (int i = 0; i < nums.length; i++) {
            if (gcd % nums[i] == 0) {
                return i;
            }
        }

        return -1; 
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2344_MinimumDeletionsToMakeArrayDivisibleTest.java`](../../../../../../test/java/leetcode/heaps/lc_2344_minimum_deletions_to_make_array_divisible/java/Solution2344_MinimumDeletionsToMakeArrayDivisibleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
