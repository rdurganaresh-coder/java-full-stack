<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2242 — Maximum Score of a Node Sequence

### *Arrays, Hashing & Greedy · Array, Graph Theory, Sorting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2242** | 🔴 Hard | Array, Graph Theory, Sorting, Enumeration | [`Solution2242_MaximumScoreOfANodeSequence.java`](./Solution2242_MaximumScoreOfANodeSequence.java) | [Open Problem](https://leetcode.com/problems/maximum-score-of-a-node-sequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an **undirected** graph with `n` nodes, numbered from `0` to `n - 1`.

You are given a **0-indexed** integer array `scores` of length `n` where `scores[i]` denotes the score of node `i`. You are also given a 2D integer array `edges` where `edges[i] = [a_i, b_i]` denotes that there exists an **undirected** edge connecting nodes `a_i` and `b_i`.

A node sequence is **valid** if it meets the following conditions:

  * There is an edge connecting every pair of **adjacent** nodes in the sequence.
  * No node appears more than once in the sequence.



The score of a node sequence is defined as the **sum** of the scores of the nodes in the sequence.

Return _the**maximum score** of a valid node sequence with a length of _`4` _._ If no such sequence exists, return __`-1`.

**Example 1:**

![](./images/lc_2242_maximum_score_of_a_node_sequence_img1.png)
    
    
    **Input:** scores = [5,2,9,8,4], edges = [[0,1],[1,2],[2,3],[0,2],[1,3],[2,4]]
    **Output:** 24
    **Explanation:** The figure above shows the graph and the chosen node sequence [0,1,2,3].
    The score of the node sequence is 5 + 2 + 9 + 8 = 24.
    It can be shown that no other node sequence has a score of more than 24.
    Note that the sequences [3,1,2,0] and [1,0,2,3] are also valid and have a score of 24.
    The sequence [0,3,2,4] is not valid since no edge connects nodes 0 and 3.
    

**Example 2:**

![](./images/lc_2242_maximum_score_of_a_node_sequence_img2.png)
    
    
    **Input:** scores = [9,20,6,4,11,12], edges = [[0,3],[5,3],[2,4],[1,3]]
    **Output:** -1
    **Explanation:** The figure above shows the graph.
    There are no valid node sequences of length 4, so we return -1.
    

**Constraints:**

  * `n == scores.length`
  * `4 <= n <= 5 * 10^4`
  * `1 <= scores[i] <= 10^8`
  * `0 <= edges.length <= 5 * 10^4`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`
  * There are no duplicate edges.

---

## ☕ Java Solutions

### 💡 Approach 1: Explained Java Solution — [`Solution2242_MaximumScoreOfANodeSequence.java`](./Solution2242_MaximumScoreOfANodeSequence.java)

#### 📝 Explanation

**Intuition**

As a sequence is of length 4, you can think of each edge as the central piece. For each central piece you should take the largest score from the left which is not included and same from the right.

**Approach**

Key point here is to understand that the nodes in the sequence must be unique. To ensure that, each node must store the top 3 scoring neighbors:
- Take an edge a - b.
- Imagine largest node connected to a is x
- Then the partial sequence is x - a - b
- Heap of b may include a (they are connected and maybe a is large). And it may also be connected to x. So if the heap was smaller or equal to two we would not be able to complete a sequence. If the heap is large 3 we ensure that we may have those two duplicate plus another largest value, say y: x - a - b - y.

That being said we setup and populate the heap, then check all the edges (central pieces) and the respective combinations of largest nodes from each sides. Once a distinct combination is found we compare the score with a maximum variable.

**Complexity**

- Time complexity: O(m), m = number of edges. Because the heaps are at most of length 3 (constant).

- Space complexity: O(n), n = number of edges. Keep a heap for each edge, but its length constant.

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-of-a-node-sequence/solutions/6843249/)_

```java
import java.util.*;

public class Solution2242_MaximumScoreOfANodeSequence {
    public int maximumScore(int[] scores, int[][] edges) {
        int n = scores.length;

        // For each node we hold the top 3 largest scoring neighbors, here we initialise them
        PriorityQueue<Integer>[] q = new PriorityQueue[n];
        for (int i = 0; i < n; i++) q[i] = new PriorityQueue<>((a,b) -> scores[a] - scores[b]);

        // Add the nodes to the respective heaps, removing the smallest element to maintain only
        // 3 elements

        for (int[] e : edges) {
            q[e[0]].offer(e[1]);
            q[e[1]].offer(e[0]);
            if (q[e[0]].size() > 3) q[e[0]].poll();
            if (q[e[1]].size() > 3) q[e[1]].poll();
        }

        int max = -1;
        // Think of every edge as a central part, then you'd take the max value from each side that is
        // not included already in the sequence. To ensure this you exclude elements in the heaps that
        // are equal (i != j) and exclude also the two nodes in the central part (the current edge).
        // The heap size 3 is NOT a magic number. E.g:
        /*
            - Take an edge 4 <-> 6
            - Imagine the biggest element connected to node 4 is node 5. Our sequence is 5 <-> 4 <-> 6
            - Now you must take the biggest element connected to 6, and must not be either 5 or 4 because
              they are already present. But you can imagine if those numbers are large and the graph is 
              dense, those two would push out of the heap other values. This is why the heap size must be
              3 (2 possibly duplicates + 1 largest. Less won't work, more is a waste of memory cause you
              take the max).
        */
        for (int[] edge : edges) { // for every edge (central part)
            for (int i : q[edge[0]]) { // heap of first node in the edge
                for (int j : q[edge[1]]) { // heap of second node in the edge
                    if (i != j && i != edge[1] && j != edge[0]) { // check distict values
                        // this is a valid sequence, store the max value
                        max = Math.max(max, scores[i] + scores[j] + scores[edge[0]] + scores[edge[1]]);
                    }
                }
            }
        }
        return max;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2242_MaximumScoreOfANodeSequenceTest.java`](../../../../../../test/java/leetcode/arrays/lc_2242_maximum_score_of_a_node_sequence/java/Solution2242_MaximumScoreOfANodeSequenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
