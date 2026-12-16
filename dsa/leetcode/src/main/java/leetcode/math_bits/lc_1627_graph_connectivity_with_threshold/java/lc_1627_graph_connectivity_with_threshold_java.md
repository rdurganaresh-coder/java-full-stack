<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1627 — Graph Connectivity With Threshold

### *Bit Manipulation & Math · Array, Math, Union-Find, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1627** | 🔴 Hard | Array, Math, Union-Find, Number Theory | [`Solution1627_GraphConnectivityWithThreshold.java`](./Solution1627_GraphConnectivityWithThreshold.java) | [Open Problem](https://leetcode.com/problems/graph-connectivity-with-threshold/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We have `n` cities labeled from `1` to `n`. Two different cities with labels `x` and `y` are directly connected by a bidirectional road if and only if `x` and `y` share a common divisor **strictly greater** than some `threshold`. More formally, cities with labels `x` and `y` have a road between them if there exists an integer `z` such that all of the following are true:

  * `x % z == 0`,
  * `y % z == 0`, and
  * `z > threshold`.



Given the two integers, `n` and `threshold`, and an array of `queries`, you must determine for each `queries[i] = [a_i, b_i]` if cities `a_i` and `b_i` are connected directly or indirectly. (i.e. there is some path between them).

Return _an array_`answer` _, where_`answer.length == queries.length` _and_`answer[i]`_is_`true` _if for the_`i^th` _query, there is a path between_`a_i` _and_`b_i` _, or_`answer[i]`_is_`false` _if there is no path._

**Example 1:**

![](./images/lc_1627_graph_connectivity_with_threshold_img1.jpg)
    
    
    **Input:** n = 6, threshold = 2, queries = [[1,4],[2,5],[3,6]]
    **Output:** [false,false,true]
    **Explanation:** The divisors for each number:
    1:   1
    2:   1, 2
    3:   1, _3_
    4:   1, 2, _4_
    5:   1, _5_
    6:   1, 2, _3_ , _6_
    Using the underlined divisors above the threshold, only cities 3 and 6 share a common divisor, so they are the
    only ones directly connected. The result of each query:
    [1,4]   1 is not connected to 4
    [2,5]   2 is not connected to 5
    [3,6]   3 is connected to 6 through path 3--6
    

**Example 2:**

![](./images/lc_1627_graph_connectivity_with_threshold_img2.jpg)
    
    
    **Input:** n = 6, threshold = 0, queries = [[4,5],[3,4],[3,2],[2,6],[1,3]]
    **Output:** [true,true,true,true,true]
    **Explanation:** The divisors for each number are the same as the previous example. However, since the threshold is 0,
    all divisors can be used. Since all numbers share 1 as a divisor, all cities are connected.
    

**Example 3:**

![](./images/lc_1627_graph_connectivity_with_threshold_img3.jpg)
    
    
    **Input:** n = 5, threshold = 1, queries = [[4,5],[4,5],[3,2],[2,3],[3,4]]
    **Output:** [false,false,false,false,false]
    **Explanation:** Only cities 2 and 4 share a common divisor 2 which is strictly greater than the threshold 1, so they are the only ones directly connected.
    Please notice that there can be multiple queries for the same pair of nodes [x, y], and that the query [x, y] is equivalent to the query [y, x].
    

**Constraints:**

  * `2 <= n <= 10^4`
  * `0 <= threshold <= n`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `1 <= a_i, b_i <= cities`
  * `a_i != b_i`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple DFS Solution | Java — [`Solution1627_GraphConnectivityWithThreshold.java`](./Solution1627_GraphConnectivityWithThreshold.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
 Multiple queries are given, so we want to pre-calculate the relationship between all nodes by identifying connected components based on divisibility constraints. Using DFS, we can mark all nodes in the same connected component, making query resolution efficient.

**Approach**

<!-- Describe your approach to solving the problem. -->
Build an adjacency list where each node is connected to its multiples greater than the threshold. Use DFS to mark connected components, then answer queries by comparing group IDs.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ --> O(V * log(V) + E)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(V + E)

where V = number of nodes, E = number of edges.
NOTE: In this case, E is propostional to V * log(V) so complexities can be simplified furthur.

_Explanation source: [original post](https://leetcode.com/problems/graph-connectivity-with-threshold/solutions/6603846/)_

```java
import java.util.*;

public class Solution1627_GraphConnectivityWithThreshold {
    public List<Boolean> areConnected(int n, int threshold, int[][] queries) {

        Set<Integer>[] adjLists = new HashSet[n];
        for (int i = 0; i < n; i++) {
            adjLists[i] = new HashSet<>();
        }

        // Build adjacency list based on divisibility rule
        for (int i = threshold + 1; i <= n / 2; i++) {
            for (int j = 2 * i; j <= n; j += i) {
                adjLists[i - 1].add(j - 1);
                adjLists[j - 1].add(i - 1);
            }
        }

        int[] groups = new int[n];
        int groupId = 0;

        // Mark connected components using DFS
        for (int i = 0; i < n; i++) {
            if (groups[i] == 0) {
                groupId++;
                markGroups(i, adjLists, groups, groupId);
            }
        }

        List<Boolean> result = new ArrayList<>();
        for (int[] query : queries) {
            result.add(groups[query[0] - 1] == groups[query[1] - 1]);
        }

        return result;
    }

    // DFS to mark all connected nodes with the same group ID
    private void markGroups(int node, Set<Integer>[] adjLists, int[] groups, int groupId) {
        groups[node] = groupId;
        for (Integer ngbr : adjLists[node]) {
            if (groups[ngbr] == 0) {
                markGroups(ngbr, adjLists, groups, groupId);
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1627_GraphConnectivityWithThresholdTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1627_graph_connectivity_with_threshold/java/Solution1627_GraphConnectivityWithThresholdTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
