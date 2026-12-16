<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #685 — Redundant Connection II

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#685** | 🔴 Hard | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution0685_RedundantConnectionIi_Approach1.java`](./Solution0685_RedundantConnectionIi_Approach1.java) · [`Solution0685_RedundantConnectionIi_Approach2.java`](./Solution0685_RedundantConnectionIi_Approach2.java) · [`Solution0685_RedundantConnectionIi_Approach3.java`](./Solution0685_RedundantConnectionIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/redundant-connection-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In this problem, a rooted tree is a **directed** graph such that, there is exactly one node (the root) for which all other nodes are descendants of this node, plus every node has exactly one parent, except for the root node which has no parents.

The given input is a directed graph that started as a rooted tree with `n` nodes (with distinct values from `1` to `n`), with one additional directed edge added. The added edge has two different vertices chosen from `1` to `n`, and was not an edge that already existed.

The resulting graph is given as a 2D-array of `edges`. Each element of `edges` is a pair `[u_i, v_i]` that represents a **directed** edge connecting nodes `u_i` and `v_i`, where `u_i` is a parent of child `v_i`.

Return _an edge that can be removed so that the resulting graph is a rooted tree of_ `n` _nodes_. If there are multiple answers, return the answer that occurs last in the given 2D-array.

**Example 1:**

![](./images/lc_0685_redundant_connection_ii_img1.jpg)
    
    
    **Input:** edges = [[1,2],[1,3],[2,3]]
    **Output:** [2,3]
    

**Example 2:**

![](./images/lc_0685_redundant_connection_ii_img2.jpg)
    
    
    **Input:** edges = [[1,2],[2,3],[3,4],[4,1],[1,5]]
    **Output:** [4,1]
    

**Constraints:**

  * `n == edges.length`
  * `3 <= n <= 1000`
  * `edges[i].length == 2`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0685_RedundantConnectionIi_Approach1.java`](./Solution0685_RedundantConnectionIi_Approach1.java)

```java
import java.util.*;

public class Solution0685_RedundantConnectionIi_Approach1 {
    public int[] findRedundantDirectedConnection(int[][] edges) {
        int N = edges.length;
        Map<Integer, Integer> parent = new HashMap();
        List<int[]> candidates = new ArrayList();
        for (int[] edge: edges) {
            if (parent.containsKey(edge[1])) {
                candidates.add(new int[]{parent.get(edge[1]), edge[1]});
                candidates.add(edge);
            } else {
                parent.put(edge[1], edge[0]);
            }
        }

        int root = orbit(1, parent).node;
        if (candidates.isEmpty()) {
            Set<Integer> cycle = orbit(root, parent).seen;
            int[] ans = new int[]{0, 0};
            for (int[] edge: edges) {
                if (cycle.contains(edge[0]) && cycle.contains(edge[1])) {
                    ans = edge;
                }
            }
            return ans;
        }

        Map<Integer, List<Integer>> children = new HashMap();
        for (int v: parent.keySet()) {
            int pv = parent.get(v);
            if (!children.containsKey(pv)) {
                children.put(pv, new ArrayList<Integer>());
            }
            children.get(pv).add(v);
        }

        boolean[] seen = new boolean[N+1];
        seen[0] = true;
        Stack<Integer> stack = new Stack();
        stack.add(root);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!seen[node]) {
                seen[node] = true;
                if (children.containsKey(node)) {
                    for (int c: children.get(node)) {
                        stack.push(c);
                    }
                }
            }
        }
        for (boolean b: seen) {
            if (!b) {
                return candidates.get(0);
            }
        }
        return candidates.get(1);
    }

    public OrbitResult orbit(int node, Map<Integer, Integer> parent) {
        Set<Integer> seen = new HashSet();
        while (parent.containsKey(node) && !seen.contains(node)) {
            seen.add(node);
            node = parent.get(node);
        }
        return new OrbitResult(node, seen);
    }

}
class OrbitResult {
    int node;
    Set<Integer> seen;
    OrbitResult(int n, Set<Integer> s) {
        node = n;
        seen = s;
    }
}
```

### 💡 Approach 2: 🔗 Redundant Directed Connection | Detect Cycle & Two-Parent Conflict using DSU (Union-Find) — [`Solution0685_RedundantConnectionIi_Approach2.java`](./Solution0685_RedundantConnectionIi_Approach2.java)

#### 📝 Explanation

**Intuition**

Directed graph me ek rooted tree hona chahiye jisme:

Har node ka sirf ek parent ho

Koi cycle na ho

Lekin input me ek extra edge add ho gayi hai jiski wajah se do cases ho sakte hain:

1️⃣ Kisi node ke 2 parents ho gaye
2️⃣ Graph me cycle ban gayi

Agar kisi node ke 2 parents hain to un do edges me se ek wrong hai.
Agar cycle hai aur koi node 2 parents wala nahi hai to cycle wali edge redundant hai.

Isliye hume check karna padta hai:

Two-parent conflict

Cycle detection using DSU
**Approach**

Step 1: Node with two parents detect karo

Ek map banaya gaya hai jisme:

child → list of parents

Agar kisi node ke 2 parents milte hain to do candidate edges milte hain:

first = pehla parent edge
sec = dusra parent edge

Second edge ko temporarily skip kar dete hain (child ko 0 kar diya).

Step 2: DSU se cycle detect karo

Ab DSU (Union-Find) run karte hain.

Har edge (u,v) ke liye:

union(u,v)

Agar union fail ho jata hai to cycle detect ho gayi.

Step 3: Result decide karo

Case 1️⃣
Agar two-parent case nahi tha
→ cycle wali edge return karo.

Case 2️⃣
Agar two-parent case tha aur cycle bhi ban gayi
→ first edge return karo.

Case 3️⃣
Agar two-parent case tha lekin cycle nahi bani
→ second edge return karo.
**Complexity**

- Time Complexity

Map building: O(n)

DSU operations: O(n α(n))

Overall: O(n)

(α(n) ≈ constant)

- Space Complexity
O(n)

Parent array
Rank array

HashMap

_Explanation source: [original post](https://leetcode.com/problems/redundant-connection-ii/solutions/7641754/)_

```java
import java.util.*;

