<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #287 — Find the Duplicate Number

### *Binary Search · Array, Two Pointers, Binary Search, Bit Manipulation, Pigeonhole Principle, Floyd's Cycle Finding Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#287** | 🟡 Medium | Array, Two Pointers, Binary Search, Bit Manipulation, Pigeonhole Principle, Floyd's Cycle Finding Algorithm | [`Solution0287_FindTheDuplicateNumber_Approach1.java`](./Solution0287_FindTheDuplicateNumber_Approach1.java) · [`Solution0287_FindTheDuplicateNumber_Approach2.java`](./Solution0287_FindTheDuplicateNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-duplicate-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums` containing `n + 1` integers where each integer is in the range `[1, n]` inclusive.

There is only **one repeated number** in `nums`, return _this repeated number_.

You must solve the problem **without** modifying the array `nums` and using only constant extra space.

**Example 1:**
    
    
    **Input:** nums = [1,3,4,2,2]
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** nums = [3,1,3,4,2]
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** nums = [3,3,3,3,3]
    **Output:** 3

**Constraints:**

  * `1 <= n <= 10^5`
  * `nums.length == n + 1`
  * `1 <= nums[i] <= n`
  * All the integers in `nums` appear only **once** except for **precisely one integer** which appears **two or more** times.



**Follow up:**

  * How can we prove that at least one duplicate number must exist in `nums`?
  * Can you solve the problem in linear runtime complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: Interview Approach | 7 Approaches — [`Solution0287_FindTheDuplicateNumber_Approach1.java`](./Solution0287_FindTheDuplicateNumber_Approach1.java)

#### 📝 Explanation

**1. Brute Force ( TLE )**

Time Complexity: O(n^2)
Space Complexity: O(1)

**2. Sort the array and check adjacent elements**

Time Complexity: O(n*logn)
Space Complexity: O(1)

**3. Using HashSet to store visited nodes**

Time Complexity: O(n)
Space Complexity: O(n)

**4. Using boolean array**

Time Complexity: O(n)
Space Complexity: O(n)

**5. Mark visited element negative**

Time Complexity: O(n)
Space Complexity: O(1)

**6. Using Mod ( 1e5 + 1 )**

Time Complexity: O(n)
Space Complexity: O(1)

**7. Hare & Tortoise Method**

Time Complexity: O(n)
Space Complexity: O(1)

If you have come so far, don't forget to smile !

_Explanation source: [original post](https://leetcode.com/problems/find-the-duplicate-number/solutions/4916443/)_

```java
import java.util.*;

public class Solution0287_FindTheDuplicateNumber_Approach1 {
    public int findDuplicate(int[] nums) {
        for(int i=0;i<nums.length;i++)
            for(int j=i+1;j<nums.length;j++)
                if(nums[i] == nums[j]) return nums[i];
        return -1;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0287_FindTheDuplicateNumber_Approach2.java`](./Solution0287_FindTheDuplicateNumber_Approach2.java)

```java
import java.util.*;

//Fast and slow pointer approach
// Time Complexity: O(n)
// Space Complexity: O(1)

public class Solution0287_FindTheDuplicateNumber_Approach2 {
    public int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 0;

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        }

        while (slow != fast);

        int slow2 = 0;

        do {
            slow = nums[slow];
            slow2 = nums[slow2];
        }

        while (slow != slow2);

        return slow2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0287_FindTheDuplicateNumber_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0287_find_the_duplicate_number/java/Solution0287_FindTheDuplicateNumber_Approach1Test.java)
- [`Solution0287_FindTheDuplicateNumber_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0287_find_the_duplicate_number/java/Solution0287_FindTheDuplicateNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
