<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1782 — Count Pairs Of Nodes

### *Binary Search · Array, Hash Table, Two Pointers, Binary Search, Graph Theory, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1782** | 🔴 Hard | Array, Hash Table, Two Pointers, Binary Search, Graph Theory, Sorting, Counting | [`Solution1782_CountPairsOfNodes_Approach1.java`](./Solution1782_CountPairsOfNodes_Approach1.java) · [`Solution1782_CountPairsOfNodes_Approach2.java`](./Solution1782_CountPairsOfNodes_Approach2.java) · [`Solution1782_CountPairsOfNodes_Approach3.java`](./Solution1782_CountPairsOfNodes_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-pairs-of-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an undirected graph defined by an integer `n`, the number of nodes, and a 2D integer array `edges`, the edges in the graph, where `edges[i] = [u_i, v_i]` indicates that there is an **undirected** edge between `u_i` and `v_i`. You are also given an integer array `queries`.

Let `incident(a, b)` be defined as the **number of edges** that are connected to **either** node `a` or `b`.

The answer to the `j^th` query is the **number of pairs** of nodes `(a, b)` that satisfy **both** of the following conditions:

  * `a < b`
  * `incident(a, b) > queries[j]`



Return _an array_`answers` _such that_`answers.length == queries.length` _and_`answers[j]`_is the answer of the_`j^th` _query_.

Note that there can be **multiple edges** between the same two nodes.

**Example 1:**

![](./images/lc_1782_count_pairs_of_nodes_img1.png)
    
    
    **Input:** n = 4, edges = [[1,2],[2,4],[1,3],[2,3],[2,1]], queries = [2,3]
    **Output:** [6,5]
    **Explanation:** The calculations for incident(a, b) are shown in the table above.
    The answers for each of the queries are as follows:
    - answers[0] = 6. All the pairs have an incident(a, b) value greater than 2.
    - answers[1] = 5. All the pairs except (3, 4) have an incident(a, b) value greater than 3.
    

**Example 2:**
    
    
    **Input:** n = 5, edges = [[1,5],[1,5],[3,4],[2,5],[1,3],[5,1],[2,3],[2,5]], queries = [1,2,3,4,5]
    **Output:** [10,10,9,8,6]
    

**Constraints:**

  * `2 <= n <= 2 * 10^4`
  * `1 <= edges.length <= 10^5`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`
  * `1 <= queries.length <= 20`
  * `0 <= queries[j] < edges.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution | Sorting | O(Q * (n + E)) — [`Solution1782_CountPairsOfNodes_Approach1.java`](./Solution1782_CountPairsOfNodes_Approach1.java)

#### 📝 Explanation

**Intuition**

For a query `q`, we want pairs `(i,j)` where `degree[i] + degree[j] > q`. A naive O(n²) check per query is too slow. Instead:
1. Use **sorted degrees + two pointers** to count pairs where `sortedDeg[i] + sortedDeg[j] > q` → this overcounts by counting some pairs twice due to shared edges
2. **Subtract overcounted pairs**: for each actual edge `(i,j)`, if it was counted above but `degree[i] + degree[j] - sharedEdges(i,j) <= q`, we over-counted it

