<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #665 — Non-decreasing Array

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#665** | 🟡 Medium | Array | [`Solution0665_NonDecreasingArray.java`](./Solution0665_NonDecreasingArray.java) | [Open Problem](https://leetcode.com/problems/non-decreasing-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` with `n` integers, your task is to check if it could become non-decreasing by modifying **at most one element**.

We define an array is non-decreasing if `nums[i] <= nums[i + 1]` holds for every `i` (**0-based**) such that (`0 <= i <= n - 2`).

**Example 1:**
    
    
    **Input:** nums = [4,2,3]
    **Output:** true
    **Explanation:** You could modify the first 4 to 1 to get a non-decreasing array.
    

**Example 2:**
    
    
    **Input:** nums = [4,2,1]
    **Output:** false
    **Explanation:** You cannot get a non-decreasing array by modifying at most one element.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^4`
  * `-10^5 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0665_NonDecreasingArray.java`](./Solution0665_NonDecreasingArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

This problem seems easy at first read. If we iterate through the nums array (**N**), count the number of instances in which an element is lower than the one preceeding (**err**), and then see that count go above **1**, then we should be able to **return false**. The problem becomes more difficult, however, once we realize that we\'re allowed to modify one element, which will naturally impact its relationship with the surrounding elements.

With that in mind, we can think of the different possible scenarios faced when we find an incidence of decreasing value. Consider the base scenario, with **N[i-1] = a** and **N[i] = b**:

In this base scenario, we can see that there are two ways to fix this decrease, either by decreasing **N[i-1]** to **b** or by increasing **N[i]** to **a**. But which one is better? To answer that, we\'ll have to observe the surrounding elements (**N[i-2]** and **N[i+1]**).

Right away, we can see that there are three possible scenarios for each of the surrounding elements. They can either be larger than **a** (**x >= a**), in between **a** and **b** (**b < y < a**) or smaller than **b** (**z <= b**):

Scenarios **XAB** and **ABZ** can quickly be determined to trigger a **return** of **false** because in both cases the **err** count will increment to **2**:

Things get more complicated, however, once the values are staggered. In the case of **ZABX**, we can _either_ move **a** down or **b** up in order to achieve increasing values, while in **YABX** we can _only_ move **b** up and in **ZABY** we can _only_ move **a** down:

In the final scenario, **YABY**, there is no possible way to fix the array with one modification, even though there\'s only one initial incidence of a descending value:

With this all in mind, we can write our function to **return false** if we see **err > 1** or if we see the **YABY** scenario. If we reach the end without triggering either condition, we can **return true**.

 - _**Time Complexity: O(N)** where N is the length of N_
 - _**Space Complexity: O(1)** with no modification of inputs_

---

**Implementation**

There are only minor differences in the code of all four languages.

---

**Javascript Code**

The best result for the code below is **84ms / 40.9MB** (beats 91% / 90%).

---

**Python Code**

The best result for the code below is **172ms / 15.1MB** (beats 96% / 99%).

---

**Java Code**

The best result for the code below is **0ms / 39.9MB** (beats 100% / 91%).

---

**C++ Code**

The best result for the code below is **16ms / 26.8MB** (beats 98% / 100%).

_Explanation source: [original post](https://leetcode.com/problems/non-decreasing-array/solutions/1190763/)_

```java
import java.util.*;

public class Solution0665_NonDecreasingArray {
    public boolean checkPossibility(int[] nums) {
        boolean changed = false;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] <= nums[i+1])
                continue;
            if (changed)
                return false;

            if (i == 0 || nums[i+1] >= nums[i-1])
                nums[i] = nums[i+1];
            else
                nums[i+1] = nums[i];
            
            changed = true;
        } 

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0665_NonDecreasingArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_0665_non_decreasing_array/java/Solution0665_NonDecreasingArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
