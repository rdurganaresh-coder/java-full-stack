<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2659 — Make Array Empty

### *Trees & Tries · Array, Binary Search, Greedy, Binary Indexed Tree, Segment Tree, Sorting, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2659** | 🔴 Hard | Array, Binary Search, Greedy, Binary Indexed Tree, Segment Tree, Sorting, Ordered Set | [`Solution2659_MakeArrayEmpty.java`](./Solution2659_MakeArrayEmpty.java) | [Open Problem](https://leetcode.com/problems/make-array-empty/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` containing **distinct** numbers, and you can perform the following operations **until the array is empty** :

  * If the first element has the **smallest** value, remove it
  * Otherwise, put the first element at the **end** of the array.



Return _an integer denoting the number of operations it takes to make_`nums` _empty._

**Example 1:**
    
    
    **Input:** nums = [3,4,-1]
    **Output:** 5
    

Operation | Array  
---|---  
1 | [4, -1, 3]  
2 | [-1, 3, 4]  
3 | [3, 4]  
4 | [4]  
5 | []  
  
**Example 2:**
    
    
    **Input:** nums = [1,2,4,3]
    **Output:** 5
    

Operation | Array  
---|---  
1 | [2, 4, 3]  
2 | [4, 3]  
3 | [3, 4]  
4 | [4]  
5 | []  
  
**Example 3:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 3
    

Operation | Array  
---|---  
1 | [2, 3]  
2 | [3]  
3 | []  
  
**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`
  * All values in `nums` are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2659_MakeArrayEmpty.java`](./Solution2659_MakeArrayEmpty.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

There `n` elements at first,
so there will take at least `n` operations.
And it take `n` operations rotate all elements once.
<br>

**Explanation**

Initialize `res` as `n` at first,
and we record every elements position, `pos[A[i]] = i`.

Then we iterate all element from small to big in `A`,
if the position decrease,
this mean we will rotate all remining element to the begin,
and this bring us back to out begining intuition above,
we will increase `res` by the number of remaining elements.
<br>

**Example**

`A = [7,8,9]`
this `A` takes 3 operation.

Now we insert `4,5,6` in A,
no matter what position but keep their order
Maybe `A = [4,5,7,8,9,6]`
Now it take one round to remove 4,5,6 then 7,8,9
so it needs `6 + 3 = 9` operations

Now we insert `1,2,3` in A,
no matter what position but keep their order
so it needs `9 + 6 + 3 = 18` operations
<br>

**Complexity**

Time `O(nlogn)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

<br>

**Solution II: Not sort input**

Suggested by @sgallivan,
better not to sort directly on the input.

Time `O(nlogn)`
Space `O(n)`

**Java**

**C++**
by @sgallivan

**Python**

_Explanation source: [original post](https://leetcode.com/problems/make-array-empty/solutions/3466800/)_

```java
import java.util.*;

public class Solution2659_MakeArrayEmpty {
    public long countOperationsToEmptyArray(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2659_MakeArrayEmptyTest.java`](../../../../../../test/java/leetcode/trees/lc_2659_make_array_empty/java/Solution2659_MakeArrayEmptyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