The key formula: the effective "combined adjacency" of a pair `(i,j)` = `deg[i] + deg[j] - shared[i][j]` (subtracting edges between them since they're counted twice).

---
**Approach**

**Step 1: Build degree array and shared edge counts**

- `count[v]` = degree of node `v`
- `shared[i][j]` = number of edges directly between nodes `i` and `j` (multi-edges)

**Step 2: Two-pointer on sorted degrees**

Sort a copy of `count`. For each query `q`:
- Use two pointers `i=1, j=n` on sorted array
- If `sortedCount[i] + sortedCount[j] > q`: all pairs `(i, i+1, ..., j-1)` with `j` also satisfy → add `j - i`, decrement `j`
- Else: increment `i`
- This counts pairs by sorted degree, overcounting pairs sharing edges

**Step 3: Subtract overcounted pairs**

For each pair `(u,v)` with shared edges:
- If `count[u] + count[v] > q` (was counted in step 2) BUT `count[u] + count[v] - shared[u][v] <= q` (shouldn't have been) → subtract 1 from result

**Why This Works**

- Step 2 counts pairs where sum of raw degrees exceeds `q`
- The actual condition uses `deg[u] + deg[v] - shared[u][v] > q`
- Only pairs where shared edges make the difference need adjustment

---
**Dry Run — `n=4, edges=[[1,2],[2,4],[1,3],[2,3],[2,1]], queries=[2,3]`**

**Step 1: Build counts**

**Step 2: Sort**

**Query q=2**

**Two pointers on sortedCount[1..4]:**

**Subtract overcounts:**

**Query q=3**

**Two pointers:**

**Subtract overcounts:**

Output = **[6, 5]** ✓

---
**Complexity**

- Time complexity: $$O((n + E) + Q \times (n + E))$$ — building counts is O(E), sorting is O(n log n), each query does O(n) two-pointer + O(E) edge correction → O(Q × (n + E)) total
- Space complexity: $$O(n + E)$$ — degree arrays and shared edge HashMaps

---

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-of-nodes/solutions/8447215/)_

```java
import java.util.*;

public class Solution1782_CountPairsOfNodes_Approach1 {
    public int[] countPairs(int n, int[][] edges, int[] queries) {
        int count[] = new int[n + 1], sortedCount[] = new int[n + 1], result[] = new int[queries.length];
        HashMap<Integer, Integer> shared[] = new HashMap[n + 1];
        for(int edge[] : edges) {
            sortedCount[edge[0]] = count[edge[0]] = count[edge[0]] + 1;
            sortedCount[edge[1]] = count[edge[1]] = count[edge[1]] + 1;
            int n1 = Math.min(edge[0], edge[1]), n2 = Math.max(edge[0], edge[1]);
            shared[n1] = shared[n1] == null ? new HashMap() : shared[n1];
            shared[n1].put(n2, shared[n1].getOrDefault(n2, 0) + 1);
        }
        Arrays.sort(sortedCount);
        for(int q = 0; q < queries.length; q++) {
            for(int i = 1, j = n; i < j; ) {
                if(queries[q] < sortedCount[i] + sortedCount[j]) result[q] += (j--) - i;
                else i++;
            }
            for(int i = 1; i <= n; i++) {
                if(shared[i] != null) {
                    for(Map.Entry<Integer, Integer> entry : shared[i].entrySet()) {
                        int j = entry.getKey(), shCount = entry.getValue();
                        if(queries[q] < count[i] + count[j] && queries[q] + shCount >= count[i] + count[j]) result[q]--;
                    }
                }
            }
        }
        return result;
    }
}
```

### 💡 Approach 2: Easy Approach || Count Pairs Of Nodes — [`Solution1782_CountPairsOfNodes_Approach2.java`](./Solution1782_CountPairsOfNodes_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem asks us to count pairs of nodes `(u, v)` such that the total number of incident edges to these nodes is greater than a given query value.
A straightforward approach of checking every pair would be too slow since there can be up to \( O(n^2) \) pairs.
However, by analyzing node degrees and efficiently counting pairs with two pointers, we can optimize the solution.

**Approach**

1. **Compute node degrees:**
   For each edge `(u, v)`, increment the degree count for both nodes.
   Also, record the number of duplicate (multi) edges between any pair using a hash map.

2. **Sort degrees:**
   Copy the degree array and sort it.
   This allows us to efficiently count the number of pairs with a sum greater than a query using a **two-pointer technique**.

3. **Two-pointer counting:**
   For each query:
   - Initialize two pointers `l = 0` and `r = n - 1`.
   - If `deg[l] + deg[r] > query`, all pairs between `l` and `r` satisfy the condition → add `(r - l)` to the answer.
   - Otherwise, increment `l`.
   - This counts all pairs efficiently in \( O(n) \) per query.

4. **Adjust for multiple edges:**
   Some node pairs `(u, v)` may be connected by multiple edges.
   If `deg[u] + deg[v] > query` but `deg[u] + deg[v] - shared_edges ≤ query`, that pair was **overcounted**, so we subtract it once.

5. **Return results:**
   Store the result for each query in the `res[]` array and return it.

**Complexity**

- **Time complexity:**
  \( O(n \log n + q \times (n + m)) \)
  - Sorting degrees takes \( O(n \log n) \).
  - Each query uses a two-pointer scan in \( O(n) \).
  - Adjusting for shared edges requires iterating over all unique edges in \( O(m) \).

- **Space complexity:**
  \( O(n + m) \)
  - Degree array takes \( O(n) \).
  - HashMap for shared edges takes \( O(m) \).

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-of-nodes/solutions/7346615/)_

