<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2477 — Minimum Fuel Cost to Report to the Capital

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2477** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Graph Theory | [`Solution2477_MinimumFuelCostToReportToTheCapital.java`](./Solution2477_MinimumFuelCostToReportToTheCapital.java) | [Open Problem](https://leetcode.com/problems/minimum-fuel-cost-to-report-to-the-capital/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a tree (i.e., a connected, undirected graph with no cycles) structure country network consisting of `n` cities numbered from `0` to `n - 1` and exactly `n - 1` roads. The capital city is city `0`. You are given a 2D integer array `roads` where `roads[i] = [a_i, b_i]` denotes that there exists a **bidirectional road** connecting cities `a_i` and `b_i`.

There is a meeting for the representatives of each city. The meeting is in the capital city.

There is a car in each city. You are given an integer `seats` that indicates the number of seats in each car.

A representative can use the car in their city to travel or change the car and ride with another representative. The cost of traveling between two cities is one liter of fuel.

Return _the minimum number of liters of fuel to reach the capital city_.

**Example 1:**

![](./images/lc_2477_minimum_fuel_cost_to_report_to_the_capital_img1.png)
    
    
    **Input:** roads = [[0,1],[0,2],[0,3]], seats = 5
    **Output:** 3
    **Explanation:** 
    - Representative_1 goes directly to the capital with 1 liter of fuel.
    - Representative_2 goes directly to the capital with 1 liter of fuel.
    - Representative_3 goes directly to the capital with 1 liter of fuel.
    It costs 3 liters of fuel at minimum. 
    It can be proven that 3 is the minimum number of liters of fuel needed.
    

**Example 2:**

![](./images/lc_2477_minimum_fuel_cost_to_report_to_the_capital_img2.png)
    
    
    **Input:** roads = [[3,1],[3,2],[1,0],[0,4],[0,5],[4,6]], seats = 2
    **Output:** 7
    **Explanation:** 
    - Representative_2 goes directly to city 3 with 1 liter of fuel.
    - Representative_2 and representative_3 go together to city 1 with 1 liter of fuel.
    - Representative_2 and representative_3 go together to the capital with 1 liter of fuel.
    - Representative_1 goes directly to the capital with 1 liter of fuel.
    - Representative_5 goes directly to the capital with 1 liter of fuel.
    - Representative_6 goes directly to city 4 with 1 liter of fuel.
    - Representative_4 and representative_6 go together to the capital with 1 liter of fuel.
    It costs 7 liters of fuel at minimum. 
    It can be proven that 7 is the minimum number of liters of fuel needed.
    

**Example 3:**

![](./images/lc_2477_minimum_fuel_cost_to_report_to_the_capital_img3.png)
    
    
    **Input:** roads = [], seats = 1
    **Output:** 0
    **Explanation:** No representatives need to travel to the capital city.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `roads.length == n - 1`
  * `roads[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `roads` represents a valid tree.
  * `1 <= seats <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution2477_MinimumFuelCostToReportToTheCapital.java`](./Solution2477_MinimumFuelCostToReportToTheCapital.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to track the number of people that reach each node and divide that by the number of seats per car, this will tell us the number of cars required to take us to the node that is closer to node`0`

**Approach**

DFS
* Imagine you are at a leaf node, you move towards `0`. There will be only 1 person in the car (you)
* Now let\'s say you\'re somewhere in the middle of the tree, with a car of size 5. You have 3 children nodes. Let\'s say each child node brings 1 car of 3 people. So a total of 3 * 3 = 9 people. Including you there are 10 people now. Now you have 3 cars from the child nodes and one car of your own. You actually need just 10 / 5 = 2 cars. You take 2 cars and move towards `0`

**Complexity**

- Time complexity: O(n)

- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-fuel-cost-to-report-to-the-capital/solutions/2831676/)_

```java
import java.util.*;

public class Solution2477_MinimumFuelCostToReportToTheCapital {
    long res = 0;
    HashMap<Integer, List<Integer>> g = new HashMap<>();
    public long minimumFuelCost(int[][] roads, int seats) {
        for(int[] e : roads){
            int a = e[0], b = e[1];
            g.computeIfAbsent(a, val -> new ArrayList<>()).add(b);
            g.computeIfAbsent(b, val -> new ArrayList<>()).add(a);
        }
        if (g.size() == 0)
            return 0;

        dfs(0, -1, seats);
        return res;
    }
    
    private int dfs(int node, int parent, int seats){
        int passengers = 0;
        
        for(int child : g.get(node)){
            if(child != parent){
                int p = dfs(child, node, seats);
                passengers += p;
                res += (int) Math.ceil((double)p/seats);
            }
        }
        return passengers + 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2477_MinimumFuelCostToReportToTheCapitalTest.java`](../../../../../../test/java/leetcode/trees/lc_2477_minimum_fuel_cost_to_report_to_the_capital/java/Solution2477_MinimumFuelCostToReportToTheCapitalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
