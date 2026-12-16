<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2171 — Removing Minimum Number of Magic Beans

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting, Enumeration, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2171** | 🟡 Medium | Array, Greedy, Sorting, Enumeration, Prefix Sum | [`Solution2171_RemovingMinimumNumberOfMagicBeans.java`](./Solution2171_RemovingMinimumNumberOfMagicBeans.java) | [Open Problem](https://leetcode.com/problems/removing-minimum-number-of-magic-beans/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **positive** integers `beans`, where each integer represents the number of magic beans found in a particular magic bag.

**Remove** any number of beans (**possibly none**) from each bag such that the number of beans in each remaining **non-empty** bag (still containing **at least one** bean) is **equal**. Once a bean has been removed from a bag, you are **not** allowed to return it to any of the bags.

Return _the**minimum** number of magic beans that you have to remove_.

**Example 1:**
    
    
    **Input:** beans = [4,1,6,5]
    **Output:** 4
    **Explanation:** 
    - We remove 1 bean from the bag with only 1 bean.
      This results in the remaining bags: [4,**_0_** ,6,5]
    - Then we remove 2 beans from the bag with 6 beans.
      This results in the remaining bags: [4,0,**_4_** ,5]
    - Then we remove 1 bean from the bag with 5 beans.
      This results in the remaining bags: [4,0,4,**_4_**]
    We removed a total of 1 + 2 + 1 = 4 beans to make the remaining non-empty bags have an equal number of beans.
    There are no other solutions that remove 4 beans or fewer.
    

**Example 2:**
    
    
    **Input:** beans = [2,10,3,2]
    **Output:** 7
    **Explanation:**
    - We remove 2 beans from one of the bags with 2 beans.
      This results in the remaining bags: [_**0**_ ,10,3,2]
    - Then we remove 2 beans from the other bag with 2 beans.
      This results in the remaining bags: [0,10,3,_**0**_]
    - Then we remove 3 beans from the bag with 3 beans. 
      This results in the remaining bags: [0,10,_**0**_ ,0]
    We removed a total of 2 + 2 + 3 = 7 beans to make the remaining non-empty bags have an equal number of beans.
    There are no other solutions that removes 7 beans or fewer.
    

**Constraints:**

  * `1 <= beans.length <= 10^5`
  * `1 <= beans[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2171_RemovingMinimumNumberOfMagicBeans.java`](./Solution2171_RemovingMinimumNumberOfMagicBeans.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

nums = a, b, c, d ( a < b < c < d )
if make nums [a, a, a, a] remove beans (b - a) + (c - a) + (d - a) == b + c + d - 3a
if make nums [0, b, b, b] remove beans a + (c - b) + (d - b) == a + c + d - 2b
if make nums [0, 0, c, c] remove beans a + b + (d - c) == a + b + d - c
if make nums [0, 0, 0, d] remove beans a + b + c

b + c + d - 3a == (a + b + c + d) - 4a
a + c + d - 2b == (a + b + c + d) - 3b
a + b + d -c == (a + b + c + d) - 2c
a + b + c == (a + b + c + d) - d

_Explanation source: [original post](https://leetcode.com/problems/removing-minimum-number-of-magic-beans/solutions/1766868/)_

```java
import java.util.*;

public class Solution2171_RemovingMinimumNumberOfMagicBeans {
    public long minimumRemoval(int[] beans) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2171_RemovingMinimumNumberOfMagicBeansTest.java`](../../../../../../test/java/leetcode/arrays/lc_2171_removing_minimum_number_of_magic_beans/java/Solution2171_RemovingMinimumNumberOfMagicBeansTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
