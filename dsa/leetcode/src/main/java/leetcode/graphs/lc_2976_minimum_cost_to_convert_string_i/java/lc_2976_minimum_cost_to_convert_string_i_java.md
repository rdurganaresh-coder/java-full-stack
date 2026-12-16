<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2976 — Minimum Cost to Convert String I

### *Graphs & Shortest Path · Array, String, Graph Theory, Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2976** | 🟡 Medium | Array, String, Graph Theory, Shortest Path | [`Solution2976_MinimumCostToConvertStringI_Approach1.java`](./Solution2976_MinimumCostToConvertStringI_Approach1.java) · [`Solution2976_MinimumCostToConvertStringI_Approach2.java`](./Solution2976_MinimumCostToConvertStringI_Approach2.java) · [`Solution2976_MinimumCostToConvertStringI_Approach3.java`](./Solution2976_MinimumCostToConvertStringI_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-convert-string-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2976_MinimumCostToConvertStringI_Approach1.java`](./Solution2976_MinimumCostToConvertStringI_Approach1.java)

```java
import java.util.*;

public class Solution2976_MinimumCostToConvertStringI_Approach1 {

    public long minimumCost(
        String source,
        String target,
        char[] original,
        char[] changed,
        int[] cost
    ) {
        // Create a graph representation of character conversions
        List<int[]>[] adjacencyList = new List[26];
        for (int i = 0; i < 26; i++) {
            adjacencyList[i] = new ArrayList<>();
        }

        // Populate the adjacency list with character conversions
        int conversionCount = original.length;
        for (int i = 0; i < conversionCount; i++) {
            adjacencyList[original[i] - 'a'].add(
                    new int[] { changed[i] - 'a', cost[i] }
                );
        }

        // Calculate shortest paths for all possible character conversions
        long[][] minConversionCosts = new long[26][26];
        for (int i = 0; i < 26; i++) {
            minConversionCosts[i] = dijkstra(i, adjacencyList);
        }

        // Calculate the total cost of converting source to target
        long totalCost = 0;
        int stringLength = source.length();
        for (int i = 0; i < stringLength; i++) {
            if (source.charAt(i) != target.charAt(i)) {
                long charConversionCost =
                    minConversionCosts[source.charAt(i) - 'a'][target.charAt(
                            i
                        ) -
                        'a'];
                if (charConversionCost == -1) {
                    return -1; // Conversion not possible
                }
                totalCost += charConversionCost;
            }
        }
        return totalCost;
    }

    // Find minimum conversion costs from a starting character to all other characters
    private long[] dijkstra(int startChar, List<int[]>[] adjacencyList) {
        // Priority queue to store characters with their conversion cost, sorted by cost
        PriorityQueue<Pair<Long, Integer>> priorityQueue = new PriorityQueue<>(
            (e1, e2) -> Long.compare(e1.getKey(), e2.getKey())
        );

        // Initialize the starting character with cost 0
        priorityQueue.add(new Pair<>(0L, startChar));

        // Array to store the minimum conversion cost to each character
        long[] minCosts = new long[26];
        // Initialize all costs to -1 (unreachable)
        Arrays.fill(minCosts, -1L);

        while (!priorityQueue.isEmpty()) {
            Pair<Long, Integer> currentPair = priorityQueue.poll();
            long currentCost = currentPair.getKey();
            int currentChar = currentPair.getValue();

            if (
                minCosts[currentChar] != -1L &&
                minCosts[currentChar] < currentCost
            ) continue;

            // Explore all possible conversions from the current character
            for (int[] conversion : adjacencyList[currentChar]) {
                int targetChar = conversion[0];
                long conversionCost = conversion[1];
                long newTotalCost = currentCost + conversionCost;

                // If we found a cheaper conversion, update its cost
                if (
                    minCosts[targetChar] == -1L ||
                    newTotalCost < minCosts[targetChar]
                ) {
                    minCosts[targetChar] = newTotalCost;
                    // Add the updated conversion to the queue for further exploration
                    priorityQueue.add(new Pair<>(newTotalCost, targetChar));
                }
            }
        }
        // Return the array of minimum conversion costs from the starting character to all others
        return minCosts;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2976_MinimumCostToConvertStringI_Approach2.java`](./Solution2976_MinimumCostToConvertStringI_Approach2.java)

