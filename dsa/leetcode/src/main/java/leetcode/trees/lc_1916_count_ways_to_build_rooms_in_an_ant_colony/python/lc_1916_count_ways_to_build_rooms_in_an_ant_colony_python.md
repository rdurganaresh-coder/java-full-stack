[← Back to Trees & Tries](../../README.md)

# 🧩 #1916 — Count Ways to Build Rooms in an Ant Colony (Python)

## 📖 Problem Statement

You are an ant tasked with adding `n` new rooms numbered `0` to `n-1` to your colony. You are given the expansion plan as a **0-indexed** integer array of length `n`, `prevRoom`, where `prevRoom[i]` indicates that you must build room `prevRoom[i]` before building room `i`, and these two rooms must be connected **directly**. Room `0` is already built, so `prevRoom[0] = -1`. The expansion plan is given such that once all the rooms are built, every room will be reachable from room `0`.

You can only build **one room** at a time, and you can travel freely between rooms you have **already built** only if they are **connected**. You can choose to build **any room** as long as its **previous room** is already built.

Return _the**number of different orders** you can build all the rooms in_. Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](../java/images/lc_1916_count_ways_to_build_rooms_in_an_ant_colony_img1.jpg)
    
    

    **Input:** prevRoom = [-1,0,1]

    **Output:** 1

    **Explanation:** There is only one way to build the additional rooms: 0 → 1 → 2

    

**Example 2:**

**![](../java/images/lc_1916_count_ways_to_build_rooms_in_an_ant_colony_img2.jpg)**
    
    

    **Input:** prevRoom = [-1,0,0,1,2]

    **Output:** 6

    **Explanation:** The 6 ways are:

    0 → 1 → 3 → 2 → 4

    0 → 2 → 4 → 1 → 3

    0 → 1 → 2 → 3 → 4

    0 → 1 → 2 → 4 → 3

    0 → 2 → 1 → 3 → 4

    0 → 2 → 1 → 4 → 3

    

**Constraints:**

  * `n == prevRoom.length`
  * `2 <= n <= 10^5`
  * `prevRoom[0] == -1`
  * `0 <= prevRoom[i] < n` for all `1 <= i < n`
  * Every room is reachable from room `0` once all the rooms are built.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1_test.py`](../../../../../../test/python/trees/lc_1916_count_ways_to_build_rooms_in_an_ant_colony/Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1_test.py) · [`Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2_test.py`](../../../../../../test/python/trees/lc_1916_count_ways_to_build_rooms_in_an_ant_colony/Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2_test.py)

### 🐍 Python 1: Count Ways to Build Rooms in an Ant Colony — Combinatorics & Tree DP Optimization. — [`Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1.py`](./Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-ways-to-build-rooms-in-an-ant-colony/solutions/8142741/)_

```python
class Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1:
    def waysToBuildRooms(self, prevRoom: List[int]) -> int:
        tree = defaultdict(list)
        for i, x in enumerate(prevRoom): tree[x].append(i)

        def fn(n): 
            """Return number of nodes and ways to build sub-tree."""
            if not tree[n]: return 1, 1 # leaf 
            c, m = 0, 1
            for nn in tree[n]: 
                cc, mm = fn(nn)
                c += cc
                m = (m * comb(c, cc) * mm) % 1_000_000_007
            return c+1, m

        return fn(0)[1]
```

### 🐍 Python 2: Counting Build Orders Using DFS and Combinatorics — [`Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2.py`](./Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2.py)

#### 📝 Explanation

**Intuition**

The rooms form a tree where each room (except room `0`) has exactly one parent given by `prevRoom`.
A room can only be built after its parent is built, which creates dependency constraints.

For each subtree, we want to count how many valid orders exist to build all its rooms while respecting these constraints.
If a node has several child subtrees, each subtree can be built in many valid ways internally, but their build orders can also be interleaved.

The key idea is:
- Compute the number of ways for each subtree.
- When combining two subtrees, count how many ways their build sequences can be interleaved.

This interleaving count is given by combinations.

**Approach**

1. Build an adjacency list representing the tree from `prevRoom`.
2. Precompute factorials and inverse factorials modulo \(10^9 + 7\) to allow fast computation of combinations.
3. Perform a DFS from the root (room `0`).
4. For each node:
   - Track the current subtree size (`size`) and number of valid ways (`ways`).
   - Recursively process each child.
   - Multiply the number of ways from the child subtree.
   - Multiply by the number of ways to interleave the nodes of the current subtree and the child subtree:

     \[
     \binom{size + s - 1}{s}
     \]

     where `s` is the size of the child subtree.
5. Update the total subtree size.
6. Return the number of ways for the root.

**Complexity**

- Time complexity:
  \(O(n)\)
  - Precomputing factorials takes \(O(n)\).
  - DFS visits each node once.

- Space complexity:
  \(O(n)\)
  - For the adjacency list, factorial arrays, and recursion stack.

_Explanation source: [original post](https://leetcode.com/problems/count-ways-to-build-rooms-in-an-ant-colony/solutions/7634716/)_

```python
class Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2:
    def waysToBuildRooms(self, prevRoom):
        MOD = 10**9 + 7
        n = len(prevRoom)

        g = defaultdict(list)
        for i in range(1, n):
            g[prevRoom[i]].append(i)

        fact = [1] * (n + 1)
        inv_fact = [1] * (n + 1)

        for i in range(1, n + 1):
            fact[i] = fact[i - 1] * i % MOD

        inv_fact[n] = pow(fact[n], MOD - 2, MOD)
        for i in range(n, 0, -1):
            inv_fact[i - 1] = inv_fact[i] * i % MOD

        def comb(n, k):
            return fact[n] * inv_fact[k] % MOD * inv_fact[n - k] % MOD

        def dfs(u):
            size = 1
            ways = 1

            for v in g[u]:
                s, w = dfs(v)

                ways = ways * w % MOD
                ways = ways * comb(size + s - 1, s) % MOD

                size += s

            return size, ways

        return dfs(0)[1]
```
