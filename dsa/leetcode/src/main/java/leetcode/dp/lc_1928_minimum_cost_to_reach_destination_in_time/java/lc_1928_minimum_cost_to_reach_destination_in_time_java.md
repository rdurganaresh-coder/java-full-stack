<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1928 — Minimum Cost to Reach Destination in Time

### *Dynamic Programming · Array, Dynamic Programming, Graph Theory, Dijkstra's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1928** | 🔴 Hard | Array, Dynamic Programming, Graph Theory, Dijkstra's Algorithm | [`Solution1928_MinimumCostToReachDestinationInTime_Approach1.java`](./Solution1928_MinimumCostToReachDestinationInTime_Approach1.java) · [`Solution1928_MinimumCostToReachDestinationInTime_Approach2.java`](./Solution1928_MinimumCostToReachDestinationInTime_Approach2.java) · [`Solution1928_MinimumCostToReachDestinationInTime_Approach3.java`](./Solution1928_MinimumCostToReachDestinationInTime_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-reach-destination-in-time/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a country of `n` cities numbered from `0` to `n - 1` where **all the cities are connected** by bi-directional roads. The roads are represented as a 2D integer array `edges` where `edges[i] = [x_i, y_i, time_i]` denotes a road between cities `x_i` and `y_i` that takes `time_i` minutes to travel. There may be multiple roads of differing travel times connecting the same two cities, but no road connects a city to itself.

Each time you pass through a city, you must pay a passing fee. This is represented as a **0-indexed** integer array `passingFees` of length `n` where `passingFees[j]` is the amount of dollars you must pay when you pass through city `j`.

In the beginning, you are at city `0` and want to reach city `n - 1` in `maxTime`**minutes or less**. The **cost** of your journey is the **summation of passing fees** for each city that you passed through at some moment of your journey (**including** the source and destination cities).

Given `maxTime`, `edges`, and `passingFees`, return _the**minimum cost** to complete your journey, or _`-1` _if you cannot complete it within_`maxTime` _minutes_.

**Example 1:**

![](./images/lc_1928_minimum_cost_to_reach_destination_in_time_img1.png)
    
    
    **Input:** maxTime = 30, edges = [[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]], passingFees = [5,1,2,20,20,3]
    **Output:** 11
    **Explanation:** The path to take is 0 -> 1 -> 2 -> 5, which takes 30 minutes and has $11 worth of passing fees.
    

**Example 2:**

**![](./images/lc_1928_minimum_cost_to_reach_destination_in_time_img2.png)**
    
    
    **Input:** maxTime = 29, edges = [[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]], passingFees = [5,1,2,20,20,3]
    **Output:** 48
    **Explanation:** The path to take is 0 -> 3 -> 4 -> 5, which takes 26 minutes and has $48 worth of passing fees.
    You cannot take path 0 -> 1 -> 2 -> 5 since it would take too long.
    

**Example 3:**
    
    
    **Input:** maxTime = 25, edges = [[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]], passingFees = [5,1,2,20,20,3]
    **Output:** -1
    **Explanation:** There is no way to reach city 5 from city 0 within 25 minutes.
    

**Constraints:**

  * `1 <= maxTime <= 1000`
  * `n == passingFees.length`
  * `2 <= n <= 1000`
  * `n - 1 <= edges.length <= 1000`
  * `0 <= x_i, y_i <= n - 1`
  * `1 <= time_i <= 1000`
  * `1 <= passingFees[j] <= 1000`
  * The graph may contain multiple edges between two nodes.
  * The graph does not contain self loops.

---

## ☕ Java Solutions

### 💡 Approach 1: Dijkstra's Algorithm  ||  Java  ||  Easy Solution — [`Solution1928_MinimumCostToReachDestinationInTime_Approach1.java`](./Solution1928_MinimumCostToReachDestinationInTime_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-reach-destination-in-time/solutions/6601924/)_

```java
import java.util.*;

public class Solution1928_MinimumCostToReachDestinationInTime_Approach1 {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {

        int n = passingFees.length;
        
       
        List<int[]>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        
        for (int[] edge : edges) {

            int u = edge[0], v = edge[1], time = edge[2];

            adj[u].add(new int[]{v, time});
            adj[v].add(new int[]{u, time});
        }
        
        
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        pq.offer(new int[]{passingFees[0], 0, 0}); 
    
        int[] minTime = new int[n];

        Arrays.fill(minTime, Integer.MAX_VALUE);
        minTime[0] = 0;
        
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            int cost = curr[0], time = curr[1], city = curr[2];
           
            if (city == n - 1) return cost;
            
          
            for (int[] neighbor : adj[city]) {

                int nextCity = neighbor[0], travelTime = neighbor[1];
                int newTime = time + travelTime, newCost = cost + passingFees[nextCity];

                
                if (newTime <= maxTime && newTime < minTime[nextCity]) {
                    
                    minTime[nextCity] = newTime;

                    pq.offer(new int[]{newCost, newTime, nextCity});
                }
            }
        }
        
     return -1; 
    }
}
```

### 💡 Approach 2: 100% efficient and easy solution using state DP and Graph theory — [`Solution1928_MinimumCostToReachDestinationInTime_Approach2.java`](./Solution1928_MinimumCostToReachDestinationInTime_Approach2.java)

