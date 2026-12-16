<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2924 — Find Champion II

### *Arrays, Hashing & Greedy · Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2924** | 🟡 Medium | Graph Theory | [`Solution2924_FindChampionIi_Approach1.java`](./Solution2924_FindChampionIi_Approach1.java) · [`Solution2924_FindChampionIi_Approach2.java`](./Solution2924_FindChampionIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-champion-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` teams numbered from `0` to `n - 1` in a tournament; each team is also a node in a **DAG**.

You are given the integer `n` and a **0-indexed** 2D integer array `edges` of length `m` representing the **DAG** , where `edges[i] = [u_i, v_i]` indicates that there is a directed edge from team `u_i` to team `v_i` in the graph.

A directed edge from `a` to `b` in the graph means that team `a` is **stronger** than team `b` and team `b` is **weaker** than team `a`.

Team `a` will be the **champion** of the tournament if there is no team `b` that is **stronger** than team `a`.

Return _the team that will be the**champion** of the tournament if there is a **unique** champion, otherwise, return _`-1` _._

**Notes**

  * A **cycle** is a series of nodes `a_1, a_2, ..., a_n, a_n+1` such that node `a_1` is the same node as node `a_n+1`, the nodes `a_1, a_2, ..., a_n` are distinct, and there is a directed edge from the node `a_i` to node `a_i+1` for every `i` in the range `[1, n]`.
  * A **DAG** is a directed graph that does not have any **cycle**.



**Example 1:**

![](./images/lc_2924_find_champion_ii_img1.png)
    
    
    **Input:** n = 3, edges = [[0,1],[1,2]]
    **Output:** 0
    **Explanation:** Team 1 is weaker than team 0. Team 2 is weaker than team 1. So the champion is team 0.
    

**Example 2:**

![](./images/lc_2924_find_champion_ii_img2.png)
    
    
    **Input:** n = 4, edges = [[0,2],[1,3],[1,2]]
    **Output:** -1
    **Explanation:** Team 2 is weaker than team 0 and team 1. Team 3 is weaker than team 1. But team 1 and team 0 are not weaker than any other teams. So the answer is -1.
    

**Constraints:**

  * `1 <= n <= 100`
  * `m == edges.length`
  * `0 <= m <= n * (n - 1) / 2`
  * `edges[i].length == 2`
  * `0 <= edge[i][j] <= n - 1`
  * `edges[i][0] != edges[i][1]`
  * The input is generated such that if team `a` is stronger than team `b`, team `b` is not stronger than team `a`.
  * The input is generated such that if team `a` is stronger than team `b` and team `b` is stronger than team `c`, then team `a` is stronger than team `c`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2924_FindChampionIi_Approach1.java`](./Solution2924_FindChampionIi_Approach1.java)

```java
import java.util.*;

public class Solution2924_FindChampionIi_Approach1 {

