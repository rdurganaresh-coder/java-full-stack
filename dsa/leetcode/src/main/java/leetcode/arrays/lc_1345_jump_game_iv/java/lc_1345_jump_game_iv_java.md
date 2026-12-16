<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1345 — Jump Game IV

### *Arrays, Hashing & Greedy · Array, Hash Table, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1345** | 🔴 Hard | Array, Hash Table, Breadth-First Search | [`Solution1345_JumpGameIv_Approach1.java`](./Solution1345_JumpGameIv_Approach1.java) · [`Solution1345_JumpGameIv_Approach2.java`](./Solution1345_JumpGameIv_Approach2.java) · [`Solution1345_JumpGameIv_Approach3.java`](./Solution1345_JumpGameIv_Approach3.java) | [Open Problem](https://leetcode.com/problems/jump-game-iv/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr`, you are initially positioned at the first index of the array.

In one step you can jump from index `i` to index:

  * `i + 1` where: `i + 1 < arr.length`.
  * `i - 1` where: `i - 1 >= 0`.
  * `j` where: `arr[i] == arr[j]` and `i != j`.



Return _the minimum number of steps_ to reach the **last index** of the array.

Notice that you can not jump outside of the array at any time.

**Example 1:**
    
    
    **Input:** arr = [100,-23,-23,404,100,23,23,23,3,404]
    **Output:** 3
    **Explanation:** You need three jumps from index 0 --> 4 --> 3 --> 9. Note that index 9 is the last index of the array.
    

**Example 2:**
    
    
    **Input:** arr = [7]
    **Output:** 0
    **Explanation:** Start index is the last index. You do not need to jump.
    

**Example 3:**
    
    
    **Input:** arr = [7,6,9,6,9,6,9,7]
    **Output:** 1
    **Explanation:** You can jump directly from index 0 to index 7 which is last index of the array.
    

**Constraints:**

  * `1 <= arr.length <= 5 * 10^4`
  * `-10^8 <= arr[i] <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1345_JumpGameIv_Approach1.java`](./Solution1345_JumpGameIv_Approach1.java)

```java
import java.util.*;

public class Solution1345_JumpGameIv_Approach1 {
    public int minJumps(int[] arr) {
        int n = arr.length;
        if (n <= 1) {
            return 0;
        }

        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < n; i++) {
            graph.computeIfAbsent(arr[i], v -> new LinkedList<>()).add(i);
        }

        List<Integer> curs = new LinkedList<>(); // store current layer
        curs.add(0);
        Set<Integer> visited = new HashSet<>();
        int step = 0;

        // when current layer exists
        while (!curs.isEmpty()) {
            List<Integer> nex = new LinkedList<>();

            // iterate the layer
            for (int node : curs) {
                // check if reached end
                if (node == n - 1) {
                    return step;
                }

                // check same value
                for (int child : graph.get(arr[node])) {
                    if (!visited.contains(child)) {
                        visited.add(child);
                        nex.add(child);
                    }
                }

                // clear the list to prevent redundant search
                graph.get(arr[node]).clear();

                // check neighbors
                if (node + 1 < n && !visited.contains(node + 1)) {
                    visited.add(node + 1);
                    nex.add(node + 1);
                }
                if (node - 1 >= 0 && !visited.contains(node - 1)) {
                    visited.add(node - 1);
                    nex.add(node - 1);
                }
            }

            curs = nex;
            step++;
        }

        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1345_JumpGameIv_Approach2.java`](./Solution1345_JumpGameIv_Approach2.java)