```java
import java.util.*;

public class Solution1782_CountPairsOfNodes_Approach2 {
    public int[] countPairs(int n, int[][] edges, int[] queries) {
        int[] deg=new int[n];
        Map<String,Integer>mp=new HashMap<>();

        for(int[] e:edges){
            deg[e[0]-1]++;
            deg[e[1]-1]++;
            if(e[0]>e[1]){
                int t=e[1];
                e[1]=e[0];
                e[0]=t;

            }
            String s=String.valueOf(e[0]-1)+"#"+String.valueOf(e[1]-1);
            mp.put(s,mp.getOrDefault(s,0)+1);
        }
        int[] sorted=deg.clone();
        Arrays.sort(sorted);

        int[]res=new int[queries.length];

        for(int i=0;i<queries.length;i++){
            int ans=0;

            int l=0;
            int r=sorted.length-1;

            while(l<r){
                if(sorted[l]+sorted[r]>queries[i]){
                    ans+=(r-l);
                    r--;
                }
                else{
                    l++;
                }
            }

            for(String st:mp.keySet()){
                String[] str = st.split("#");
                int f=Integer.valueOf(str[0]);
                int s=Integer.valueOf(str[1]);

                if(deg[f]+deg[s]>queries[i] && deg[f]+deg[s]-mp.get(st)<=queries[i]){
                    ans--;
                }
            }
            res[i]=ans;
        }
        return res;
    }
}
```

### 💡 Approach 3: Simple solution — [`Solution1782_CountPairsOfNodes_Approach3.java`](./Solution1782_CountPairsOfNodes_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
$$ O(E + n*logn + q *(n+E)) $$ -->

- Space complexity:
$$O(E+n)$$

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-of-nodes/solutions/6642632/)_

