<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1042 — Flower Planting With No Adjacent

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Graph Theory, Graph Coloring*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1042** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory, Graph Coloring | [`Solution1042_FlowerPlantingWithNoAdjacent.java`](./Solution1042_FlowerPlantingWithNoAdjacent.java) | [Open Problem](https://leetcode.com/problems/flower-planting-with-no-adjacent/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` gardens, labeled from `1` to `n`, and an array `paths` where `paths[i] = [x_i, y_i]` describes a bidirectional path between garden `x_i` to garden `y_i`. In each garden, you want to plant one of 4 types of flowers.

All gardens have **at most 3** paths coming into or leaving it.

Your task is to choose a flower type for each garden such that, for any two gardens connected by a path, they have different types of flowers.

Return _**any** such a choice as an array _`answer` _, where_`answer[i]`_is the type of flower planted in the_`(i+1)^th` _garden. The flower types are denoted_`1` _,_`2` _,_`3` _, or_`4` _. It is guaranteed an answer exists._

**Example 1:**
    
    
    **Input:** n = 3, paths = [[1,2],[2,3],[3,1]]
    **Output:** [1,2,3]
    **Explanation:**
    Gardens 1 and 2 have different types.
    Gardens 2 and 3 have different types.
    Gardens 3 and 1 have different types.
    Hence, [1,2,3] is a valid answer. Other valid answers include [1,2,4], [1,4,2], and [3,2,1].
    

**Example 2:**
    
    
    **Input:** n = 4, paths = [[1,2],[3,4]]
    **Output:** [1,2,1,2]
    

**Example 3:**
    
    
    **Input:** n = 4, paths = [[1,2],[2,3],[3,4],[4,1],[1,3],[2,4]]
    **Output:** [1,2,3,4]
    

**Constraints:**

  * `1 <= n <= 10^4`
  * `0 <= paths.length <= 2 * 10^4`
  * `paths[i].length == 2`
  * `1 <= x_i, y_i <= n`
  * `x_i != y_i`
  * Every garden has **at most 3** paths coming into or leaving it.

---

## ☕ Java Solutions

### 💡 Approach 1: Greedy || Better than BFS/DFS||Java — [`Solution1042_FlowerPlantingWithNoAdjacent.java`](./Solution1042_FlowerPlantingWithNoAdjacent.java)

#### 📝 Explanation

**Intuition**

- We need to assign flower types (numbers from 1 to 4) to each garden, ensuring that no two connected gardens have the same flower type.
- For each garden, we'll check its neighbors and determine which flower types are already assigned to them.
- The smallest available flower type (1, 2, 3, or 4) that is not already used by its neighbors will be assigned to the current garden.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

- Build the graph
- create a marked array
- Iterate all the gardens `i`
  - For each garden use an array to mark the flower type adjacent gardens
  - Now, iterate all the flower types and assign the nearest unused flower type to current garden `i`
- return the marked array
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:$$O(N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
  - Building ArrayList- $$O(m+n)$$
  - Marked array - $$O(n)$$
  - Used array - $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/flower-planting-with-no-adjacent/solutions/6460957/)_

```java
import java.util.*;

public class Solution1042_FlowerPlantingWithNoAdjacent {
    public int[] gardenNoAdj(int n, int[][] paths) {
        //build the graph
        ArrayList<ArrayList<Integer>> al =new ArrayList<>();
        for(int i=0;i<n;i++){
            al.add(new ArrayList<>());
        }
        for(int[] path:paths){
            int a = path[0]-1;
            int b =path[1]-1;
            al.get(a).add(b);
            al.get(b).add(a);
        }
        int [] marked = new int[n];
        for(int i=0;i<n;i++){ // loop through each garden and get what colors 
            int []used = new int[5];//check what other gardens are been flowered
            for(int node:al.get(i)){
                if(marked[node]!=0){
                    used[marked[node]]=1;
                }
            }
            for(int col=1;col<=4;col++){//assign the nearest unflowered type
                if(used[col]==0){
                    marked[i]=col;
                    break;
                }
            }
        }
        return marked;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1042_FlowerPlantingWithNoAdjacentTest.java`](../../../../../../test/java/leetcode/arrays/lc_1042_flower_planting_with_no_adjacent/java/Solution1042_FlowerPlantingWithNoAdjacentTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
