<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1560 — Most Visited Sector in a Circular Track

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1560** | 🟢 Easy | Array, Simulation | [`Solution1560_MostVisitedSectorInACircularTrack_Approach1.java`](./Solution1560_MostVisitedSectorInACircularTrack_Approach1.java) · [`Solution1560_MostVisitedSectorInACircularTrack_Approach2.java`](./Solution1560_MostVisitedSectorInACircularTrack_Approach2.java) | [Open Problem](https://leetcode.com/problems/most-visited-sector-in-a-circular-track/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n` and an integer array `rounds`. We have a circular track which consists of `n` sectors labeled from `1` to `n`. A marathon will be held on this track, the marathon consists of `m` rounds. The `i^th` round starts at sector `rounds[i - 1]` and ends at sector `rounds[i]`. For example, round 1 starts at sector `rounds[0]` and ends at sector `rounds[1]`

Return _an array of the most visited sectors_ sorted in **ascending** order.

Notice that you circulate the track in ascending order of sector numbers in the counter-clockwise direction (See the first example).

**Example 1:**

![](./images/lc_1560_most_visited_sector_in_a_circular_track_img1.jpg)
    
    
    **Input:** n = 4, rounds = [1,3,1,2]
    **Output:** [1,2]
    **Explanation:** The marathon starts at sector 1. The order of the visited sectors is as follows:
    1 --> 2 --> 3 (end of round 1) --> 4 --> 1 (end of round 2) --> 2 (end of round 3 and the marathon)
    We can see that both sectors 1 and 2 are visited twice and they are the most visited sectors. Sectors 3 and 4 are visited only once.

**Example 2:**
    
    
    **Input:** n = 2, rounds = [2,1,2,1,2,1,2,1,2]
    **Output:** [2]
    

**Example 3:**
    
    
    **Input:** n = 7, rounds = [1,3,5,7]
    **Output:** [1,2,3,4,5,6,7]
    

**Constraints:**

  * `2 <= n <= 100`
  * `1 <= m <= 100`
  * `rounds.length == m + 1`
  * `1 <= rounds[i] <= n`
  * `rounds[i] != rounds[i + 1]` for `0 <= i < m`

---

## ☕ Java Solutions

### 💡 Approach 1: Solution in Java and C — [`Solution1560_MostVisitedSectorInACircularTrack_Approach1.java`](./Solution1560_MostVisitedSectorInACircularTrack_Approach1.java)

```java
import java.util.*;

public class Solution1560_MostVisitedSectorInACircularTrack_Approach1 {
    public List<Integer> mostVisited(int n, int[] rounds) {
        List<Integer> Result = new ArrayList<>();
        int start = rounds[0];
        int end = rounds[rounds.length - 1];

        if (start <= end) {
            for (int i = start; i <= end; i++)
                Result.add(i);
        } else {
            for (int i = 1; i <= end; i++)
                Result.add(i);
            for (int i = start; i <= n; i++)
                Result.add(i);
        }

        return Result;
    }
}
```

### 💡 Approach 2: JAVA code | Beats 100% | Simple code — [`Solution1560_MostVisitedSectorInACircularTrack_Approach2.java`](./Solution1560_MostVisitedSectorInACircularTrack_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/most-visited-sector-in-a-circular-track/solutions/8456400/)_

```java
import java.util.*;

public class Solution1560_MostVisitedSectorInACircularTrack_Approach2 {
    public void helper(int a,int b,List<Integer>l)
    {
        for(int i=a;i<=b;i++)
        {
            l.add(i);
        }
    }
    public List<Integer> mostVisited(int n, int[] rounds) {
        List<Integer>l=new ArrayList<>();
        int a=rounds[0];
        int b=rounds[rounds.length-1];
        if(a<=b)
        {
            helper(a,b,l);
        }
        else
        {
            helper(1,b,l);
            helper(a,n,l);
        }
        return l;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1560_MostVisitedSectorInACircularTrack_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1560_most_visited_sector_in_a_circular_track/java/Solution1560_MostVisitedSectorInACircularTrack_Approach1Test.java)
- [`Solution1560_MostVisitedSectorInACircularTrack_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1560_most_visited_sector_in_a_circular_track/java/Solution1560_MostVisitedSectorInACircularTrack_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
