<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1029 — Two City Scheduling

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting, Hungarian Algorithm, Successive Shortest Path Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1029** | 🟡 Medium | Array, Greedy, Sorting, Hungarian Algorithm, Successive Shortest Path Algorithm | [`Solution1029_TwoCityScheduling_Approach1.java`](./Solution1029_TwoCityScheduling_Approach1.java) · [`Solution1029_TwoCityScheduling_Approach2.java`](./Solution1029_TwoCityScheduling_Approach2.java) | [Open Problem](https://leetcode.com/problems/two-city-scheduling/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A company is planning to interview `2n` people. Given the array `costs` where `costs[i] = [aCost_i, bCost_i]`, the cost of flying the `i^th` person to city `a` is `aCost_i`, and the cost of flying the `i^th` person to city `b` is `bCost_i`.

Return _the minimum cost to fly every person to a city_ such that exactly `n` people arrive in each city.

**Example 1:**
    
    
    **Input:** costs = [[10,20],[30,200],[400,50],[30,20]]
    **Output:** 110
    **Explanation:**
    The first person goes to city A for a cost of 10.
    The second person goes to city A for a cost of 30.
    The third person goes to city B for a cost of 50.
    The fourth person goes to city B for a cost of 20.
    
    The total minimum cost is 10 + 30 + 50 + 20 = 110 to have half the people interviewing in each city.
    

**Example 2:**
    
    
    **Input:** costs = [[259,770],[448,54],[926,667],[184,139],[840,118],[577,469]]
    **Output:** 1859
    

**Example 3:**
    
    
    **Input:** costs = [[515,563],[451,713],[537,709],[343,819],[855,779],[457,60],[650,359],[631,42]]
    **Output:** 3086
    

**Constraints:**

  * `2 * n == costs.length`
  * `2 <= costs.length <= 100`
  * `costs.length` is even.
  * `1 <= aCost_i, bCost_i <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Greedy Approach: Sort by Cost Difference | Java | O(n log n) — [`Solution1029_TwoCityScheduling_Approach1.java`](./Solution1029_TwoCityScheduling_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to send exactly n people to city A and n people to city B while minimizing the total travel cost.
For each person, we compute the difference between the cost of going to city A and city B.

difference = costA − costB
If the difference is small or negative, sending the person to city A is cheaper.
If the difference is large, sending the person to city B is cheaper.

So, we sort the people based on this difference.
The first n people (who benefit more from going to A) are sent to city A, and the remaining n people are sent to city B.

This greedy strategy ensures that the overall cost is minimized.
**Approach**

Sort the costs array based on (costA - costB).
After sorting:
First n/2 people → send to city A
Remaining n/2 people → send to city B
Add the corresponding costs to get the minimum total cost.

**Complexity**

- Time complexity: O(nlogn)
Sorting the array dominates the complexity.

- Space complexity: O(1)
No extra space is used apart from variables.

_Explanation source: [original post](https://leetcode.com/problems/two-city-scheduling/solutions/7687907/)_

```java
import java.util.*;

public class Solution1029_TwoCityScheduling_Approach1 {
    public int twoCitySchedCost(int[][] costs) {
        int ans=0;
        int n=costs.length;
        Arrays.sort(costs,(a,b)->(a[0]-a[1])-(b[0]-b[1]));
        for(int i=0;i<n/2;i++){
            ans+=costs[i][0];
        }
        for(int i=n/2;i<n;i++){
            ans+=costs[i][1];
        }
        return ans;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1029_TwoCityScheduling_Approach2.java`](./Solution1029_TwoCityScheduling_Approach2.java)

```java
import java.util.*;

public class Solution1029_TwoCityScheduling_Approach2 {
    public int twoCitySchedCost(int[][] costs) {
        Arrays.sort(costs, 
            (a, b) -> (a[1] - a[0]) - (b[1] - b[0])
        );

        int n = costs.length / 2;
        int total = 0;
        for (int i = 0; i < n; i++) { 
            total += costs[i][1] + costs[i + n][0];
        }

        return total;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1029_TwoCityScheduling_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1029_two_city_scheduling/java/Solution1029_TwoCityScheduling_Approach1Test.java)
- [`Solution1029_TwoCityScheduling_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1029_two_city_scheduling/java/Solution1029_TwoCityScheduling_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
