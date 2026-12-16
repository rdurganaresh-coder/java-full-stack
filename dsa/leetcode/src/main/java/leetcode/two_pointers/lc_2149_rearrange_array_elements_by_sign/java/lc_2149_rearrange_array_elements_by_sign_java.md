<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2149 — Rearrange Array Elements by Sign

### *Sliding Window & Two Pointers · Array, Two Pointers, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2149** | 🟡 Medium | Array, Two Pointers, Simulation | [`Solution2149_RearrangeArrayElementsBySign_Approach1.java`](./Solution2149_RearrangeArrayElementsBySign_Approach1.java) · [`Solution2149_RearrangeArrayElementsBySign_Approach2.java`](./Solution2149_RearrangeArrayElementsBySign_Approach2.java) | [Open Problem](https://leetcode.com/problems/rearrange-array-elements-by-sign/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of **even** length consisting of an **equal** number of positive and negative integers.

You should return the array of nums such that the array follows the given conditions:

  1. Every **consecutive pair** of integers have **opposite signs**.
  2. For all integers with the same sign, the **order** in which they were present in `nums` is **preserved**.
  3. The rearranged array begins with a positive integer.



Return _the modified array after rearranging the elements to satisfy the aforementioned conditions_.

**Example 1:**
    
    
    **Input:** nums = [3,1,-2,-5,2,-4]
    **Output:** [3,-2,1,-5,2,-4]
    **Explanation:**
    The positive integers in nums are [3,1,2]. The negative integers are [-2,-5,-4].
    The only possible way to rearrange them such that they satisfy all conditions is [3,-2,1,-5,2,-4].
    Other ways such as [1,-2,2,-5,3,-4], [3,1,2,-2,-5,-4], [-2,3,-5,1,-4,2] are incorrect because they do not satisfy one or more conditions.  
    

**Example 2:**
    
    
    **Input:** nums = [-1,1]
    **Output:** [1,-1]
    **Explanation:**
    1 is the only positive integer and -1 the only negative integer in nums.
    So nums is rearranged to [1,-1].
    

**Constraints:**

  * `2 <= nums.length <= 2 * 10^5`
  * `nums.length` is **even**
  * `1 <= |nums[i]| <= 10^5`
  * `nums` consists of **equal** number of positive and negative integers.



It is not required to do the modifications in-place.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2149_RearrangeArrayElementsBySign_Approach1.java`](./Solution2149_RearrangeArrayElementsBySign_Approach1.java)

```java
import java.util.*;

public class Solution2149_RearrangeArrayElementsBySign_Approach1 {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;

        // Initializing an answer array of size n
        int[] ans = new int[n];

        // Initializing two pointers to track even and 
        // odd indices for positive and negative integers respectively
        int posIndex = 0, negIndex = 1;

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                // Placing the positive integer at the 
                // desired index in ans and incrementing posIndex by 2
                ans[posIndex] = nums[i];
                posIndex += 2;
            } else {
                // Placing the negative integer at the 
                // desired index in ans and incrementing negIndex by 2
                ans[negIndex] = nums[i];
                negIndex += 2;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Interview Approach - Follow Up Question — [`Solution2149_RearrangeArrayElementsBySign_Approach2.java`](./Solution2149_RearrangeArrayElementsBySign_Approach2.java)

#### 📝 Explanation

Hi Everyone, Welcome back to our interview series !

_Explanation source: [original post](https://leetcode.com/problems/rearrange-array-elements-by-sign/solutions/4723827/)_

```java
import java.util.*;

public class Solution2149_RearrangeArrayElementsBySign_Approach2 {
    public int[] rearrangeArray(int[] nums) {
        List<Integer> pos = new ArrayList();
        List<Integer> neg = new ArrayList();
        
        for(int x: nums) {
            if(x >= 0) pos.add(x);
            else neg.add(x);
        }

        for(int i=0;i<nums.length;i++) {
            if(i%2 == 0) {
                nums[i] = pos.get(i/2);
            } else {
                nums[i] = neg.get(i/2);
            }
        }

        return nums;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2149_RearrangeArrayElementsBySign_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2149_rearrange_array_elements_by_sign/java/Solution2149_RearrangeArrayElementsBySign_Approach1Test.java)
- [`Solution2149_RearrangeArrayElementsBySign_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2149_rearrange_array_elements_by_sign/java/Solution2149_RearrangeArrayElementsBySign_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
