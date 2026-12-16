[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2976 — Minimum Cost to Convert String I (Python)

## 📖 Problem Statement

You are given two **0-indexed** strings `source` and `target`, both of length `n` and consisting of **lowercase** English letters. You are also given two **0-indexed** character arrays `original` and `changed`, and an integer array `cost`, where `cost[i]` represents the cost of changing the character `original[i]` to the character `changed[i]`.

You start with the string `source`. In one operation, you can pick a character `x` from the string and change it to the character `y` at a cost of `z` **if** there exists **any** index `j` such that `cost[j] == z`, `original[j] == x`, and `changed[j] == y`.

Return _the**minimum** cost to convert the string _`source` _to the string_`target` _using**any** number of operations. If it is impossible to convert_ `source` _to_ `target`, _return_ `-1`.

**Note** that there may exist indices `i`, `j` such that `original[j] == original[i]` and `changed[j] == changed[i]`.

**Example 1:**
    
    
    **Input:** source = "abcd", target = "acbe", original = ["a","b","c","c","e","d"], changed = ["b","c","b","e","b","e"], cost = [2,5,5,1,2,20]
    **Output:** 28
    **Explanation:** To convert the string "abcd" to string "acbe":
    - Change value at index 1 from 'b' to 'c' at a cost of 5.
    - Change value at index 2 from 'c' to 'e' at a cost of 1.
    - Change value at index 2 from 'e' to 'b' at a cost of 2.
    - Change value at index 3 from 'd' to 'e' at a cost of 20.
    The total cost incurred is 5 + 1 + 2 + 20 = 28.
    It can be shown that this is the minimum possible cost.
    

**Example 2:**
    
    
    **Input:** source = "aaaa", target = "bbbb", original = ["a","c"], changed = ["c","b"], cost = [1,2]
    **Output:** 12
    **Explanation:** To change the character 'a' to 'b' change the character 'a' to 'c' at a cost of 1, followed by changing the character 'c' to 'b' at a cost of 2, for a total cost of 1 + 2 = 3. To change all occurrences of 'a' to 'b', a total cost of 3 * 4 = 12 is incurred.
    

**Example 3:**
    
    
    **Input:** source = "abcd", target = "abce", original = ["a"], changed = ["e"], cost = [10000]
    **Output:** -1
    **Explanation:** It is impossible to convert source to target because the value at index 3 cannot be changed from 'd' to 'e'.
    

**Constraints:**

  * `1 <= source.length == target.length <= 10^5`
  * `source`, `target` consist of lowercase English letters.
  * `1 <= cost.length == original.length == changed.length <= 2000`
  * `original[i]`, `changed[i]` are lowercase English letters.
  * `1 <= cost[i] <= 10^6`
  * `original[i] != changed[i]`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2976_MinimumCostToConvertStringI_Approach1_test.py`](../../../../../../test/python/graphs/lc_2976_minimum_cost_to_convert_string_i/Solution2976_MinimumCostToConvertStringI_Approach1_test.py) · [`Solution2976_MinimumCostToConvertStringI_Approach2_test.py`](../../../../../../test/python/graphs/lc_2976_minimum_cost_to_convert_string_i/Solution2976_MinimumCostToConvertStringI_Approach2_test.py) · [`Solution2976_MinimumCostToConvertStringI_Approach3_test.py`](../../../../../../test/python/graphs/lc_2976_minimum_cost_to_convert_string_i/Solution2976_MinimumCostToConvertStringI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2976_MinimumCostToConvertStringI_Approach1.py`](./Solution2976_MinimumCostToConvertStringI_Approach1.py)

```python
class Solution2976_MinimumCostToConvertStringI_Approach1:
    def minimumCost(
        self,
        source: str,
        target: str,
        original: List[str],
        changed: List[str],
        cost: List[int],
    ) -> int:
        # Create a graph representation of character conversions
        adjacency_list = [[] for _ in range(26)]

        # Populate the adjacency list with character conversions
        conversion_count = len(original)
        for i in range(conversion_count):
            adjacency_list[ord(original[i]) - ord("a")].append(
                (ord(changed[i]) - ord("a"), cost[i])
            )

        # Calculate shortest paths for all possible character conversions
        min_conversion_costs = [
            self._dijkstra(i, adjacency_list) for i in range(26)
        ]

        # Calculate the total cost of converting source to target
        total_cost = 0
        for s, t in zip(source, target):
            if s != t:
                char_conversion_cost = min_conversion_costs[ord(s) - ord("a")][
                    ord(t) - ord("a")
                ]
                if char_conversion_cost == float("inf"):
                    return -1  # Conversion not possible
                total_cost += char_conversion_cost

        return total_cost

    def _dijkstra(
        self, start_char: int, adjacency_list: List[List[tuple]]
    ) -> List[int]:
        # Priority queue to store characters with their conversion cost, sorted by cost
        priority_queue = [(0, start_char)]

        # List to store the minimum conversion cost to each character
        min_costs = [float("inf")] * 26

        while priority_queue:
            current_cost, current_char = heapq.heappop(priority_queue)

            if min_costs[current_char] != float("inf"):
                continue

            min_costs[current_char] = current_cost

            # Explore all possible conversions from the current character
            for target_char, conversion_cost in adjacency_list[current_char]:
                new_total_cost = current_cost + conversion_cost

                # If we found a cheaper conversion, update its cost
                if min_costs[target_char] == float("inf"):
                    heapq.heappush(
                        priority_queue, (new_total_cost, target_char)
                    )

        # Return the list of minimum conversion costs from the starting character to all others
        return min_costs
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2976_MinimumCostToConvertStringI_Approach2.py`](./Solution2976_MinimumCostToConvertStringI_Approach2.py)

