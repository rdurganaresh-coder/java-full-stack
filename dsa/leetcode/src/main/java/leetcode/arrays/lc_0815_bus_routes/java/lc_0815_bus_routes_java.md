<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #815 — Bus Routes

### *Arrays, Hashing & Greedy · Array, Hash Table, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#815** | 🔴 Hard | Array, Hash Table, Breadth-First Search | [`Solution0815_BusRoutes_Approach1.java`](./Solution0815_BusRoutes_Approach1.java) · [`Solution0815_BusRoutes_Approach2.java`](./Solution0815_BusRoutes_Approach2.java) | [Open Problem](https://leetcode.com/problems/bus-routes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `routes` representing bus routes where `routes[i]` is a bus route that the `i^th` bus repeats forever.

  * For example, if `routes[0] = [1, 5, 7]`, this means that the `0^th` bus travels in the sequence `1 -> 5 -> 7 -> 1 -> 5 -> 7 -> 1 -> ...` forever.



You will start at the bus stop `source` (You are not on any bus initially), and you want to go to the bus stop `target`. You can travel between bus stops by buses only.

Return _the least number of buses you must take to travel from_`source` _to_`target`. Return `-1` if it is not possible.

**Example 1:**
    
    
    **Input:** routes = [[1,2,7],[3,6,7]], source = 1, target = 6
    **Output:** 2
    **Explanation:** The best strategy is take the first bus to the bus stop 7, then take the second bus to the bus stop 6.
    

**Example 2:**
    
    
    **Input:** routes = [[7,12],[4,5,15],[6],[15,19],[9,12,13]], source = 15, target = 12
    **Output:** -1
    

