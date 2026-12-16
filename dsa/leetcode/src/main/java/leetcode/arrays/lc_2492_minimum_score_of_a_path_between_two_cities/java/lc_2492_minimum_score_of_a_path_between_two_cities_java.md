<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2492 — Minimum Score of a Path Between Two Cities

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2492** | 🟡 Medium | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1.java`](./Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1.java) · [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2.java`](./Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `n` representing `n` cities numbered from `1` to `n`. You are also given a **2D** array `roads` where `roads[i] = [a_i, b_i, distance_i]` indicates that there is a **bidirectional** road between cities `a_i` and `b_i` with a distance equal to `distance_i`. The cities graph is not necessarily connected.

The **score** of a path between two cities is defined as the **minimum** distance of a road in this path.

Return the **minimum** possible score of a path between cities 1 and `n`.

**Note** :

  * A path is a sequence of roads between two cities.
  * It is allowed for a path to contain the same road **multiple** times, and you can visit cities 1 and `n` multiple times along the path.
  * The test cases are generated such that there is **at least** one path between 1 and `n`.



**Example 1:**

![](./images/lc_2492_minimum_score_of_a_path_between_two_cities_img1.png)
    
    
    **Input:** n = 4, roads = [[1,2,9],[2,3,6],[2,4,5],[1,4,7]]
    **Output:** 5
    **Explanation:** The path from city 1 to 4 with the minimum score is: 1 -> 2 -> 4. The score of this path is min(9,5) = 5.
    It can be shown that no other path has less score.
    

**Example 2:**

![](./images/lc_2492_minimum_score_of_a_path_between_two_cities_img2.png)
    
    
    **Input:** n = 4, roads = [[1,2,2],[1,3,4],[3,4,7]]
    **Output:** 2
    **Explanation:** The path from city 1 to 4 with the minimum score is: 1 -> 2 -> 1 -> 3 -> 4. The score of this path is min(2,2,4,7) = 2.
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= roads.length <= 10^5`
  * `roads[i].length == 3`
  * `1 <= a_i, b_i <= n`
  * `a_i != b_i`
  * `1 <= distance_i <= 10^4`
  * There are no repeated edges.
  * There is at least one path between `1` and `n`.

---

## ☕ Java Solutions

### 💡 Approach 1:  Minimum Score of a Path Between Two Cities | Union-Find | Simplified Solution — [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1.java`](./Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1.java)

#### 📝 Explanation

**Intuition**

It is allowed for a $path$ to contain the same road multiple times. Thus, the problem degrades to $minimum~edge$ in the $connected~component$.

To determine the connected components, we can use $\textbf{DSU}$ .

---

Essentially, we $merge$ the group that city $x$ belongs to with the group that city $y$ belongs to.

* Thus, both cities become $connected$ and end up in the $same~group$.

<div align=center>

</div>

> Eventually, the cities that belong to the same group will  share the same $root~node$.

---

Since it's guranteed that there's at least a $path$ between city $1$ and $n$:

- We check whether a city is connected to $Group~1$ (the group that city $1$ belongs).

<div align=center>

</div>

Finally, we take the global $minimum~distance$ over all roads whose two cities belong to $Group ~1$.

---

**Time Complexity:** $O((n+m)\times\alpha(n))$
**Space Complexity:** $O(n)$

<div align=center>

</div>

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/solutions/8374288/)_

```java
import java.util.*;

public class Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1 {
    int find(int[] root, int i) {
        if (root[i] == i)
            return i;
        return root[i] = find(root, root[i]);
    }

    public int minScore(int n, int[][] roads) {
        int[] root = new int[n + 1];
        for (int i = 0; i <= n; i++)
            root[i] = i;

        for (int[] r : roads)
            root[find(root, r[0])] = find(root, r[1]);

        int res = 10001;
        for (int[] r : roads)
            if (find(root, r[0]) == find(root, 1))
                res = Math.min(res, r[2]);

        return res;
    }
}
```

### 💡 Approach 2: Bfs on the connected component | video solution available — [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2.java`](./Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2.java)

#### 📝 Explanation

**Intuition**

steps:
1. we can traverse a road multiple times and we can visit a city multiple times. Also there eist one path between city 1 and n that means they will lie in one component.
-

path is 1 -> 2 -> 1 -> 3 -> 4. so the smallest edge on the path is 2
2. so as we can visit any edge multiple times, that means we can include any edge from the component in the path.
3. so the smallest edge of the component will be our answer.
4. how to find the smallest edge and which component to take ??
- so it is given that city 1 and n have a path so they will lie in 1 component. so we take the component in which city 1 lies.
- then we apply bfs from city 1 and traverse all the edges.
- while traversing we will find the minimum edge and that is our answer.

**Complexity**

- Time complexity:
O(V+E)

- Space complexity:
O(V+E)

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/solutions/8374631/)_

```java
import java.util.*;

public class Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2 {
    public int minScore(int n, int[][] roads) {

        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] road : roads) {
            int u = road[0];
            int v = road[1];
            int w = road[2];

            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        boolean[] vis = new boolean[n + 1];
        Queue<Integer> q = new LinkedList<>();

        q.offer(1);
        vis[1] = true;

        int ans = Integer.MAX_VALUE;

        while (!q.isEmpty()) {

            int node = q.poll();

            for (int[] edge : adj.get(node)) {
                int nei = edge[0];
                int wt = edge[1];

                ans = Math.min(ans, wt);

                if (!vis[nei]) {
                    vis[nei] = true;
                    q.offer(nei);
                }
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2492_minimum_score_of_a_path_between_two_cities/java/Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1Test.java)
- [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2492_minimum_score_of_a_path_between_two_cities/java/Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