```python
class Solution2976_MinimumCostToConvertStringI_Approach2:
    def minimumCost(
        self,
        source: str,
        target: str,
        original: List[str],
        changed: List[str],
        cost: List[int],
    ) -> int:
        # Initialize result to store the total minimum cost
        total_cost = 0

        # Initialize a 2D list to store the minimum transformation cost
        # between any two characters
        min_cost = [[float("inf")] * 26 for _ in range(26)]

        # Fill the initial transformation costs from the given original,
        # changed, and cost arrays
        for orig, chg, cst in zip(original, changed, cost):
            start_char = ord(orig) - ord("a")
            end_char = ord(chg) - ord("a")
            min_cost[start_char][end_char] = min(
                min_cost[start_char][end_char], cst
            )

        # Use Floyd-Warshall algorithm to find the shortest path between any
        # two characters
        for k in range(26):
            for i in range(26):
                for j in range(26):
                    min_cost[i][j] = min(
                        min_cost[i][j], min_cost[i][k] + min_cost[k][j]
                    )

        # Calculate the total minimum cost to transform the source string to
        # the target string
        for src, tgt in zip(source, target):
            if src == tgt:
                continue
            source_char = ord(src) - ord("a")
            target_char = ord(tgt) - ord("a")

            # If the transformation is not possible, return -1
            if min_cost[source_char][target_char] == float("inf"):
                return -1
            total_cost += min_cost[source_char][target_char]

        return total_cost
```

### 🐍 Python 3: Floyd-Warshall Algorithm | 8ms Beats 99% — [`Solution2976_MinimumCostToConvertStringI_Approach3.py`](./Solution2976_MinimumCostToConvertStringI_Approach3.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
To solve this problem efficiently, we can model the character transformations as a **shortest path problem on a graph**.
1. **Graph Representation**:
    * Treat the 26 lowercase English letters ('a' through 'z') as nodes in a directed graph.
    * The `original` and `changed` arrays describe the edges, where cost is the edge weight.
    * Since the number of nodes is very small (26), we can compute the minimum cost to convert any character to any other character.
2. **All-Pairs Shortest Path**:
    * Use the **Floyd-Warshall algorithm** to compute the shortest path between every pair of characters. This handles intermediate conversions (e.g., 'a' $\to$ 'b' $\to$ 'c') automatically.
    * Initialize a $26 \times 26$ distance matrix with infinity ($\infty$), setting the diagonal to 0.
    * Populate the matrix with the initial costs given. If multiple costs exist for the same transformation, keep the minimum.
    * Run the algorithm to relax the edges and find optimal paths.
3. **Calculate Total Cost**:
    * Iterate through the `source` and `target` strings.
    * For each position $i$, check the precomputed minimum cost to change `source[i]` to `target[i]`.
    * If the cost is $ \infty $, return `-1` (impossible).Otherwise, add the cost to the total.

---

**Note:**  The Floyd-Warshall approach with $O(\Sigma^3)$ is already optimal for this problem because the alphabet size ($\Sigma = 26$) is very small and constant. $26^3$ is negligible compared to scanning the input string. However, we can achieve practical runtime optimization by removing the overhead of the Standard Template Library (STL).

**Optimization Techniques Applied**

1. **Static Arrays**: Replacing std::vector with raw C-style `arrays (dist[26][26])` eliminates dynamic memory allocation and improves CPU cache locality.
2. **Constant Optimization**: The triple loop for 26 nodes is small enough that the compiler can unroll and vectorize it efficiently without the overhead of priority queues used in Dijkstra's algorithm.

---

**Complexity**

- Time complexity: $O(N + M + \Sigma^3)$
    * N: Length of the `source` string (iteration to calculate sum).
    * $M$: Length of the `original` array (initial graph build).
    * $\Sigma$: Size of the alphabet (26). The Floyd-Warshall part takes $26^3$ operations, which is constant time ($ \approx 17,576$ ops).
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(\Sigma^2)$ or $O(1)$
    - We only need a $26 \times 26$ matrix to store the costs.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-convert-string-i/solutions/7532871/)_

```python
class Solution2976_MinimumCostToConvertStringI_Approach3:
    def minimumCost(self, source: str, target: str, original: list[str], changed: list[str], cost: list[int]) -> int:
        inf = float('inf')
        dist = [[inf] * 26 for _ in range(26)]

        for i in range(26):
            dist[i][i] = 0

        for o, c, z in zip(original, changed, cost):
            u = ord(o) - 97
            v = ord(c) - 97
            dist[u][v] = min(dist[u][v], z)

        for k in range(26):
            for i in range(26):
                if dist[i][k] == inf:
                    continue
                for j in range(26):
                    if dist[k][j] != inf:
                        dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])

        total_cost = 0
        for s_char, t_char in zip(source, target):
            u = ord(s_char) - 97
            v = ord(t_char) - 97
            if u == v:
                continue
            if dist[u][v] == inf:
                return -1
            total_cost += dist[u][v]

        return total_cost
```
