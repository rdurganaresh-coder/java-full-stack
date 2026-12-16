<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3378 — Count Connected Components in LCM Graph

### *Bit Manipulation & Math · Array, Hash Table, Math, Union-Find, Number Theory, Least Common Multiple, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3378** | 🔴 Hard | Array, Hash Table, Math, Union-Find, Number Theory, Least Common Multiple, Euclidean Algorithm, Greatest Common Divisor | [`Solution3378_CountConnectedComponentsInLcmGraph_Approach1.java`](./Solution3378_CountConnectedComponentsInLcmGraph_Approach1.java) · [`Solution3378_CountConnectedComponentsInLcmGraph_Approach2.java`](./Solution3378_CountConnectedComponentsInLcmGraph_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-connected-components-in-lcm-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` of size `n` and a **positive** integer `threshold`.

There is a graph consisting of `n` nodes with the `i^th` node having a value of `nums[i]`. Two nodes `i` and `j` in the graph are connected via an **undirected** edge if `lcm(nums[i], nums[j]) <= threshold`.

Return the number of **connected components** in this graph.

A **connected component** is a subgraph of a graph in which there exists a path between any two vertices, and no vertex of the subgraph shares an edge with a vertex outside of the subgraph.

The term `lcm(a, b)` denotes the **least common multiple** of `a` and `b`.

**Example 1:**

**Input:** nums = [2,4,8,3,9], threshold = 5

**Output:** 4

**Explanation:**

![](./images/lc_3378_count_connected_components_in_lcm_graph_img1.png)

The four connected components are `(2, 4)`, `(3)`, `(8)`, `(9)`.

**Example 2:**

**Input:** nums = [2,4,8,3,9,12], threshold = 10

**Output:** 2

**Explanation:**

![](./images/lc_3378_count_connected_components_in_lcm_graph_img2.png)

The two connected components are `(2, 3, 4, 8, 9)`, and `(12)`.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * All elements of `nums` are unique.
  * `1 <= threshold <= 2 * 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution — [`Solution3378_CountConnectedComponentsInLcmGraph_Approach1.java`](./Solution3378_CountConnectedComponentsInLcmGraph_Approach1.java)

#### 📝 Explanation

**Intuition**

`lcm(a, b) <= threshold` exactly when `a` and `b` share a common multiple `m <= threshold`, since `lcm(a, b)` divides every common multiple. So we treat every value `m` in `[1, threshold]` as a **hub** and connect each number to all of its multiples up to `threshold`.

- If `lcm(a, b) <= threshold`, both numbers connect to the hub `lcm(a, b)`, so they end up in the same set.
- If two numbers share a hub `m`, then `lcm(a, b)` divides `m`, so `lcm(a, b) <= threshold` and the edge really exists.

So the components of the hub graph, restricted to the numbers in `nums`, are exactly the components of the LCM graph.

Any number greater than `threshold` has an LCM greater than `threshold` with everything, so it is always its own component.

**Approach**

1. Build a DSU over the values `1..threshold`.
2. For each `a` in `nums` with `a <= threshold`, union `a` with `2a, 3a, ...` up to `threshold`.
3. Count the distinct roots of the numbers that are `<= threshold`, then add one for every number `> threshold`.

All numbers are unique, so each value stands for exactly one node.

**Complexity**

- Time complexity:
$$O(T \log T \cdot \alpha(T) + n)$$, where $$T$$ is `threshold`. The multiples loops add up to at most $$T/1 + T/2 + \dots = O(T \log T)$$, because the numbers are distinct.

- Space complexity:
$$O(T)$$ for the DSU.

_Explanation source: [original post](https://leetcode.com/problems/count-connected-components-in-lcm-graph/solutions/8606789/)_

```java
import java.util.*;

public class Solution3378_CountConnectedComponentsInLcmGraph_Approach1 {
    private int[] parent, rank;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return;
        if (rank[ra] < rank[rb]) { int t = ra; ra = rb; rb = t; }
        parent[rb] = ra;
        if (rank[ra] == rank[rb]) rank[ra]++;
    }

    public int countComponents(int[] nums, int threshold) {
        parent = new int[threshold + 1];
        rank = new int[threshold + 1];
        for (int i = 0; i <= threshold; i++) parent[i] = i;

        int components = 0;
        for (int a : nums) {
            if (a > threshold) {
                components++; // isolated node
                continue;
            }
            for (int m = 2 * a; m <= threshold; m += a) union(a, m);
        }

        boolean[] seen = new boolean[threshold + 1];
        for (int a : nums) {
            if (a > threshold) continue;
            int r = find(a);
            if (!seen[r]) {
                seen[r] = true;
                components++;
            }
        }
        return components;
    }
}
```

### 💡 Approach 2:  union by multiples, handle co-prime for transitive multiples — [`Solution3378_CountConnectedComponentsInLcmGraph_Approach2.java`](./Solution3378_CountConnectedComponentsInLcmGraph_Approach2.java)

```java
import java.util.*;

public class Solution3378_CountConnectedComponentsInLcmGraph_Approach2 {
    /**
        undirected fuctional graph 

        build graph, run dsu to find no of components 
     */

    // union by multiples, handle co-prime for transitive multiples
    public int countComponents(int[] nums, int th) {
        int n = nums.length;
        int [] multiples = new int[th+1];
        Arrays.fill(multiples, -1);
        for (int i = 0; i < n; i++) if(nums[i] <= th) multiples[nums[i]] = i; 

        DUS dus = new DUS(n);

        for (int i = 0; i < n; i++) {
            int v = nums[i];
            for (int lcm = v; lcm <= th; lcm += v) {
                dus.union(i, multiples[lcm]);
                multiples[lcm] = i;
            }
        }
        
        return dus.cmpts;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3378_CountConnectedComponentsInLcmGraph_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3378_count_connected_components_in_lcm_graph/java/Solution3378_CountConnectedComponentsInLcmGraph_Approach1Test.java)
- [`Solution3378_CountConnectedComponentsInLcmGraph_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3378_count_connected_components_in_lcm_graph/java/Solution3378_CountConnectedComponentsInLcmGraph_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
