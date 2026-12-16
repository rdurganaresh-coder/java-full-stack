<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3528 — Unit Conversion I

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3528** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory | [`Solution3528_UnitConversionI_Approach1.java`](./Solution3528_UnitConversionI_Approach1.java) · [`Solution3528_UnitConversionI_Approach2.java`](./Solution3528_UnitConversionI_Approach2.java) · [`Solution3528_UnitConversionI_Approach3.java`](./Solution3528_UnitConversionI_Approach3.java) | [Open Problem](https://leetcode.com/problems/unit-conversion-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` types of units indexed from `0` to `n - 1`. You are given a 2D integer array `conversions` of length `n - 1`, where `conversions[i] = [sourceUnit_i, targetUnit_i, conversionFactor_i]`. This indicates that a single unit of type `sourceUnit_i` is equivalent to `conversionFactor_i` units of type `targetUnit_i`.

Return an array `baseUnitConversion` of length `n`, where `baseUnitConversion[i]` is the number of units of type `i` equivalent to a single unit of type 0. Since the answer may be large, return each `baseUnitConversion[i]` **modulo** `10^9 + 7`.

**Example 1:**

**Input:** conversions = [[0,1,2],[1,2,3]]

**Output:** [1,2,6]

**Explanation:**

  * Convert a single unit of type 0 into 2 units of type 1 using `conversions[0]`.
  * Convert a single unit of type 0 into 6 units of type 2 using `conversions[0]`, then `conversions[1]`.

![](./images/lc_3528_unit_conversion_i_img1.png)

**Example 2:**

**Input:** conversions = [[0,1,2],[0,2,3],[1,3,4],[1,4,5],[2,5,2],[4,6,3],[5,7,4]]

**Output:** [1,2,3,8,10,6,30,24]

**Explanation:**

  * Convert a single unit of type 0 into 2 units of type 1 using `conversions[0]`.
  * Convert a single unit of type 0 into 3 units of type 2 using `conversions[1]`.
  * Convert a single unit of type 0 into 8 units of type 3 using `conversions[0]`, then `conversions[2]`.
  * Convert a single unit of type 0 into 10 units of type 4 using `conversions[0]`, then `conversions[3]`.
  * Convert a single unit of type 0 into 6 units of type 5 using `conversions[1]`, then `conversions[4]`.
  * Convert a single unit of type 0 into 30 units of type 6 using `conversions[0]`, `conversions[3]`, then `conversions[5]`.
  * Convert a single unit of type 0 into 24 units of type 7 using `conversions[1]`, `conversions[4]`, then `conversions[6]`.



**Constraints:**

  * `2 <= n <= 10^5`
  * `conversions.length == n - 1`
  * `0 <= sourceUnit_i, targetUnit_i < n`
  * `1 <= conversionFactor_i <= 10^9`
  * It is guaranteed that unit 0 can be converted into any other unit through a **unique** combination of conversions without using any conversions in the opposite direction.

---

## ☕ Java Solutions

### 💡 Approach 1: Unit Conversion Using Graph Traversal — [`Solution3528_UnitConversionI_Approach1.java`](./Solution3528_UnitConversionI_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem can be visualized as a directed acyclic graph (DAG) where each conversion represents a directed edge from one unit type to another with an associated multiplication factor. Since every unit can be derived from unit 0 through a unique path, we can safely traverse the graph and compute the conversion factors from unit 0 to all other units by multiplying along the path.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Graph Construction:
Build a graph using an adjacency list where each node represents a unit type and each edge represents a conversion to another unit with a given factor.

- Initialization:
Create an array baseUnitConversion to store the conversion values from unit 0 to every other unit. Initialize baseUnitConversion[0] = 1.

- BFS Traversal:
Use Breadth-First Search (BFS) starting from unit 0 to visit all reachable units.

- For each edge from the current unit to the next, compute baseUnitConversion[next] = baseUnitConversion[current] * factor.

- Since the paths are guaranteed to be unique and without cycles, each unit will be visited exactly once.

- Return the result:
Return the filled baseUnitConversion array.

**Complexity**

Time complexity:
𝑂(𝑛)

Each conversion is processed once, and there are
n−1 conversions.

BFS traverses each unit once.

Space complexity:
𝑂(𝑛)

For the graph (adjacency list), the queue used in BFS, and the result array of size
𝑛.

_Explanation source: [original post](https://leetcode.com/problems/unit-conversion-i/solutions/6706834/)_

```java
import java.util.*;

public class Solution3528_UnitConversionI_Approach1 {
    static final int MOD = (int) 1e9 + 7;

    public int[] baseUnitConversions(int[][] conversions) {
        // Determine the number of unit types (n) from the input
        int n = 0;
        for (var conversion : conversions) {
            n = Math.max(n, Math.max(conversion[0], conversion[1]));
        }
        n++; // Since indices are 0-based

        // Create an adjacency list for the graph where each node has outgoing conversion edges
        List<int[]>[] conversionGraph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            conversionGraph[i] = new ArrayList<>();
        }

        // Build the graph with directed edges (source -> target with a conversion factor)
        for (var conversion : conversions) {
            int source = conversion[0];
            int target = conversion[1];
            int factor = conversion[2];
            conversionGraph[source].add(new int[]{target, factor});
        }

        // Array to store the conversion factor from unit 0 to each unit type
        int[] baseUnitConversion = new int[n];
        baseUnitConversion[0] = 1; // Base case: 1 unit of type 0 is itself

        // Use BFS to propagate conversion factors from unit 0 to all other units
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(0);

        while (!queue.isEmpty()) {
            int currentUnit = queue.poll();
            for (var edge : conversionGraph[currentUnit]) {
                int nextUnit = edge[0];
                int conversionFactor = edge[1];

                // If this unit hasn't been reached yet, compute its value
                if (baseUnitConversion[nextUnit] == 0) {
                    baseUnitConversion[nextUnit] = (int) ((1L * baseUnitConversion[currentUnit] * conversionFactor) % MOD);
                    queue.offer(nextUnit);
                }
            }
        }

        return baseUnitConversion;
    }
}
```

### 💡 Approach 2: BFS : O(N)~ similar to Dijkstra's algo  — [`Solution3528_UnitConversionI_Approach2.java`](./Solution3528_UnitConversionI_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/unit-conversion-i/solutions/6689380/)_

```java
import java.util.*;

public class Solution3528_UnitConversionI_Approach2 {
    int[] solve(List<int[]>[] g,int src){

        Queue<int[]> q = new LinkedList<int[]>();
        q.offer(new int[]{src,1});

        int[] dist = new int[g.length];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src] = 1;

        int mod = (int)(1e9+7);

        while(!q.isEmpty()){
            int[] top = q.poll();

            for(int[] adj:g[top[0]]){

                int w =(int) (((long)top[1]*adj[1])%mod);

                if(w<dist[adj[0]]){
                    dist[adj[0]] = w;
                    q.offer(new int[]{adj[0],w});
                }
            }
        }
        return dist;
    }
    public int[] baseUnitConversions(int[][] conversions) {
        int n = conversions.length+1;
        List<int[]>[] g= new List[n];

        for(int i = 0;i<n;i++)
            g[i] = new ArrayList<int[]>();

        for(int[] e:conversions){
            g[e[0]].add(new int[]{e[1],e[2]});
        }

        int[] dist = solve(g,0);
        return dist;
    }
}
```

### 💡 Approach 3: O(N) Java Simple NO GRAPH — [`Solution3528_UnitConversionI_Approach3.java`](./Solution3528_UnitConversionI_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/unit-conversion-i/solutions/6689564/)_

```java
import java.util.*;

public class Solution3528_UnitConversionI_Approach3 {
    int mod= 1000000007;
    public int[] baseUnitConversions(int[][] conversions) {
        long[] ans = new long[conversions.length + 1];
        Arrays.fill(ans, -1);
        ans[0] = 1;
        for (int[] conversion : conversions) {
            int source = conversion[0];
            int target = conversion[1];
            int factor = conversion[2];
            if (ans[source] != -1) {
                ans[target] = (ans[source] * factor)%mod;
            }
        }

        int[] result = new int[ans.length];
        for (int i = 0; i < ans.length; i++) {
            result[i] = ans[i] == -1 ? -1 : (int) ans[i];
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3528_UnitConversionI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3528_unit_conversion_i/java/Solution3528_UnitConversionI_Approach1Test.java)
- [`Solution3528_UnitConversionI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3528_unit_conversion_i/java/Solution3528_UnitConversionI_Approach2Test.java)
- [`Solution3528_UnitConversionI_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3528_unit_conversion_i/java/Solution3528_UnitConversionI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
