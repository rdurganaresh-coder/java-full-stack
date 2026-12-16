<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2923 — Find Champion I

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2923** | 🟢 Easy | Array, Matrix | [`Solution2923_FindChampionI_Approach1.java`](./Solution2923_FindChampionI_Approach1.java) · [`Solution2923_FindChampionI_Approach2.java`](./Solution2923_FindChampionI_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-champion-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` teams numbered from `0` to `n - 1` in a tournament.

Given a **0-indexed** 2D boolean matrix `grid` of size `n * n`. For all `i, j` that `0 <= i, j <= n - 1` and `i != j` team `i` is **stronger** than team `j` if `grid[i][j] == 1`, otherwise, team `j` is **stronger** than team `i`.

Team `a` will be the **champion** of the tournament if there is no team `b` that is stronger than team `a`.

Return _the team that will be the champion of the tournament._

**Example 1:**
    
    
    **Input:** grid = [[0,1],[0,0]]
    **Output:** 0
    **Explanation:** There are two teams in this tournament.
    grid[0][1] == 1 means that team 0 is stronger than team 1. So team 0 will be the champion.
    

**Example 2:**
    
    
    **Input:** grid = [[0,0,1],[1,0,1],[0,0,0]]
    **Output:** 1
    **Explanation:** There are three teams in this tournament.
    grid[1][0] == 1 means that team 1 is stronger than team 0.
    grid[1][2] == 1 means that team 1 is stronger than team 2.
    So team 1 will be the champion.
    

**Constraints:**

  * `n == grid.length`
  * `n == grid[i].length`
  * `2 <= n <= 100`
  * `grid[i][j]` is either `0` or `1`.
  * For all `i grid[i][i]` is `0.`
  * For all `i, j` that `i != j`, `grid[i][j] != grid[j][i]`.
  * The input is generated such that if team `a` is stronger than team `b` and team `b` is stronger than team `c`, then team `a` is stronger than team `c`.

---

## ☕ Java Solutions

### 💡 Approach 1: 💌[C++/Java/Python/JavaScript]🪟🗝️| BEATS 100%⚡⌛🧠 with EASY EXPLANATION✅ — [`Solution2923_FindChampionI_Approach1.java`](./Solution2923_FindChampionI_Approach1.java)

#### 📝 Explanation

**Intuition**

The task is to determine the "champion" in a competition grid. Each row and column represents a player, and `grid[i][j] = 1` means player `i` beats player `j`, while `grid[i][j] = 0` means player `j` beats player `i`.
To find the champion, we assume one player as the winner and update this assumption whenever we find a player who defeats the current assumed winner.

**Approach**

1. Initialize `winner` as 0 (assume player 0 is the champion).
2. Iterate through each `opponent` from 0 to `n-1`:
   - Skip if `opponent` is equal to `winner`.
   - If the current `winner` loses to the `opponent` (`grid[winner][opponent] == 0`):
     - Update `winner` to `opponent`.
3. After the loop, the value of `winner` is the index of the potential champion.
4. Return `winner`.

**Complexity**

- **Time Complexity**: \(O(n)\), where \(n\) is the number of players. We only iterate through all players once.
- **Space Complexity**: \(O(1)\), as we only use a few variables.

_Explanation source: [original post](https://leetcode.com/problems/find-champion-i/solutions/6274654/)_

```java
import java.util.*;

public class Solution2923_FindChampionI_Approach1 {
    public int findChampion(int[][] grid) {
        int winner = 0;
        int n = grid.length;
        for (int opponent = 0; opponent < n; opponent++) {
            if (opponent == winner) continue;
            if (grid[winner][opponent] == 0) {
                winner = opponent;
            }
        }
        return winner;
    }
}
```

### 💡 Approach 2: Easy to Understand Solution || Beginner Friendly Approaches || Beats-->66% — [`Solution2923_FindChampionI_Approach2.java`](./Solution2923_FindChampionI_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/find-champion-i/solutions/6599511/)_

```java
import java.util.*;

public class Solution2923_FindChampionI_Approach2 {
    public int findChampion(int[][] grid) {
        int n=grid.length;
        int max=0;
        int maxTeam=-1;
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(i!=j&&grid[i][j]==1){
                    count++;
                }
            }
            if(count>max){
                max=count;
                maxTeam=i;
            }
        }
        return maxTeam;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2923_FindChampionI_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2923_find_champion_i/java/Solution2923_FindChampionI_Approach1Test.java)
- [`Solution2923_FindChampionI_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2923_find_champion_i/java/Solution2923_FindChampionI_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
