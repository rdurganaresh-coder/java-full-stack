<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #787 — Cheapest Flights Within K Stops

### *Graphs & Shortest Path · Dynamic Programming, Depth-First Search, Breadth-First Search, Graph Theory, Heap (Priority Queue), Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#787** | 🟡 Medium | Dynamic Programming, Depth-First Search, Breadth-First Search, Graph Theory, Heap (Priority Queue), Shortest Path | [`Solution0787_CheapestFlightsWithinKStops.java`](./Solution0787_CheapestFlightsWithinKStops.java) | [Open Problem](https://leetcode.com/problems/cheapest-flights-within-k-stops/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` cities connected by some number of flights. You are given an array `flights` where `flights[i] = [from_i, to_i, price_i]` indicates that there is a flight from city `from_i` to city `to_i` with cost `price_i`.

You are also given three integers `src`, `dst`, and `k`, return _**the cheapest price** from _`src` _to_`dst` _with at most_`k` _stops._ If there is no such route, return __`-1`.

**Example 1:**

![](./images/lc_0787_cheapest_flights_within_k_stops_img1.png)
    
    
    **Input:** n = 4, flights = [[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]], src = 0, dst = 3, k = 1
    **Output:** 700
    **Explanation:**
    The graph is shown above.
    The optimal path with at most 1 stop from city 0 to 3 is marked in red and has cost 100 + 600 = 700.
    Note that the path through cities [0,1,2,3] is cheaper but is invalid because it uses 2 stops.
    

**Example 2:**

![](./images/lc_0787_cheapest_flights_within_k_stops_img2.png)
    
    
    **Input:** n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]], src = 0, dst = 2, k = 1
    **Output:** 200
    **Explanation:**
    The graph is shown above.
    The optimal path with at most 1 stop from city 0 to 2 is marked in red and has cost 100 + 100 = 200.
    

**Example 3:**

![](./images/lc_0787_cheapest_flights_within_k_stops_img3.png)
    
    
    **Input:** n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]], src = 0, dst = 2, k = 0
    **Output:** 500
    **Explanation:**
    The graph is shown above.
    The optimal path with no stops from city 0 to 2 is marked in red and has cost 500.
    

**Constraints:**

  * `2 <= n <= 100`
  * `0 <= flights.length <= (n * (n - 1) / 2)`
  * `flights[i].length == 3`
  * `0 <= from_i, to_i < n`
  * `from_i != to_i`
  * `1 <= price_i <= 10^4`
  * There will not be any multiple flights between two cities.
  * `0 <= src, dst, k < n`
  * `src != dst`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0787_CheapestFlightsWithinKStops.java`](./Solution0787_CheapestFlightsWithinKStops.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition of this Problem**

We can solve this problem using various ways:
- **Dijkstra Algorithm** - Time Complexity - O(V^2)
- **Floyd Warshall Algoithm** - Time Complexity - O(v^3)
- **Bellman Ford Algorithm** - Time Complexity - O(V^3)

I used **simple BFS** to solve the problem. For furhter optimization in this solution we can use priority queue. But In this solution I didn\'t use.

**NOTE - PLEASE READ APPROACH FIRST THEN SEE THE CODE. YOU WILL DEFINITELY UNDERSTAND THE CODE LINE BY LINE AFTER SEEING THE APPROACH.**
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach for this Problem**

1. Initialize an adjacency list with the given flights information, where each index i represents the node i, and the corresponding value is a list of pairs (neighbor, price) representing the edges from node i to its neighboring nodes and the price of the flight.
2. Initialize a queue with the source node and its cost (0) and a vector minCost with the same size as the number of nodes, where each index i represents the minimum cost to reach node i and the corresponding value is initialized to INT_MAX.
3. Create a variable stops and initialize it to 0.
4. Start a while loop until the queue is not empty and stops are less than or equal to k (maximum stops allowed).
5. In the while loop, create a variable size equal to the size of the queue.
6. Start another while loop with the size of the queue.
7. In the inner while loop, pop the front element from the queue and assign it to a variable (currNode, cost).
8. Iterate through the neighbors and price of the current node from the adjacency list.
9. If the total cost to reach the neighbor is greater than or equal to the minimum cost to reach the neighbor, continue to the next iteration.
10. Else, update the minimum cost to reach the neighbor as the total cost and push the neighbor and its cost to the queue.
11. End the inner while loop and increment the stops by 1.
12. End the outer while loop.
13. If the minimum cost to reach the destination is still INT_MAX, return -1, otherwise, return the minimum cost to reach the destination.
<!-- Describe your approach to solving the problem. -->

**Time Complexity and Space Complexity**

- Time complexity: **O(V + E*K)**
The time complexity of this code is O(V + E*K) where E is the number of flights, and V is the number of cities. The reason for this is that the outer while loop runs for at most V iterations, and in each iteration, the inner while loop runs for at most E iterations.However, the maximum number of times an edge can be processed is limited by K.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(V + E)**
he space complexity of this code is O(V + E), as it uses two data structures to store the graph (a list of lists) and the minimum cost to reach each node (an array of integers). The queue used to keep track of the next node to visit also takes up O(V) space.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/cheapest-flights-within-k-stops/solutions/3099885/)_

```java
import java.util.*;

// Time Complexity O(k * n) | Space Complexity O(n)
public class Solution0787_CheapestFlightsWithinKStops {

    public int findCheapestPrice(
        int n,
        int[][] flights,
        int src,
        int dst,
        int k
    ) {
        // initialize an array with max value of size n
        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);

        // price from source to source is always 0
        prices[src] = 0;

        for (int i = 0; i <= k; i++) {
            // make a copy of prices
            int[] temp = new int[n];
            temp = Arrays.copyOf(prices, prices.length);

            // loop through flights
            for (int j = 0; j < flights.length; j++) {
                int s = flights[j][0]; // from
                int d = flights[j][1]; // to
                int p = flights[j][2]; // price

                if (prices[s] == Integer.MAX_VALUE) {
                    continue;
                }

                if (prices[s] + p < temp[d]) {
                    temp[d] = prices[s] + p;
                }
            }

            // set prices to temp
            prices = temp;
        }

        if (prices[dst] != Integer.MAX_VALUE) {
            return prices[dst];
        }

        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0787_CheapestFlightsWithinKStopsTest.java`](../../../../../../test/java/leetcode/graphs/lc_0787_cheapest_flights_within_k_stops/java/Solution0787_CheapestFlightsWithinKStopsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