class DSU{
    static int par[];
    static int rank[];
    public DSU(int n){
        par=new int[n+1];
        rank=new int[n+1];
        for(int i=0;i<=n;i++){
            par[i]=i;
        }
    }
    public static int find(int x){
        if(par[x]!=x){
            par[x]=find(par[x]);
        }
        return par[x];
    }
    public static boolean union(int x,int y){
        int root1=find(x);
        int root2=find(y);
        if(root1==root2){
            return false;
        }
        if (rank[root1] < rank[root2]) {
            par[root1] = root2;
        } 
        else if (rank[root1] > rank[root2]) {
            par[root2] = root1;
        } 
        else {
            par[root2] = root1;
            rank[root1]++;
        }
       
        return true;
    }
}
public class Solution0685_RedundantConnectionIi_Approach2 {
    public int[] findRedundantDirectedConnection(int[][] edges) {
        int n=edges.length;
        int v=0;
        for(int i=0;i<n;i++){
            v=Math.max(v,Math.max(edges[i][0],edges[i][1]));
        }
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        for(int i=1;i<=v;i++){
            map.put(i,new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            map.get(edges[i][1]).add(edges[i][0]);
        }
        System.out.println(map);

        DSU dsu=new DSU(v);
        int first[]=new int[2];
        int sec[]=new int[2];
        int ind=0;
        for(ind=0;ind<edges.length;ind++){
            if(map.get(edges[ind][1]).size()>1){
                first=edges[ind];
                break;
            }
        }
        int skip=0;
        for(int i=ind+1;i<edges.length;i++){
            if(map.get(edges[i][1]).size()>1){
                sec=edges[i];
                skip=edges[i][1];
                edges[i][1]=0;
                break;
            }
        }
        for(int i=0;i<n;i++){
            if(edges[i][1]==0){
                continue;
            }
            if(!dsu.union(edges[i][0],edges[i][1])){
                if(first[0]==0 && first[1]==0){
                    return edges[i];
                }
                return first;
            }
        }
       sec[1]=skip;
       return sec; 
    }
}
```

### 💡 Approach 3: Java Solution || DSU  — [`Solution0685_RedundantConnectionIi_Approach3.java`](./Solution0685_RedundantConnectionIi_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n* alpha(n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**Disjoint Set**

_Explanation source: [original post](https://leetcode.com/problems/redundant-connection-ii/solutions/6351491/)_

```java
import java.util.*;

public class Solution0685_RedundantConnectionIi_Approach3 {
    class DisjointSet{
        List<Integer> rank=new ArrayList<>();
        List<Integer> parent=new ArrayList<>();
        List<Integer> size=new ArrayList<>();
        public DisjointSet(int n){
            for(int i=0;i<=n;i++){
                rank.add(0);
                size.add(1);
                parent.add(i);
            }
        }
        public int findpar(int n){
            if(n==parent.get(n)) return n;
            int ulp = findpar(parent.get(n));
            parent.set(n,ulp);
            return parent.get(n);
        }
        public void unionByRank(int u, int v) {
            int ulp_u = findpar(u);
            int ulp_v = findpar(v);
            if (ulp_u == ulp_v) return;
            if (rank.get(ulp_u) < rank.get(ulp_v)) {
                parent.set(ulp_u, ulp_v);
            } else if (rank.get(ulp_v) < rank.get(ulp_u)) {
                parent.set(ulp_v, ulp_u);
            } else {
                parent.set(ulp_v, ulp_u);
                int rankU = rank.get(ulp_u);
                rank.set(ulp_u, rankU + 1);
            }
        }
    
        public void unionBySize(int u, int v) {
            int ulp_u = findpar(u);
            int ulp_v = findpar(v);
            if (ulp_u == ulp_v) return;
            if (size.get(ulp_u) < size.get(ulp_v)) {
                parent.set(ulp_u, ulp_v);
                size.set(ulp_v, size.get(ulp_v) + size.get(ulp_u));
            } else {
                parent.set(ulp_v, ulp_u);
                size.set(ulp_u, size.get(ulp_u) + size.get(ulp_v));
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0685_RedundantConnectionIi_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0685_redundant_connection_ii/java/Solution0685_RedundantConnectionIi_Approach1Test.java)
- [`Solution0685_RedundantConnectionIi_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0685_redundant_connection_ii/java/Solution0685_RedundantConnectionIi_Approach2Test.java)
- [`Solution0685_RedundantConnectionIi_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0685_redundant_connection_ii/java/Solution0685_RedundantConnectionIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