```java
import java.util.*;

public class Solution2976_MinimumCostToConvertStringI_Approach2 {

    public long minimumCost(
        String source,
        String target,
        char[] original,
        char[] changed,
        int[] cost
    ) {
        // Initialize result to store the total minimum cost
        long totalCost = 0;

        // Initialize a 2D array to store the minimum conversion cost
        // between any two characters
        long[][] minCost = new long[26][26];
        for (long[] row : minCost) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // Fill the initial conversion costs from the given original,
        // changed, and cost arrays
        for (int i = 0; i < original.length; ++i) {
            int startChar = original[i] - 'a';
            int endChar = changed[i] - 'a';
            minCost[startChar][endChar] = Math.min(
                minCost[startChar][endChar],
                (long) cost[i]
            );
        }

        // Use Floyd-Warshall algorithm to find the shortest path between any
        // two characters
        for (int k = 0; k < 26; ++k) {
            for (int i = 0; i < 26; ++i) {
                for (int j = 0; j < 26; ++j) {
                    minCost[i][j] = Math.min(
                        minCost[i][j],
                        minCost[i][k] + minCost[k][j]
                    );
                }
            }
        }

        // Calculate the total minimum cost to transform the source string to
        // the target string
        for (int i = 0; i < source.length(); ++i) {
            if (source.charAt(i) == target.charAt(i)) {
                continue;
            }
            int sourceChar = source.charAt(i) - 'a';
            int targetChar = target.charAt(i) - 'a';

            // If the transformation is not possible, return -1
            if (minCost[sourceChar][targetChar] >= Integer.MAX_VALUE) {
                return -1;
            }
            totalCost += minCost[sourceChar][targetChar];
        }

        return totalCost;
    }
}
```

### 💡 Approach 3: Floyd-Warshall Algorithm | 8ms Beats 99% — [`Solution2976_MinimumCostToConvertStringI_Approach3.java`](./Solution2976_MinimumCostToConvertStringI_Approach3.java)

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

```java
import java.util.*;

import java.util.Arrays;

public class Solution2976_MinimumCostToConvertStringI_Approach3 {
    public long minimumCost(String source, String target, 
char[] original, char[] changed, int[] cost) {
        long[][] dist = new long[26][26];
        long INF = Long.MAX_VALUE / 2;

        for (long[] row : dist) {
            Arrays.fill(row, INF);
        }
        for (int i = 0; i < 26; i++) {
            dist[i][i] = 0;
        }

        for (int i = 0; i < original.length; i++) {
            int u = original[i] - 'a';
            int v = changed[i] - 'a';
            dist[u][v] = Math.min(dist[u][v], cost[i]);
        }

        for (int k = 0; k < 26; k++) {
            for (int i = 0; i < 26; i++) {
                if (dist[i][k] == INF) continue;
                for (int j = 0; j < 26; j++) {
                    if (dist[k][j] != INF) {
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                    }
                }
            }
        }

        long totalCost = 0;
        int n = source.length();

        for (int i = 0; i < n; i++) {
            int u = source.charAt(i) - 'a';
            int v = target.charAt(i) - 'a';
            if (u == v) continue;
            if (dist[u][v] == INF) return -1;
            totalCost += dist[u][v];
        }

        return totalCost;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2976_MinimumCostToConvertStringI_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2976_minimum_cost_to_convert_string_i/java/Solution2976_MinimumCostToConvertStringI_Approach1Test.java)
- [`Solution2976_MinimumCostToConvertStringI_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2976_minimum_cost_to_convert_string_i/java/Solution2976_MinimumCostToConvertStringI_Approach2Test.java)
- [`Solution2976_MinimumCostToConvertStringI_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_2976_minimum_cost_to_convert_string_i/java/Solution2976_MinimumCostToConvertStringI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
