<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1575 — Count All Possible Routes

### *Dynamic Programming · Array, Dynamic Programming, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1575** | 🔴 Hard | Array, Dynamic Programming, Memoization | [`Solution1575_CountAllPossibleRoutes.java`](./Solution1575_CountAllPossibleRoutes.java) | [Open Problem](https://leetcode.com/problems/count-all-possible-routes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **distinct** positive integers locations where `locations[i]` represents the position of city `i`. You are also given integers `start`, `finish` and `fuel` representing the starting city, ending city, and the initial amount of fuel you have, respectively.

At each step, if you are at city `i`, you can pick any city `j` such that `j != i` and `0 <= j < locations.length` and move to city `j`. Moving from city `i` to city `j` reduces the amount of fuel you have by `|locations[i] - locations[j]|`. Please notice that `|x|` denotes the absolute value of `x`.

Notice that `fuel` **cannot** become negative at any point in time, and that you are **allowed** to visit any city more than once (including `start` and `finish`).

Return _the count of all possible routes from_`start` _to_ `finish`. Since the answer may be too large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** locations = [2,3,6,8,4], start = 1, finish = 3, fuel = 5
    **Output:** 4
    **Explanation:** The following are all possible routes, each uses 5 units of fuel:
    1 -> 3
    1 -> 2 -> 3
    1 -> 4 -> 3
    1 -> 4 -> 2 -> 3
    

**Example 2:**
    
    
    **Input:** locations = [4,3,1], start = 1, finish = 0, fuel = 6
    **Output:** 5
    **Explanation:** The following are all possible routes:
    1 -> 0, used fuel = 1
    1 -> 2 -> 0, used fuel = 5
    1 -> 2 -> 1 -> 0, used fuel = 5
    1 -> 0 -> 1 -> 0, used fuel = 3
    1 -> 0 -> 1 -> 0 -> 1 -> 0, used fuel = 5
    

**Example 3:**
    
    
    **Input:** locations = [5,2,1], start = 0, finish = 2, fuel = 3
    **Output:** 0
    **Explanation:** It is impossible to get from 0 to 2 using only 3 units of fuel since the shortest route needs 4 units of fuel.
    

**Constraints:**

  * `2 <= locations.length <= 100`
  * `1 <= locations[i] <= 10^9`
  * All integers in `locations` are **distinct**.
  * `0 <= start, finish < locations.length`
  * `1 <= fuel <= 200`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1575_CountAllPossibleRoutes.java`](./Solution1575_CountAllPossibleRoutes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The Intuition is to count all possible routes from a start city to a finish city, given a certain amount of fuel. It uses a recursive approach with memoization to optimize the computation.

The `helper` function performs the main computation. It checks if the remaining fuel is sufficient for each possible move and recursively explores all valid paths. The results of subproblems are stored in a memoization table to avoid redundant computations.

By using memoization, the code avoids recomputing the same routes multiple times, significantly improving efficiency. The approach enables the algorithm to handle larger inputs by reusing previously computed results, reducing the overall time complexity.

**Explanation**

1. The `helper` function is a recursive function that performs the main computation for counting all possible routes. It takes the following parameters: `locations` (vector of city locations), `city` (current city index), `finish` (index of the finish city), `remainFuel` (remaining fuel), and `memo` (memoization table).
2. The function begins by checking if the remaining fuel (`remainFuel`) is negative. If so, it means that the current path is not feasible due to insufficient fuel, and the function returns 0.
3. Next, the function checks if the result for the current `city` and `remainFuel` combination is already present in the `memo` table. If so, it retrieves and returns the stored result, avoiding redundant computations.
4. If the result is not available in the `memo` table, the function proceeds to compute it.
5. The function initializes the `total` variable as 1 if the current `city` is the same as the `finish` city, indicating that a valid route has been found. Otherwise, `total` is initialized as 0.
6. The function then iterates over all possible `nextCity` indices, representing the cities that can be visited from the current `city`. It skips the current `city` itself.
7. For each `nextCity`, the function checks if there is enough fuel (`remainFuel`) to travel from the current `city` to the `nextCity`. If so, it recursively calls the `helper` function for the `nextCity` with the updated `remainFuel` (subtracting the fuel consumed for the current move) and adds the returned result to the `total` value.
8. Before adding the result to `total`, the function takes modulo `MOD` to keep the result within the specified range (1000000007).
9. Once all possible `nextCity` options have been explored, the function stores the computed `total` result in the `memo` table for the current `city` and `remainFuel` combination. This is done to avoid redundant computations in future recursive calls.
10. Finally, the function returns the computed `total` result.

**Tabulation**

_Explanation source: [original post](https://leetcode.com/problems/count-all-possible-routes/solutions/3678974/)_

```java
import java.util.*;

public class Solution1575_CountAllPossibleRoutes {
    public int countRoutes(int[] locations, int start, int finish, int fuel) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1575_CountAllPossibleRoutesTest.java`](../../../../../../test/java/leetcode/dp/lc_1575_count_all_possible_routes/java/Solution1575_CountAllPossibleRoutesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
