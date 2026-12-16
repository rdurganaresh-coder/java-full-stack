<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1991 — Find the Middle Index in Array

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1991** | 🟢 Easy | Array, Prefix Sum | [`Solution1991_FindTheMiddleIndexInArray.java`](./Solution1991_FindTheMiddleIndexInArray.java) | [Open Problem](https://leetcode.com/problems/find-the-middle-index-in-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** integer array `nums`, find the **leftmost** `middleIndex` (i.e., the smallest amongst all the possible ones).

A `middleIndex` is an index where `nums[0] + nums[1] + ... + nums[middleIndex-1] == nums[middleIndex+1] + nums[middleIndex+2] + ... + nums[nums.length-1]`.

If `middleIndex == 0`, the left side sum is considered to be `0`. Similarly, if `middleIndex == nums.length - 1`, the right side sum is considered to be `0`.

Return _the**leftmost** _`middleIndex` _that satisfies the condition, or_`-1` _if there is no such index_.

**Example 1:**
    
    
    **Input:** nums = [2,3,-1,_8_ ,4]
    **Output:** 3
    **Explanation:** The sum of the numbers before index 3 is: 2 + 3 + -1 = 4
    The sum of the numbers after index 3 is: 4 = 4
    

**Example 2:**
    
    
    **Input:** nums = [1,-1,_4_]
    **Output:** 2
    **Explanation:** The sum of the numbers before index 2 is: 1 + -1 = 0
    The sum of the numbers after index 2 is: 0
    

**Example 3:**
    
    
    **Input:** nums = [2,5]
    **Output:** -1
    **Explanation:** There is no valid middleIndex.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `-1000 <= nums[i] <= 1000`



**Note:** This question is the same as 724: <https://leetcode.com/problems/find-pivot-index/>

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript  — [`Solution1991_FindTheMiddleIndexInArray.java`](./Solution1991_FindTheMiddleIndexInArray.java)

#### 📝 Explanation

**🧠 Intuition**

We are given an array.

We need to find the **middle index** such that:

If multiple answers exist:

If none exists:

---

**Example**

At index 3:

Answer:

---

**Another Example**

At index 2:

Answer:

---

**⚙️ Approach: Prefix Sum**

**🔥 Key Idea**

Instead of calculating left and right sums repeatedly:

Then while traversing:

---

**🔄 Algorithm**

1️⃣ Find total sum:

2️⃣ Initialize:

3️⃣ Traverse array:

4️⃣ If not found:

---

**📌 Step-by-Step Example**

Total:

Process:

Return:

---

**⏱️ Complexity Analysis**

**Time Complexity**

One pass for total sum + one pass for checking.

---

**Space Complexity**

No extra array.

---

**💻 Code**

---

**✅ Key Idea**

Efficient **O(n) time and O(1) space solution**.

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-middle-index-in-array/solutions/8334986/)_

```java
import java.util.*;

public class Solution1991_FindTheMiddleIndexInArray {
    public int findMiddleIndex(int[] nums) {

        int sum = 0;

        for(int num : nums){
            sum += num;
        }

        int leftSum = 0;
        int rightSum = sum;

        for(int i = 0; i < nums.length; i++){

            rightSum -= nums[i];

            if(leftSum == rightSum){
                return i;
            }

            leftSum += nums[i];
        }

        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1991_FindTheMiddleIndexInArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_1991_find_the_middle_index_in_array/java/Solution1991_FindTheMiddleIndexInArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