```java
import java.util.*;

public class Solution1345_JumpGameIv_Approach2 {
    public static int minJumps(int[] arr) {
        int n = arr.length;
        if (n <= 1) {
            return 0;
        }

        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < n; i++) {
            graph.computeIfAbsent(arr[i], v -> new LinkedList<>()).add(i);
        }

        HashSet<Integer> curs = new HashSet<>(); // store layers from start
        curs.add(0);
        Set<Integer> visited = new HashSet<>();
        visited.add(0);
        visited.add(n - 1);
        int step = 0;

        HashSet<Integer> other = new HashSet<>(); // store layers from end
        other.add(n - 1);

        // when current layer exists
        while (!curs.isEmpty()) {
            // search from the side with fewer nodes
            if (curs.size() > other.size()) {
                HashSet<Integer> tmp = curs;
                curs = other;
                other = tmp;
            }

            HashSet<Integer> nex = new HashSet<>();

            // iterate the layer
            for (int node : curs) {

                // check same value
                for (int child : graph.get(arr[node])) {
                    if (other.contains(child)) {
                        return step + 1;
                    }
                    if (!visited.contains(child)) {
                        visited.add(child);
                        nex.add(child);
                    }
                }

                // clear the list to prevent redundant search
                graph.get(arr[node]).clear();

                // check neighbors
                if (other.contains(node + 1) || other.contains(node - 1)) {
                    return step + 1;
                }

                if (node + 1 < n && !visited.contains(node + 1)) {
                    visited.add(node + 1);
                    nex.add(node + 1);
                }
                if (node - 1 >= 0 && !visited.contains(node - 1)) {
                    visited.add(node - 1);
                    nex.add(node - 1);
                }
            }

            curs = nex;
            step++;
        }

        return -1;
    }
}
```

### 💡 Approach 3: Simple BFS solution  || Why BFS || Why DFS will fail with code || 🔥 — [`Solution1345_JumpGameIv_Approach3.java`](./Solution1345_JumpGameIv_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Intuition

From any index i, you can jump to three types of positions:
- i - 1
- i + 1
- Any index j where arr[j] == arr[i]

Each jump costs exactly 1 move.

So the problem becomes:

Find the minimum number of moves needed to reach index n - 1 from index 0.

This is a classic shortest path in an unweighted graph problem.

Each index is a node.
Each valid jump is an edge.
Every edge has weight 1.

Whenever all edges have equal weight, BFS is the optimal algorithm.

**Why BFS?**

BFS explores nodes level by level.

Level 0 → indices reachable in 0 jumps
Level 1 → indices reachable in 1 jump
Level 2 → indices reachable in 2 jumps
...

The first time BFS reaches the last index, it is guaranteed to be using the minimum number of jumps.

**Why DFS Fails**

DFS goes as deep as possible before exploring alternatives.

It may follow a very long path first:

0 → 1 → 2 → 3 → 4 → 5 → ...

while a much shorter path exists:

0 → 4 → 9

DFS has no natural guarantee that the first solution found is optimal.

**Why mp[arr[node]].clear() Is Critical**

Suppose value 7 occurs at 10,000 indices.

Without clearing, every time one of those indices is visited, you iterate over all 10,000 positions again.

With clearing, that expensive scan happens only once.

**DFS  CODE**

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**BFS Code**

_Explanation source: [original post](https://leetcode.com/problems/jump-game-iv/solutions/8260057/)_

```java
import java.util.*;

public class Solution1345_JumpGameIv_Approach3 {
    public int minJumps(int[] arr) {
        int n = arr.length;
        if (n == 1) return 0;

        Map<Integer, List<Integer>> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            mp.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, 0});

        boolean[] vis = new boolean[n];
        vis[0] = true;

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int node = curr[0];
            int dist = curr[1];

            if (node == n - 1) return dist;

            if (node - 1 >= 0 && !vis[node - 1]) {
                vis[node - 1] = true;
                q.offer(new int[]{node - 1, dist + 1});
            }

            if (node + 1 < n && !vis[node + 1]) {
                vis[node + 1] = true;
                q.offer(new int[]{node + 1, dist + 1});
            }

            for (int next : mp.get(arr[node])) {
                if (!vis[next]) {
                    vis[next] = true;
                    q.offer(new int[]{next, dist + 1});
                }
            }

            mp.get(arr[node]).clear();
        }

        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1345_JumpGameIv_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1345_jump_game_iv/java/Solution1345_JumpGameIv_Approach1Test.java)
- [`Solution1345_JumpGameIv_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1345_jump_game_iv/java/Solution1345_JumpGameIv_Approach2Test.java)
- [`Solution1345_JumpGameIv_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1345_jump_game_iv/java/Solution1345_JumpGameIv_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