    public int findChampion(int n, int[][] edges) {
        // Initialize the indegree array to track the number of incoming edges for each team
        int[] indegree = new int[n];

        // Store the indegree of each team
        for (int[] edge : edges) {
            indegree[edge[1]]++;
        }

        int champ = -1;
        int champCount = 0;

        // Iterate through all teams to find those with an indegree of 0
        for (int i = 0; i < n; i++) {
            // If the team can be a champion, store the team number and increment the count
            if (indegree[i] == 0) {
                champCount++;
                champ = i;
            }
        }

        // If more than one team can be a champion, return -1, otherwise return the champion team number
        return champCount > 1 ? -1 : champ;
    }
}
```

### 💡 Approach 2: 🏆✅ **Clean & Simple – In-degree Based Solution** — [`Solution2924_FindChampionIi_Approach2.java`](./Solution2924_FindChampionIi_Approach2.java)

#### 📝 Explanation

**🔍Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
In this problem, we are given a tournament in which there are `n` players, and the result of the games is provided as a list of directed edges. Each edge `[a, b]` indicates that **player `a` defeated player `b`**.

Our goal is to find the **champion** of the tournament — the player who has never been defeated by any other player. To put it simply, we are looking for a player who has **zero incoming edges**. This is because incoming edges to a player indicate that they were defeated by someone.

- **What does it mean for a player to have zero incoming edges?**
   - If a player has **zero incoming edges**, this means that no other player defeated them in the tournament.
   - This is crucial because the **champion** should be undefeated — meaning no player has an edge directed towards them.

- **Why is this the key to solving the problem?**
   - A player with zero incoming edges might be the champion, but we need to ensure that there is **exactly one player with zero incoming edges**. If there are multiple players or none with zero incoming edges, then there is no clear champion, and we return `-1`.

Thus, the core intuition is that the **champion** is the only player with zero incoming edges, and there must be **exactly one** such player for it to be valid.

**🧠😎Approach**

<!-- Describe your approach to solving the problem. -->
To solve this problem, we can break it down into a few key steps:

1. **Track In-degrees for Each Player**:
   - We can use an array `degree[]` to track the **in-degree** (number of incoming edges) for each player. Initially, all players have an in-degree of `0`.

2. **Process the Edges**:
   - For each edge `[a, b]`, we know that **player `a` defeated player `b`**, so we increase `degree[b]` by `1`.
   - This way, after processing all the edges, each player will have an in-degree that represents how many players have defeated them.

3. **Check for Zero In-degree Players**:
   - After processing all the edges, the player who has `degree[i] == 0` has never been defeated by any other player.
   - We need to count how many players have `degree[i] == 0`.
     - If **exactly one** player has zero in-degrees, then this player is the champion.
     - If there are **multiple** or **no** players with zero in-degrees, there is no clear champion, and we return `-1`.

4. **Edge Case Considerations**:
   - If there's more than one player with zero in-degrees, it means that there isn't a single person who is undefeated, so we should return `-1`.
   - If no players have zero in-degrees, it means everyone has been defeated by someone else, and again we should return `-1`.

This solution runs efficiently with a time complexity of `O(n + e)`, where `n` is the number of players, and `e` is the number of edges (games played).

**Complexity**

⏱️ **Time & Space Complexity**

- **Time:** `O(n + e)` — where `n` is number of players, `e` is number of edges.
- **Space:** `O(n)` — for the `degree[]` array.

**💬 **Final Notes**

- Simple, no graph libraries, no extra data structures.
- You **don’t need a full graph** to solve this problem — just track in-degrees.
- Clean and very readable ✅

---

Happy coding😄!

_Explanation source: [original post](https://leetcode.com/problems/find-champion-ii/solutions/6730389/)_

```java
import java.util.*;

public class Solution2924_FindChampionIi_Approach2 {
    public int findChampion(int n, int[][] edges) {
        // Step 1: Create an array to track the in-degree (number of defeats) for each player
        int[] degree = new int[n];
        
        // Step 2: Process the edges to count the number of defeats (incoming edges) for each player
        for (int[] edge : edges) {
            // 'from' represents the player who defeated someone, and 'to' is the player who was defeated
            int from = edge[0];
            int to = edge[1];
            
            // Increase the in-degree of the player who was defeated (to)
            degree[to]++;
        }
        
        // Step 3: Now, we need to check who has zero in-degrees (i.e., who was never defeated)
        int count = 0;  // To count how many players have zero defeats (zero in-degree)
        int first = -1; // To store the first player with zero defeats (if any)
        
        for (int i = 0; i < n; i++) {
            // If degree[i] == 0, it means this player was never defeated (zero in-degree)
            if (degree[i] == 0) {
                count++; // Increase the count of players with zero defeats
                if (first == -1) {
                    // If it's the first player with zero defeats, store their index
                    first = i;
                }
            }
        }
        
        // Step 4: Return the champion if exactly one player has zero defeats, else return -1
        // If count is 1, then 'first' holds the index of the champion (undefeated player)
        return count == 1 ? first : -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2924_FindChampionIi_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2924_find_champion_ii/java/Solution2924_FindChampionIi_Approach1Test.java)
- [`Solution2924_FindChampionIi_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2924_find_champion_ii/java/Solution2924_FindChampionIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
