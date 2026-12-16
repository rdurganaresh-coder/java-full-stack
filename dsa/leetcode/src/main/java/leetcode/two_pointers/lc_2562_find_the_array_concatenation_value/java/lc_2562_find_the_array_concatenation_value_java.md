<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2562 — Find the Array Concatenation Value

### *Sliding Window & Two Pointers · Array, Two Pointers, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2562** | 🟢 Easy | Array, Two Pointers, Simulation | [`Solution2562_FindTheArrayConcatenationValue.java`](./Solution2562_FindTheArrayConcatenationValue.java) | [Open Problem](https://leetcode.com/problems/find-the-array-concatenation-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

The **concatenation** of two numbers is the number formed by concatenating their numerals.

  * For example, the concatenation of `15`, `49` is `1549`.



The **concatenation value** of `nums` is initially equal to `0`. Perform this operation until `nums` becomes empty:

  * If `nums` has a size greater than one, add the value of the concatenation of the first and the last element to the **concatenation value** of `nums`, and remove those two elements from `nums`. For example, if the `nums` was `[1, 2, 4, 5, 6]`, add 16 to the `concatenation value`.
  * If only one element exists in `nums`, add its value to the **concatenation value** of `nums`, then remove it.



Return _the concatenation value of`nums`_.

**Example 1:**
    
    
    **Input:** nums = [7,52,2,4]
    **Output:** 596
    **Explanation:** Before performing any operation, nums is [7,52,2,4] and concatenation value is 0.
     - In the first operation:
    We pick the first element, 7, and the last element, 4.
    Their concatenation is 74, and we add it to the concatenation value, so it becomes equal to 74.
    Then we delete them from nums, so nums becomes equal to [52,2].
     - In the second operation:
    We pick the first element, 52, and the last element, 2.
    Their concatenation is 522, and we add it to the concatenation value, so it becomes equal to 596.
    Then we delete them from the nums, so nums becomes empty.
    Since the concatenation value is 596 so the answer is 596.
    

**Example 2:**
    
    
    **Input:** nums = [5,14,13,8,12]
    **Output:** 673
    **Explanation:** Before performing any operation, nums is [5,14,13,8,12] and concatenation value is 0.
     - In the first operation:
    We pick the first element, 5, and the last element, 12.
    Their concatenation is 512, and we add it to the concatenation value, so it becomes equal to 512.
    Then we delete them from the nums, so nums becomes equal to [14,13,8].
     - In the second operation:
    We pick the first element, 14, and the last element, 8.
    Their concatenation is 148, and we add it to the concatenation value, so it becomes equal to 660.
    Then we delete them from the nums, so nums becomes equal to [13].
     - In the third operation:
    nums has only one element, so we pick 13 and add it to the concatenation value, so it becomes equal to 673.
    Then we delete it from nums, so nums become empty.
    Since the concatenation value is 673 so the answer is 673.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Java || Two Pointers || CF — [`Solution2562_FindTheArrayConcatenationValue.java`](./Solution2562_FindTheArrayConcatenationValue.java)

#### 📝 Explanation

**Approach**

**We use a two-pointer technique (with pointers l and r) to compute the concatenation value of an array efficiently**

**Initialization**

The left pointer (l) is initialized to the start of the array (0), and the right pointer (r) is initialized to the end of the array (nums.length - 1)

A variable con is initialized to 0 to store the cumulative concatenation value

**Two-Pointer Traversal**

The pointers l and r move toward each other while processing elements at both ends of the array

- If the two pointers meet (l == r), it means there is a single middle element remaining in the array.

1. Add the value directly to con
2. Break out of the loop, as all elements have been processed

- If the two pointers do not meet:

1. Convert the values at nums[l] and nums[r] into strings
2. Concatenate the two string values (nums[l] + nums[r])
3. Convert the concatenated string back to an integer and add it to con

After processing a pair of elements, increment the left pointer (l++) and decrement the right pointer (r--)

_Explanation source: [original post](https://leetcode.com/problems/find-the-array-concatenation-value/solutions/6320384/)_

```java
import java.util.*;

public class Solution2562_FindTheArrayConcatenationValue {
    public long findTheArrayConcVal(int[] nums) {
        int l = 0; 
        int r = nums.length - 1; 
        long con = 0; 
        String temp="";
        
        while (l <= r) {
            if (l == r) {
                temp=String.valueOf(nums[l]);
            }
            else{
                temp = String.valueOf(nums[l]) + String.valueOf(nums[r]);
            }
            
            con += Integer.parseInt(temp);
            

            l++;
            r--;
        }
        return con;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2562_FindTheArrayConcatenationValueTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2562_find_the_array_concatenation_value/java/Solution2562_FindTheArrayConcatenationValueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