**Constraints:**

  * `1 <= routes.length <= 500`.
  * `1 <= routes[i].length <= 10^5`
  * All the values of `routes[i]` are **unique**.
  * `sum(routes[i].length) <= 10^5`
  * `0 <= routes[i][j] < 10^6`
  * `0 <= source, target < 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0815_BusRoutes_Approach1.java`](./Solution0815_BusRoutes_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**Example Explanation**

Given Routes: `[[1,2,7],[3,6,7]]`

| Bus Stops (Routes) | Bus Stops Sequence |
|:-------------------:|:------------------:|
| [1, 2, 7]           | 1 -> 2 -> 7 -> 1 -> 2 -> 7 -> ... |
| [3, 6, 7]           | 3 -> 6 -> 7 -> 3 -> 6 -> 7 -> ... |

Source Bus Stop: 1, Target Bus Stop: 6

**Initialization**

| Bus Stop | Min Buses to Reach |
|:--------:|:-------------------:|
|    1     |          0          |
|    2     |         \u221E           |
|    3     |         \u221E           |
|    6     |         \u221E           |
|    7     |         \u221E           |

- Initialize `minBusesToReach` array. The source bus stop (1) has a minimum of 0 buses required.

**Iteration 1**

| Bus Stop | Min Buses to Reach |
|:--------:|:-------------------:|
|    1     |          0          |
|    2     |          1          |
|    3     |          \u221E          |
|    6     |          \u221E          |
|    7     |          1          |

- Update `minBusesToReach` based on the first route ([1, 2, 7]).

**Iteration 2**

| Bus Stop | Min Buses to Reach |
|:--------:|:-------------------:|
|    1     |          0          |
|    2     |          1          |
|    3     |          2          |
|    6     |          2          |
|    7     |          1          |

- Update `minBusesToReach` based on the second route ([3, 6, 7]).

**Result**

| Bus Stop | Min Buses to Reach |
|:--------:|:-------------------:|
|    1     |          0          |
|    2     |          1          |
|    3     |          2          |
|    6     |          2          |
|    7     |          1          |

- The final `minBusesToReach` array after both iterations.

**Conclusion**

- The minimum number of buses required to reach the target bus stop (6) from the source bus stop (1) is 2.

This table-based explanation demonstrates the step-by-step updates in the `minBusesToReach` array, providing a clear visualization of the solution\'s logic.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem involves finding the least number of buses one must take to travel from a source bus stop to a target bus stop. Each bus travels in a repeating sequence, and you can only travel between bus stops using buses. The task is to determine the minimum number of bus rides needed to reach the target bus stop from the source bus stop.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. First, identify the maximum bus stop number (`maxStop`) across all routes. If `maxStop` is less than the target bus stop, it means there is no route to reach the target, and we return -1.

2. Initialize an array `minBusesToReach`, where `minBusesToReach[i]` represents the minimum number of buses needed to reach bus stop `i` from the source. Initialize this array with a value greater than the total number of routes.

3. Use a loop to iteratively update the `minBusesToReach` array. For each route, find the minimum value in `minBusesToReach` for the stops in that route and increment it by 1. Update the `minBusesToReach` array if a smaller number of buses is found.

4. Continue this process until no further updates can be made to `minBusesToReach`. The final value at `minBusesToReach[target]` will represent the minimum number of buses needed to reach the target from the source.

5. Return the result: `minBusesToReach[target]` if it is less than the total number of routes, otherwise, return -1.

**Complexity**

- **Time Complexity:**
  - The outer loop runs until no more updates can be made, and in each iteration, we iterate through all routes. Therefore, the time complexity is O(n * m), where n is the number of routes and m is the average number of stops in a route.

- **Space Complexity:**
  - The space complexity is O(maxStop), where maxStop is the maximum bus stop number in any route, as we use an array `minBusesToReach` of this size.

**Java**

**C++**

**Python**

**JavaScript**

---

_Explanation source: [original post](https://leetcode.com/problems/bus-routes/solutions/4277892/)_

```java
import java.util.*;

public class Solution0815_BusRoutes_Approach1 {

    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) {
            return 0;
        }

        HashMap<Integer, ArrayList<Integer>> adjList = new HashMap<>();
        // Create a map from the bus stop to all the routes that include this stop.
        for (int r = 0; r < routes.length; r++) {
            for (int stop : routes[r]) {
                // Add all the routes that have this stop.
                ArrayList<Integer> route = adjList.getOrDefault(
                        stop,
                        new ArrayList<>());
                route.add(r);
                adjList.put(stop, route);
            }
        }

        if (adjList.get(source) == null || adjList.get(target) == null)
            return -1;
        Queue<Integer> q = new LinkedList<>();
        Set<Integer> vis = new HashSet<Integer>(routes.length);
        // Insert all the routes in the queue that have the source stop.
        for (int route : adjList.get(source)) {
            q.add(route);
            vis.add(route);
        }

        int busCount = 1;
        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                int route = q.remove();

                // Iterate over the stops in the current route.
                for (int stop : routes[route]) {
                    // Return the current count if the target is found.
                    if (stop == target) {
                        return busCount;
                    }

                    // Iterate over the next possible routes from the current stop.
                    for (int nextRoute : adjList.get(stop)) {
                        if (!vis.contains(nextRoute)) {
                            vis.add(nextRoute);
                            q.add(nextRoute);
                        }
                    }
                }
            }
            busCount++;
        }
        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0815_BusRoutes_Approach2.java`](./Solution0815_BusRoutes_Approach2.java)

```java
import java.util.*;

public class Solution0815_BusRoutes_Approach2 {

    List<List<Integer>> adjList = new ArrayList();

    // Iterate over each pair of routes and add an edge between them if there's a common stop.
    void createGraph(int[][] routes) {
        for (int i = 0; i < routes.length; i++) {
            for (int j = i + 1; j < routes.length; j++) {
                if (haveCommonNode(routes[i], routes[j])) {
                    adjList.get(i).add(j);
                    adjList.get(j).add(i);
                }
            }
        }
    }

    // Returns true if the provided routes have a common stop, false otherwise.
    boolean haveCommonNode(int[] route1, int[] route2) {
        int i = 0, j = 0;
        while (i < route1.length && j < route2.length) {
            if (route1[i] == route2[j]) {
                return true;
            }

            if (route1[i] < route2[j]) {
                i++;
            } else {
                j++;
            }
        }
        return false;
    }

    // Add all the routes in the queue that have the source as one of the stops.
    void addStartingNodes(Queue<Integer> q, int[][] routes, int source) {
        for (int i = 0; i < routes.length; i++) {
            if (isStopExist(routes[i], source)) {
                q.add(i);
            }
        }
    }

    // Returns true if the given stop is present in the route, false otherwise.
    boolean isStopExist(int[] route, int stop) {
        for (int j = 0; j < route.length; j++) {
            if (route[j] == stop) {
                return true;
            }
        }
        return false;
    }

    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) {
            return 0;
        }

        for (int i = 0; i < routes.length; ++i) {
            Arrays.sort(routes[i]);
            adjList.add(new ArrayList());
        }

        createGraph(routes);

        Queue<Integer> q = new LinkedList<>();
        addStartingNodes(q, routes, source);

        Set<Integer> vis = new HashSet<Integer>(routes.length);
        int busCount = 1;
        while (!q.isEmpty()) {
            int sz = q.size();

            while (sz-- > 0) {
                int node = q.remove();

                // Return busCount, if the stop target is present in the current route.
                if (isStopExist(routes[node], target)) {
                    return busCount;
                }

                // Add the adjacent routes.
                for (int adj : adjList.get(node)) {
                    if (!vis.contains(adj)) {
                        vis.add(adj);
                        q.add(adj);
                    }
                }
            }

            busCount++;
        }

        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0815_BusRoutes_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0815_bus_routes/java/Solution0815_BusRoutes_Approach1Test.java)
- [`Solution0815_BusRoutes_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0815_bus_routes/java/Solution0815_BusRoutes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
