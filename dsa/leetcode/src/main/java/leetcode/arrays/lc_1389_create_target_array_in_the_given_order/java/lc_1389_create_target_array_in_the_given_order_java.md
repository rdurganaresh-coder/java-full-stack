<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1389 — Create Target Array in the Given Order

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1389** | 🟢 Easy | Array, Simulation | [`Solution1389_CreateTargetArrayInTheGivenOrder.java`](./Solution1389_CreateTargetArrayInTheGivenOrder.java) | [Open Problem](https://leetcode.com/problems/create-target-array-in-the-given-order/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two arrays of integers `nums` and `index`. Your task is to create _target_ array under the following rules:

  * Initially _target_ array is empty.
  * From left to right read nums[i] and index[i], insert at index `index[i]` the value `nums[i]` in  _target_ array.
  * Repeat the previous step until there are no elements to read in `nums` and `index.`



Return the _target_ array.

It is guaranteed that the insertion operations will be valid.

**Example 1:**
    
    
    **Input:** nums = [0,1,2,3,4], index = [0,1,2,2,1]
    **Output:** [0,4,1,3,2]
    **Explanation:**
    nums       index     target
    0            0        [0]
    1            1        [0,1]
    2            2        [0,1,2]
    3            2        [0,1,3,2]
    4            1        [0,4,1,3,2]
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,0], index = [0,1,2,3,0]
    **Output:** [0,1,2,3,4]
    **Explanation:**
    nums       index     target
    1            0        [1]
    2            1        [1,2]
    3            2        [1,2,3]
    4            3        [1,2,3,4]
    0            0        [0,1,2,3,4]
    

**Example 3:**
    
    
    **Input:** nums = [1], index = [0]
    **Output:** [1]
    

**Constraints:**

  * `1 <= nums.length, index.length <= 100`
  * `nums.length == index.length`
  * `0 <= nums[i] <= 100`
  * `0 <= index[i] <= i`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1389_CreateTargetArrayInTheGivenOrder.java`](./Solution1389_CreateTargetArrayInTheGivenOrder.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

1. **Initialize an ArrayList:**
   - Start by creating an empty `ArrayList` of integers named `list`. This dynamic array will help in inserting elements at specific positions efficiently.

2. **Iterate through the `nums` and `index` arrays:**
   - Loop through each element of the `nums` and `index` arrays simultaneously using a for loop.

3. **Insert elements at specific positions:**
   - During each iteration, use the `add(int index, E element)` method of the `ArrayList` to insert the element from the `nums` array into the `list` at the position specified by the corresponding element in the `index` array.
   - This insertion is done as `list.add(index[i], nums[i])`.

4. **Convert the `ArrayList` to an array:**
   - Once all elements are inserted into the `list`, initialize an integer array `target` with the same size as the `list`.
   - Loop through the `list` to copy each element into the corresponding position of the `target` array.

5. **Return the target array:**
   - Finally, return the `target` array, which now contains the elements in the order specified by the original `index` array.

**Complexity**

- Time complexity:
O(n^2)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/create-target-array-in-the-given-order/solutions/5389986/)_

```java
import java.util.*;

public class Solution1389_CreateTargetArrayInTheGivenOrder {
    public int[] createTargetArray(int[] nums, int[] index) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1389_CreateTargetArrayInTheGivenOrderTest.java`](../../../../../../test/java/leetcode/arrays/lc_1389_create_target_array_in_the_given_order/java/Solution1389_CreateTargetArrayInTheGivenOrderTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
