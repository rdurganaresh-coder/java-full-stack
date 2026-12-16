<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2374 — Node With Highest Edge Score

### *Arrays, Hashing & Greedy · Hash Table, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2374** | 🟡 Medium | Hash Table, Graph Theory | [`Solution2374_NodeWithHighestEdgeScore.java`](./Solution2374_NodeWithHighestEdgeScore.java) | [Open Problem](https://leetcode.com/problems/node-with-highest-edge-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a directed graph with `n` nodes labeled from `0` to `n - 1`, where each node has **exactly one** outgoing edge.

The graph is represented by a given **0-indexed** integer array `edges` of length `n`, where `edges[i]` indicates that there is a **directed** edge from node `i` to node `edges[i]`.

The **edge score** of a node `i` is defined as the sum of the **labels** of all the nodes that have an edge pointing to `i`.

Return _the node with the highest**edge score**_. If multiple nodes have the same **edge score** , return the node with the **smallest** index.

**Example 1:**

![](./images/lc_2374_node_with_highest_edge_score_img1.png)
    
    
    **Input:** edges = [1,0,0,0,0,7,7,5]
    **Output:** 7
    **Explanation:**
    - The nodes 1, 2, 3 and 4 have an edge pointing to node 0. The edge score of node 0 is 1 + 2 + 3 + 4 = 10.
    - The node 0 has an edge pointing to node 1. The edge score of node 1 is 0.
    - The node 7 has an edge pointing to node 5. The edge score of node 5 is 7.
    - The nodes 5 and 6 have an edge pointing to node 7. The edge score of node 7 is 5 + 6 = 11.
    Node 7 has the highest edge score so return 7.
    

**Example 2:**

![](./images/lc_2374_node_with_highest_edge_score_img2.png)
    
    
    **Input:** edges = [2,0,0,2]
    **Output:** 0
    **Explanation:**
    - The nodes 1 and 2 have an edge pointing to node 0. The edge score of node 0 is 1 + 2 = 3.
    - The nodes 0 and 3 have an edge pointing to node 2. The edge score of node 2 is 0 + 3 = 3.
    Nodes 0 and 2 both have an edge score of 3. Since node 0 has a smaller index, we return 0.
    

**Constraints:**

  * `n == edges.length`
  * `2 <= n <= 10^5`
  * `0 <= edges[i] < n`
  * `edges[i] != i`

---

## ☕ Java Solutions

### 💡 Approach 1: Optimized Edge Score Solution – Intuition, Approach & Complexity Analysis — [`Solution2374_NodeWithHighestEdgeScore.java`](./Solution2374_NodeWithHighestEdgeScore.java)

#### 📝 Explanation

**Intuition**

Each node i has a directed edge towards edges[i].
The edge score of a node j is defined as:
Sum of indices i such that edges[i] == j
So instead of thinking in graph traversal terms, we can think like this:
Every node i "gives" its index value to node edges[i].
We need to find the node that receives the maximum total score.
If multiple nodes have the same maximum score → return the smallest index.
So this is simply:
Accumulate scores for each node.
Find the maximum.
Handle
**Approach**

Step 1: Create a map (or array) to store scores
For every index i:
destination = edges[i]
score[destination] += i
Step 2: Track maximum score
Iterate through stored scores:
If current score > max → update max and node
If equal → choose smaller index
⚠️ Small Improvement
Since node values range from 0 to n-1, we don't actually need HashMap.
We can use a long[] array for better performance.
**Complexity**

- Time complexity:

O(n)
(One pass to build scores + one pass to find max)

- Space complexity:

O(n)
(To store scores)

_Explanation source: [original post](https://leetcode.com/problems/node-with-highest-edge-score/solutions/7605017/)_

```java
import java.util.*;

public class Solution2374_NodeWithHighestEdgeScore {
    public int edgeScore(int[] edges) {
        int v=edges.length;
        HashMap<Integer,Long> map=new HashMap<>();
        for(int i=0;i<v;i++){
           map.put(edges[i], map.getOrDefault(edges[i], 0L) + i);
        }
        long max=Integer.MIN_VALUE;
        int key=v;
        for(int a:map.keySet()){
            if(map.get(a)==max){
                key=Math.min(key,a);
            }
            if(map.get(a)>max){
                max=map.get(a);
                key=a;
            }
        }
        return key;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2374_NodeWithHighestEdgeScoreTest.java`](../../../../../../test/java/leetcode/arrays/lc_2374_node_with_highest_edge_score/java/Solution2374_NodeWithHighestEdgeScoreTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
