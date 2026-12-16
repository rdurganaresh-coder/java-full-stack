[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1042 — Flower Planting With No Adjacent (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1042_FlowerPlantingWithNoAdjacent_test.py`](../../../../../../test/python/arrays/lc_1042_flower_planting_with_no_adjacent/Solution1042_FlowerPlantingWithNoAdjacent_test.py)

### 🐍 Python 1: Python 🔥 || Greedy Coloring 🎨 || Super Easy 😊 || Beginner Friendly ⛳️ — [`Solution1042_FlowerPlantingWithNoAdjacent.py`](./Solution1042_FlowerPlantingWithNoAdjacent.py)

#### 📝 Explanation

**🌸 Flower Planting With No Adjacent**

---

**🧠 Intuition**

We have:

* `n` gardens (numbered `1` to `n`)
* Each garden needs **one flower type**
* There are **4 flower types** available
* **Adjacent gardens cannot have the same flower**

💡 Key observation:

* Each garden has **at most 3 neighbors**
* Since we have **4 flower types**, we can **always pick at least one valid flower**

So the plan is:

> For each garden, choose the **smallest flower type** that is **not used by its neighbors**.

This is a classic **greedy graph coloring** problem.

---

**📐 Simple Visualization**

If:

* Garden 1 → 🌸1
* Garden 2 → 🌸2

Then Garden 3 can safely take 🌸3 or 🌸4.

---

**⚙️ Approach (Greedy Coloring)**

1. **Build the graph**

   * Each garden is a node
   * Each path represents a bidirectional edge
2. Ensure all gardens exist in the graph (even isolated ones)
3. Create an `answer` array to store flower types
4. For each garden `i` from `1` to `n`:

   * Collect all flower types already used by its neighbors
   * Choose the **first flower from `1 to 4`** that is not used
5. Return the result (excluding index `0`)

---

**📊 Complexity**

* **Time Complexity:**

  O(n)

  Each garden checks at most 3 neighbors.

* **Space Complexity:**

  O(n)

  Used by the graph and answer array.

---

**🧑‍💻 Code**

---

**⭐ Why Beginners Like This Solution**

✔ Simple greedy idea
✔ No DFS / BFS required
✔ Guaranteed solution (4 colors > 3 neighbors)
✔ Easy to implement and understand

Your support really helps me keep sharing beginner-friendly content 😄

_Explanation source: [original post](https://leetcode.com/problems/flower-planting-with-no-adjacent/solutions/7528069/)_

```python
class Solution1042_FlowerPlantingWithNoAdjacent:
    def gardenNoAdj(self, n: int, paths: List[List[int]]) -> List[int]:
        graph = {}

        for u, v in paths:
            if u not in graph:
                graph[u] = []
            if v not in graph:
                graph[v] = []

            graph[u].append(v)
            graph[v].append(u)

        for node in range(1, n+1):
            if node not in graph:
                graph[node] = []

        answer = [0] * (n+1)

        for i in range(1, n+1):
            used = set(answer[nei] for nei in graph[i])

            for flower in range(1, 5):
                if flower not in used:
                    answer[i] = flower
                    break

        return answer[1:]
```