```java
import java.util.*;

//O(E + n*logn + q *(n+E)) / O(E+n)
// E - number of edges
// n - number of nodes
// q - total quries
class Solution_String {
    public int[] countPairs(int n, int[][] edges, int[] queries) {
        Map<String, Integer> shared = new HashMap<>(); // contains the pair count  
        final int[] inDeg = inDeg(edges, shared, n); //contains in-degree of each 1..n node

        //create a clone for sorting, we need original inDeg to exclude the shared pair
        int[] sorted = inDeg.clone();
        Arrays.sort(sorted); //O(n*logn)

        return countPairs(queries, inDeg, sorted, shared, edges, n);

    }

    //Standard in-Degree algo
    //O(E) ; E number of edges
    int[] inDeg(int[][] edges, Map<String, Integer> shared, int n) {
        final int[] inDeg = new int[n + 1]; //contains in-degree of each 1..n node
        for (int[] edge : edges) {

            int a = edge[0];
            int b = edge[1];
            inDeg[a]++;
            inDeg[b]++;

            String pair = pair(Math.min(a, b), Math.max(a, b));
            shared.put(pair, shared.getOrDefault(pair, 0) + 1);

        }
        return inDeg;
    }

    String pair(int a, int b) {
        return a + "#" + b;
    }

    int[] unPair(String s) {
        String[] temp = s.split("#");
        return new int[] { Integer.parseInt(temp[0]), Integer.parseInt(temp[1]) };
    }

    //O(q * (n + E))
    int[] countPairs(int[] queries, int[] inDeg, int[] sorted, Map<String, Integer> shared, int[][] edges, int n) {

        int[] result = new int[queries.length];
        int i = 0;
        for (int query : queries) {

            //count how many pair of edges, whose inDeg sum is > query
            int pairSumCount = pairSum(query, sorted, n);
            result[i++] = eliminateCommonPair(inDeg, shared, pairSumCount, query);
        }

        return result;
    }

    // In worst case, all edges are unique, so total entry in map would be E hence O(E)
    int eliminateCommonPair(int[] inDeg, Map<String, Integer> shared, int result, int query) {
        //get all common key pair
        for (String key : shared.keySet()) {

            int[] pair = unPair(key);

            int inDegA = inDeg[pair[0]];
            int inDegB = inDeg[pair[1]];
            int sum = inDegA + inDegB;

            if (sum > query && sum - shared.get(key) <= query)
                result--;
        }

        return result;
    }

    //Standard two sum : O(n)
    int pairSum(int k, int[] nums, int n) {
        int low = 1, high = n; //represent the two different edges (a,b)
        int pairSumCount = 0;

        while (low < high) {
            int sum = nums[low] + nums[high];
            if (sum > k) {
                pairSumCount += high - low;
                high--;
            } else {
                //since we need to get more pairSum, increasing low will increase the sum, and if the sum = k and still we need to count remaining greater sum pair
                low++;
            }
        }
        return pairSumCount;
    }

}

//O(E + n*logn + q *(n+E)) / O(E+n)
// E - number of edges
// n - number of nodes
// q - total quries
public class Solution1782_CountPairsOfNodes_Approach3 {
    final int N = 30000; // since n is 2 <= n <= 2 * 10^4 -> 2 <= n <= 20,000

    public int[] countPairs(int n, int[][] edges, int[] queries) {
        Map<Integer, Integer> shared = new HashMap<>();
        int[] inDeg = computeInDegrees(edges, shared, n);

        int[] sorted = inDeg.clone();
        Arrays.sort(sorted); // For binary search-based counting O(n*logn)

        return processQueries(queries, inDeg, sorted, shared, n);
    }

    //Standard in-Degree algo
    //O(E) ; E number of edges
    int[] computeInDegrees(int[][] edges, Map<Integer, Integer> shared, int n) {
        int[] inDeg = new int[n + 1];
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            inDeg[u]++;
            inDeg[v]++;
            int key = encodePair(Math.min(u, v), Math.max(u, v));
            shared.put(key, shared.getOrDefault(key, 0) + 1);
        }
        return inDeg;
    }

    int encodePair(int a, int b) {
        return a * N + b;
    }

    int[] decodePair(int key) {
        return new int[]{ key / N, key % N };
    }

    //O(q * (n + E))
    int[] processQueries(int[] queries, int[] inDeg, int[] sorted, Map<Integer, Integer> shared, int n) {
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int query = queries[i];
            int pairCount = countValidPairs(sorted, query, n);
            result[i] = adjustForSharedPairs(pairCount, inDeg, shared, query);
        }
        return result;
    }

    // In worst case, all edges are unique, so total entry in map would be E hence O(E)
    int adjustForSharedPairs(int count, int[] inDeg, Map<Integer, Integer> shared, int query) {
        for (Map.Entry<Integer, Integer> entry : shared.entrySet()) {
            int[] pair = decodePair(entry.getKey());
            int a = pair[0], b = pair[1];
            int sum = inDeg[a] + inDeg[b];
            int sharedEdges = entry.getValue();
            if (sum > query && sum - sharedEdges <= query) {
                count--;
            }
        }
        return count;
    }

    //Standard two sum : O(n)
    int countValidPairs(int[] sorted, int k, int n) {
        int count = 0, left = 1, right = n; // node indices are 1-based
        while (left < right) {
            if (sorted[left] + sorted[right] > k) {
                count += (right - left);
                right--;
            } else {
                left++;
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1782_CountPairsOfNodes_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1782_count_pairs_of_nodes/java/Solution1782_CountPairsOfNodes_Approach1Test.java)
- [`Solution1782_CountPairsOfNodes_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1782_count_pairs_of_nodes/java/Solution1782_CountPairsOfNodes_Approach2Test.java)
- [`Solution1782_CountPairsOfNodes_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1782_count_pairs_of_nodes/java/Solution1782_CountPairsOfNodes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
