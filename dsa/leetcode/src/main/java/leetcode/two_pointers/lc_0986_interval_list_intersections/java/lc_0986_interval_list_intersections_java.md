<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #986 — Interval List Intersections

### *Sliding Window & Two Pointers · Array, Two Pointers, Sweep Line*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#986** | 🟡 Medium | Array, Two Pointers, Sweep Line | [`Solution0986_IntervalListIntersections_Approach1.java`](./Solution0986_IntervalListIntersections_Approach1.java) · [`Solution0986_IntervalListIntersections_Approach2.java`](./Solution0986_IntervalListIntersections_Approach2.java) · [`Solution0986_IntervalListIntersections_Approach3.java`](./Solution0986_IntervalListIntersections_Approach3.java) | [Open Problem](https://leetcode.com/problems/interval-list-intersections/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two lists of closed intervals, `firstList` and `secondList`, where `firstList[i] = [start_i, end_i]` and `secondList[j] = [start_j, end_j]`. Each list of intervals is pairwise **disjoint** and in **sorted order**.

Return _the intersection of these two interval lists_.

A **closed interval** `[a, b]` (with `a <= b`) denotes the set of real numbers `x` with `a <= x <= b`.

The **intersection** of two closed intervals is a set of real numbers that are either empty or represented as a closed interval. For example, the intersection of `[1, 3]` and `[2, 4]` is `[2, 3]`.

**Example 1:**

![](./images/lc_0986_interval_list_intersections_img1.png)
    
    
    **Input:** firstList = [[0,2],[5,10],[13,23],[24,25]], secondList = [[1,5],[8,12],[15,24],[25,26]]
    **Output:** [[1,2],[5,5],[8,10],[15,23],[24,24],[25,25]]
    

**Example 2:**
    
    
    **Input:** firstList = [[1,3],[5,9]], secondList = []
    **Output:** []
    

**Constraints:**

  * `0 <= firstList.length, secondList.length <= 1000`
  * `firstList.length + secondList.length >= 1`
  * `0 <= start_i < end_i <= 10^9`
  * `end_i < start_i+1`
  * `0 <= start_j < end_j <= 10^9 `
  * `end_j < start_j+1`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy & Simple JAVA Solution — [`Solution0986_IntervalListIntersections_Approach1.java`](./Solution0986_IntervalListIntersections_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(n+m)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n+m)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/interval-list-intersections/solutions/7389922/)_

```java
import java.util.*;

public class Solution0986_IntervalListIntersections_Approach1 {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {

        int i=0;
        int j=0;
        List<int[]>list = new ArrayList<>();
        while(i<firstList.length && j<secondList.length){
            int s1 = firstList[i][0];
            int e1 = firstList[i][1];
            int s2 = secondList[j][0];
            int e2 = secondList[j][1];

            if(s2<=e1 && s1<=e2){
                list.add(new int[]{Math.max(s1,s2), Math.min(e1,e2)});
            }
            if(e1>e2){
                j++;
            }
            else{
                i++;
            }
        }

        return list.toArray(new int[list.size()][2]);
    }
}
```

### 💡 Approach 2: Almost 99% Beats || East to Understand — [`Solution0986_IntervalListIntersections_Approach2.java`](./Solution0986_IntervalListIntersections_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/interval-list-intersections/solutions/6601525/)_

```java
import java.util.*;

public class Solution0986_IntervalListIntersections_Approach2 {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> ans = new ArrayList<>();
        int i = 0, j = 0;

        while(i < firstList.length && j < secondList.length) {
            int start = Math.max(firstList[i][0], secondList[j][0]);
            int end = Math.min(firstList[i][1], secondList[j][1]);

            if(start <= end) ans.add(new int[] {start, end});

            if(firstList[i][1] < secondList[j][1]) i++;
            else j++;
        }
        return ans.toArray(new int[ans.size()][]);
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0986_IntervalListIntersections_Approach3.java`](./Solution0986_IntervalListIntersections_Approach3.java)

```java
import java.util.*;

//Taken from solution section
//Just two pointer approach

public class Solution0986_IntervalListIntersections_Approach3 {

    public int[][] intervalIntersection(int[][] A, int[][] B) {
        List<int[]> ans = new ArrayList();
        int i = 0, j = 0;

        while (i < A.length && j < B.length) {
            // Let's check if A[i] intersects B[j].
            // lo - the startpoint of the intersection
            // hi - the endpoint of the intersection
            int lo = Math.max(A[i][0], B[j][0]);
            int hi = Math.min(A[i][1], B[j][1]);
            if (lo <= hi) ans.add(new int[] { lo, hi });

            // Remove the interval with the smallest endpoint
            if (A[i][1] < B[j][1]) i++; else j++;
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0986_IntervalListIntersections_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0986_interval_list_intersections/java/Solution0986_IntervalListIntersections_Approach1Test.java)
- [`Solution0986_IntervalListIntersections_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0986_interval_list_intersections/java/Solution0986_IntervalListIntersections_Approach2Test.java)
- [`Solution0986_IntervalListIntersections_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0986_interval_list_intersections/java/Solution0986_IntervalListIntersections_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