```java
import java.util.*;

public class Solution1928_MinimumCostToReachDestinationInTime_Approach2 {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {

        int n = passingFees.length;

        // Step 1: Build graph
        List<int[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();

        for (int[] e : edges) {
            int u = e[0], v = e[1], t = e[2];
            graph[u].add(new int[]{v, t});
            graph[v].add(new int[]{u, t});
        }

        // Step 2: Priority Queue (cost, time, node)
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        pq.offer(new int[]{passingFees[0], 0, 0});

        // Step 3: Track best time to reach node
        int[] bestTime = new int[n];
        Arrays.fill(bestTime, Integer.MAX_VALUE);
        bestTime[0] = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            int cost = curr[0];
            int time = curr[1];
            int node = curr[2];

            // Reached destination
            if (node == n - 1) return cost;

            for (int[] nei : graph[node]) {
                int next = nei[0];
                int t = nei[1];

                int newTime = time + t;
                int newCost = cost + passingFees[next];

                // Check time constraint
                if (newTime > maxTime) continue;

                // Only proceed if better time
                if (newTime < bestTime[next]) {
                    bestTime[next] = newTime;
                    pq.offer(new int[]{newCost, newTime, next});
                }
            }
        }

        return -1;
    }
}
```

### 💡 Approach 3: Dijkstra's (With a twist) — [`Solution1928_MinimumCostToReachDestinationInTime_Approach3.java`](./Solution1928_MinimumCostToReachDestinationInTime_Approach3.java)

#### 📝 Explanation

**Intuition**

To me, the problem looked kinda similar to this problem - https://leetcode.com/problems/cheapest-flights-within-k-stops/ (Very good one tho, should give it a shot for sure!).

Idea here is this - As long as the time to reach a Node is less tham or equal to maxTime, we don't really care how much time it took. Only one thing that we actually care is that the passing cost for each node should be least possible.

Hence idea is to apply dijkstra on the passing cost.

**Approach**

Note that we maintain the cost state in dijkstra with the dist[][] array. Idea here is to keep the track of all possible minimum costs to reach a certain node from time 0 to maxTime. We will maintain 3 states in priority queue {Node, Cost to pass that node, time take to reach teh node}. Now a simple dijkstra with an additional condition for time to reach the next node <= maxTime will give us the minimum cost to reach the next node with new time. Answer will be the minimum of dist[n - 1][i] where i goes from 0 to maxTime (Since time can be less than maxTime here).

Now one may ask why do we need two states? won't a single state array dist[] will do the trick? we will just store the minimum cost till node k with 3 conditions in priority queue. Just while adding the next entry in priority queue, we will check if the time is exceeding the maxTime or not.

While the idea may seem to work with a lot of test cases, it will fail for a graph like the image below (Let's consider maxTime is 10).

Here, If you see the First insertion of Priority Queue,

Three entries will be maintained -
{1 ,2, 2} , {2, 4, 1}, {3, 3, 10} and dist[3] will be updated to 3. So for traversals 1 to 3 and 2 to 3 won't be considered since the cost is more than 3. This dist[3] Priority Queue Entry will end up failing since maxTime to reach 4 will end up becoming 11.

So the intuition here to keep all the edges whose total time is less than or equal to maxTime. As we can see the greedy approach won't work.

Here we can say that [maxTime + 1] state is a DP state.

**Complexity**

- Time complexity:
O (E * log(E) * maxTime)

- Space complexity:

O (E * log(E) * maxTime)

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-reach-destination-in-time/solutions/7530232/)_

```java
import java.util.*;

public class Solution1928_MinimumCostToReachDestinationInTime_Approach3 {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {
        
        int n = passingFees.length;
        int[][] dist = new int[n][maxTime + 1];

        for(int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        } 

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if(a[1] != b[1]) {
                return a[1] - b[1];
            }
            return a[2] - b[2];
        });

        pq.add(new int[]{0, passingFees[0], 0});

        List<List<int[]>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < edges.length; i++) {
            adj.get(edges[i][0]).add(new int[]{edges[i][1], edges[i][2]});
            adj.get(edges[i][1]).add(new int[]{edges[i][0], edges[i][2]});
        }

        while(!pq.isEmpty()) {

            int[] cur = pq.poll();

            int node = cur[0];
            int cost = cur[1];
            int time = cur[2];

            if(cost > dist[node][time]) {
                continue;
            }

            List<int[]> nxt = adj.get(node);

            for(int i = 0; i < nxt.size(); i++) {

                int[] nd = nxt.get(i);

                if((time + nd[1] <= maxTime) && (cost + passingFees[nd[0]] < dist[nd[0]][time + nd[1]])) {
                    pq.add(new int[]{nd[0], cost + passingFees[nd[0]], time + nd[1]});
                    dist[nd[0]][time + nd[1]] = cost + passingFees[nd[0]];
                } 
            }
        }

        int minn = Integer.MAX_VALUE;

        for(int i = 0 ; i <= maxTime ; i++) {
            minn = Math.min(minn, dist[n - 1][i]);
        }

        if(minn == Integer.MAX_VALUE) {
            return -1;
        }

        return minn;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1928_MinimumCostToReachDestinationInTime_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1928_minimum_cost_to_reach_destination_in_time/java/Solution1928_MinimumCostToReachDestinationInTime_Approach1Test.java)
- [`Solution1928_MinimumCostToReachDestinationInTime_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1928_minimum_cost_to_reach_destination_in_time/java/Solution1928_MinimumCostToReachDestinationInTime_Approach2Test.java)
- [`Solution1928_MinimumCostToReachDestinationInTime_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1928_minimum_cost_to_reach_destination_in_time/java/Solution1928_MinimumCostToReachDestinationInTime_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
