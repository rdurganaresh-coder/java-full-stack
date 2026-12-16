<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1144 — Decrease Elements To Make Array Zigzag

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1144** | 🟡 Medium | Array, Greedy | [`Solution1144_DecreaseElementsToMakeArrayZigzag.java`](./Solution1144_DecreaseElementsToMakeArrayZigzag.java) | [Open Problem](https://leetcode.com/problems/decrease-elements-to-make-array-zigzag/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` of integers, a _move_ consists of choosing any element and **decreasing it by 1**.

An array `A` is a  _zigzag array_ if either:

  * Every even-indexed element is greater than adjacent elements, ie. `A[0] > A[1] < A[2] > A[3] < A[4] > ...`
  * OR, every odd-indexed element is greater than adjacent elements, ie. `A[0] < A[1] > A[2] < A[3] > A[4] < ...`



Return the minimum number of moves to transform the given array `nums` into a zigzag array.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 2
    **Explanation:** We can decrease 2 to 0 or 3 to 1.
    

**Example 2:**
    
    
    **Input:** nums = [9,6,1,6,2]
    **Output:** 4
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 100% efficient solution — [`Solution1144_DecreaseElementsToMakeArrayZigzag.java`](./Solution1144_DecreaseElementsToMakeArrayZigzag.java)

#### 📝 Explanation

**LOGIC FOR THE SOLUTION**

Check for both evern and odd index condition and then return the minimum of it
**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/decrease-elements-to-make-array-zigzag/solutions/6928172/)_

```java
import java.util.*;

public class Solution1144_DecreaseElementsToMakeArrayZigzag {
    public int movesToMakeZigzag(int[] nums) {
       int odd = 0, even =0;
       int n = nums.length ;

       for(int i=0 ; i< n ; i++){
        if((i-1>=0 && nums[i-1]<= nums[i]) || (i+1<n && nums[i+1]<= nums[i])){
            int min = Integer.MAX_VALUE ;

            if(i-1>=0){
                min = Math.min(min, nums[i-1]);
            }
            if(i+1<n){
            min = Math.min(min , nums[i+1]);
            }
           int cost = nums[i]-min+1;
            if(i %2 == 0){
                even += cost;
            }else{
                odd += cost;
            }
        }
       }

       return Math.min(even, odd); 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1144_DecreaseElementsToMakeArrayZigzagTest.java`](../../../../../../test/java/leetcode/arrays/lc_1144_decrease_elements_to_make_array_zigzag/java/Solution1144_DecreaseElementsToMakeArrayZigzagTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
