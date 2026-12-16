<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #447 — Number of Boomerangs

### *Bit Manipulation & Math · Array, Hash Table, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#447** | 🟡 Medium | Array, Hash Table, Math | [`Solution0447_NumberOfBoomerangs.java`](./Solution0447_NumberOfBoomerangs.java) | [Open Problem](https://leetcode.com/problems/number-of-boomerangs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given `n` `points` in the plane that are all **distinct** , where `points[i] = [x_i, y_i]`. A **boomerang** is a tuple of points `(i, j, k)` such that the distance between `i` and `j` equals the distance between `i` and `k` **(the order of the tuple matters)**.

Return _the number of boomerangs_.

**Example 1:**
    
    
    **Input:** points = [[0,0],[1,0],[2,0]]
    **Output:** 2
    **Explanation:** The two boomerangs are [[1,0],[0,0],[2,0]] and [[1,0],[2,0],[0,0]].
    

**Example 2:**
    
    
    **Input:** points = [[1,1],[2,2],[3,3]]
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** points = [[1,1]]
    **Output:** 0
    

**Constraints:**

  * `n == points.length`
  * `1 <= n <= 500`
  * `points[i].length == 2`
  * `-10^4 <= x_i, y_i <= 10^4`
  * All the points are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution  — [`Solution0447_NumberOfBoomerangs.java`](./Solution0447_NumberOfBoomerangs.java)

#### 📝 Explanation

**Intuition & Approach**

- we need to count how many points have same distance
- so store the points which have same distance
- distance is the key and increment key value if any points have that distance
- iterate over the hashmap and for every possible i add i*i-1 to count
<!-- Describe your first thoughts on how to solve this problem. -->

**Complexity**

- Time complexity: $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g.  -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-boomerangs/solutions/6327221/)_

```java
import java.util.*;

public class Solution0447_NumberOfBoomerangs {
    public int numberOfBoomerangs(int[][] points) {
        int n = points.length;
        if(n<3)return 0;
        int count =0;
        for(int i=0;i<n;i++){
            HashMap<Long,Integer> hm= new HashMap<>();
            for(int j=0;j<n;j++){
                if(j==i)continue;
                int y = points[i][1]-points[j][1];
                int x = points[i][0]-points[j][0];
                long key = y*y + x*x;
                hm.put(key,hm.getOrDefault(key,0)+1);
            }
            for(Map.Entry<Long,Integer> u : hm.entrySet()){
                int k = u.getValue();
                if(k>1) count+= k*(k-1);
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0447_NumberOfBoomerangsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0447_number_of_boomerangs/java/Solution0447_NumberOfBoomerangsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
