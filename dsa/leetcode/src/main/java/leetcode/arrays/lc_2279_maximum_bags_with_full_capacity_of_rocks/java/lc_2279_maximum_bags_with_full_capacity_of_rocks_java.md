<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2279 — Maximum Bags With Full Capacity of Rocks

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2279** | 🟡 Medium | Array, Greedy, Sorting | [`Solution2279_MaximumBagsWithFullCapacityOfRocks.java`](./Solution2279_MaximumBagsWithFullCapacityOfRocks.java) | [Open Problem](https://leetcode.com/problems/maximum-bags-with-full-capacity-of-rocks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` bags numbered from `0` to `n - 1`. You are given two **0-indexed** integer arrays `capacity` and `rocks`. The `i^th` bag can hold a maximum of `capacity[i]` rocks and currently contains `rocks[i]` rocks. You are also given an integer `additionalRocks`, the number of additional rocks you can place in **any** of the bags.

Return _the**maximum** number of bags that could have full capacity after placing the additional rocks in some bags._

**Example 1:**
    
    
    **Input:** capacity = [2,3,4,5], rocks = [1,2,4,4], additionalRocks = 2
    **Output:** 3
    **Explanation:**
    Place 1 rock in bag 0 and 1 rock in bag 1.
    The number of rocks in each bag are now [2,3,4,4].
    Bags 0, 1, and 2 have full capacity.
    There are 3 bags at full capacity, so we return 3.
    It can be shown that it is not possible to have more than 3 bags at full capacity.
    Note that there may be other ways of placing the rocks that result in an answer of 3.
    

**Example 2:**
    
    
    **Input:** capacity = [10,2,2], rocks = [2,2,0], additionalRocks = 100
    **Output:** 3
    **Explanation:**
    Place 8 rocks in bag 0 and 2 rocks in bag 2.
    The number of rocks in each bag are now [10,2,2].
    Bags 0, 1, and 2 have full capacity.
    There are 3 bags at full capacity, so we return 3.
    It can be shown that it is not possible to have more than 3 bags at full capacity.
    Note that we did not use all of the additional rocks.
    

**Constraints:**

  * `n == capacity.length == rocks.length`
  * `1 <= n <= 5 * 10^4`
  * `1 <= capacity[i] <= 10^9`
  * `0 <= rocks[i] <= capacity[i]`
  * `1 <= additionalRocks <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2279_MaximumBagsWithFullCapacityOfRocks.java`](./Solution2279_MaximumBagsWithFullCapacityOfRocks.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**:
> Trick is to fill the bags with less remaining capacity, as these require less water and more number of bags will be be filled first.

If we sort in increasing order on the basis of difference between `current` and `orginal`, then our work will be to reduce difference to 0 with the help of `additionalRocks`.

**C++**

\tint maximumBags(vector<int>& C, vector<int>& R, int add) {
        int n = size(R), cnt=0;
        for(int i = 0;i < n; i++) R[i] = C[i] - R[i];
        sort(begin(R), end(R));
        for(int i = 0;i < n && R[i] - add <= 0; i++) cnt++, add -= R[i];
        return cnt;
    }
\t
**Java**

    public int maximumBags(int[] C, int[] R, int add) {
       int n = R.length, cnt=0;
       for(int i = 0;i < n; i++) R[i] = C[i] - R[i];
       Arrays.sort(R);
       for(int i = 0;i < n && (R[i] - add) <= 0;i++) {
\t        cnt++;
\t\t    add -= R[i];
\t   }
       return cnt;
\t}
**Time** - O(NlogN)
**Space** - O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-bags-with-full-capacity-of-rocks/solutions/2061949/)_

```java
import java.util.*;

public class Solution2279_MaximumBagsWithFullCapacityOfRocks {
    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2279_MaximumBagsWithFullCapacityOfRocksTest.java`](../../../../../../test/java/leetcode/arrays/lc_2279_maximum_bags_with_full_capacity_of_rocks/java/Solution2279_MaximumBagsWithFullCapacityOfRocksTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
