<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #941 — Valid Mountain Array

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#941** | 🟢 Easy | Array | [`Solution0941_ValidMountainArray.java`](./Solution0941_ValidMountainArray.java) | [Open Problem](https://leetcode.com/problems/valid-mountain-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr`, return _`true` if and only if it is a valid mountain array_.

Recall that arr is a mountain array if and only if:

  * `arr.length >= 3`
  * There exists some `i` with `0 < i < arr.length - 1` such that: 
    * `arr[0] < arr[1] < ... < arr[i - 1] < arr[i] `
    * `arr[i] > arr[i + 1] > ... > arr[arr.length - 1]`

![](./images/lc_0941_valid_mountain_array_img1.png)

**Example 1:**
    
    
    **Input:** arr = [2,1]
    **Output:** false
    

**Example 2:**
    
    
    **Input:** arr = [3,5,5]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** arr = [0,3,2,1]
    **Output:** true
    

**Constraints:**

  * `1 <= arr.length <= 10^4`
  * `0 <= arr[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0941_ValidMountainArray.java`](./Solution0941_ValidMountainArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**So, how\'s the mountain we want, something like this:**

Similarly, we have given some **arrays value** and we have to check by that array Is our **mountain can possible or not.**
`There are some conditons as well to form a mountain:`
* The **array size** has to be **> 3**
* It has to be **strictly increasing** like **[0, 3, 5]** and the values has to be different not same
* Similarly it has to be **strictly decreasing** like **[4 , 2, 1]** amd the values has to be different not same

So, how we can check it. For that one we will use the help of **2 pointers** one will start from **left** & another will start from **right**. If left and right **meets on same index value** then we **return true**, because it\'s a **stricly increasing and decreasing mountain**.

*I hope you got the idea.* **Now let\'s code it up**

*code each line explained :* `Similar for C++, Java, Python` **{Only Syntax Difference}** approach same

**Java**

**C++**

**Python**

ANALYSIS :-
* **Time Complexity :-** BigO(N) as we are traversing the array only once.

* **Space Complexity :-** BigO(1) as we are not using any extra space

_Explanation source: [original post](https://leetcode.com/problems/valid-mountain-array/solutions/1717377/)_

```java
import java.util.*;

public class Solution0941_ValidMountainArray {
    public boolean validMountainArray(int[] arr) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0941_ValidMountainArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_0941_valid_mountain_array/java/Solution0941_ValidMountainArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
