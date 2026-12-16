<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2148 — Count Elements With Strictly Smaller and Greater Elements

### *Arrays, Hashing & Greedy · Array, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2148** | 🟢 Easy | Array, Sorting, Counting | [`Solution2148_CountElementsWithStrictlySmallerAndGreaterElements.java`](./Solution2148_CountElementsWithStrictlySmallerAndGreaterElements.java) | [Open Problem](https://leetcode.com/problems/count-elements-with-strictly-smaller-and-greater-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _the number of elements that have**both** a strictly smaller and a strictly greater element appear in _`nums`.

**Example 1:**
    
    
    **Input:** nums = [11,7,2,15]
    **Output:** 2
    **Explanation:** The element 7 has the element 2 strictly smaller than it and the element 11 strictly greater than it.
    Element 11 has element 7 strictly smaller than it and element 15 strictly greater than it.
    In total there are 2 elements having both a strictly smaller and a strictly greater element appear in nums.
    

**Example 2:**
    
    
    **Input:** nums = [-3,3,3,90]
    **Output:** 2
    **Explanation:** The element 3 has the element -3 strictly smaller than it and the element 90 strictly greater than it.
    Since there are two elements with the value 3, in total there are 2 elements having both a strictly smaller and a strictly greater element appear in nums.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `-10^5 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Java ✅| Easisest Solution🔥🔥✅💯 — [`Solution2148_CountElementsWithStrictlySmallerAndGreaterElements.java`](./Solution2148_CountElementsWithStrictlySmallerAndGreaterElements.java)

#### 📝 Explanation

**I will explain step by step.ok.**

1.first sort the array by Arrays.sort(nums)

2.store size of nums array in n

3.if size of array is less than three means there is no any element having greater and smaller element than that no. so,return zero

4.use for loop from 1 to n-1(exclusive)
check whether nums[i] is greater than nums[0] as well as it is less than nums[n-1] then count++

5.outside for loop print count

_Explanation source: [original post](https://leetcode.com/problems/count-elements-with-strictly-smaller-and-greater-elements/solutions/6274823/)_

```java
import java.util.*;

public class Solution2148_CountElementsWithStrictlySmallerAndGreaterElements {
    public int countElements(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        
        if (n < 3) return 0;
        
        int count = 0;        
        for (int i = 1; i < n - 1; i++) {
            if (nums[i] > nums[0] && nums[i] < nums[n - 1]) {
                count++;
            }
        }
        
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2148_CountElementsWithStrictlySmallerAndGreaterElementsTest.java`](../../../../../../test/java/leetcode/arrays/lc_2148_count_elements_with_strictly_smaller_and_greater_elements/java/Solution2148_CountElementsWithStrictlySmallerAndGreaterElementsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
