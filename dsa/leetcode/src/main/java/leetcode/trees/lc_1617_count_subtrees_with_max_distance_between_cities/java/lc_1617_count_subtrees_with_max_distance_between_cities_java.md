<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1617 — Count Subtrees With Max Distance Between Cities

### *Trees & Tries · Dynamic Programming, Bit Manipulation, Tree, Enumeration, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1617** | 🔴 Hard | Dynamic Programming, Bit Manipulation, Tree, Enumeration, Bitmask | [`Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1.java`](./Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1.java) · [`Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2.java`](./Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-subtrees-with-max-distance-between-cities/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` cities numbered from `1` to `n`. You are given an array `edges` of size `n-1`, where `edges[i] = [u_i, v_i]` represents a bidirectional edge between cities `u_i` and `v_i`. There exists a unique path between each pair of cities. In other words, the cities form a **tree**.

A **subtree** is a subset of cities where every city is reachable from every other city in the subset, where the path between each pair passes through only the cities from the subset. Two subtrees are different if there is a city in one subtree that is not present in the other.

For each `d` from `1` to `n-1`, find the number of subtrees in which the **maximum distance** between any two cities in the subtree is equal to `d`.

Return _an array of size_ `n-1` _where the_`d^th` ___element**(1-indexed)** is the number of subtrees in which the **maximum distance** between any two cities is equal to _`d`.

**Notice** that the **distance** between the two cities is the number of edges in the path between them.

**Example 1:**

**![](./images/lc_1617_count_subtrees_with_max_distance_between_cities_img1.png)**
    
    
    **Input:** n = 4, edges = [[1,2],[2,3],[2,4]]
    **Output:** [3,4,0]
    **Explanation:** The subtrees with subsets {1,2}, {2,3} and {2,4} have a max distance of 1.
    The subtrees with subsets {1,2,3}, {1,2,4}, {2,3,4} and {1,2,3,4} have a max distance of 2.
    No subtree has two nodes where the max distance between them is 3.
    

**Example 2:**
    
    
    **Input:** n = 2, edges = [[1,2]]
    **Output:** [1]
    

**Example 3:**
    
    
    **Input:** n = 3, edges = [[1,2],[2,3]]
    **Output:** [2,1]
    

**Constraints:**

  * `2 <= n <= 15`
  * `edges.length == n-1`
  * `edges[i].length == 2`
  * `1 <= u_i, v_i <= n`
  * All pairs `(u_i, v_i)` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: 4/7/26 - BFS + Bitmask — [`Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1.java`](./Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-subtrees-with-max-distance-between-cities/solutions/8375851/)_

```java
import java.util.*;

public class Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1 {

    // Intuition:
    // Since n <= 15, we can enumerate every possible subset of nodes using a bitmask.
    // For each subset, we need to:
    // 1. Check if the selected nodes form a connected subgraph.
    // 2. If connected, compute its diameter.
    //
    // To avoid repeatedly computing shortest paths for every subset,
    // we first precompute the distance between every pair of nodes
    // by running a BFS from each node.
    //
    // Then for every connected subset, the diameter is simply the
    // maximum precomputed distance among all pairs of selected nodes.
    //
    // Time Complexity:
    // Precomputing distances : O(n^2)
    // Enumerating subsets    : O(2^n * n^2)
    // Overall                : O(2^n * n^2)
    //
    // Space Complexity: O(n^2)

    List<Integer> adj[];

    public int[] countSubgraphsForEachDiameter(int n, int[][] edges) {

        // Build the adjacency list of the tree.
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++)
            adj[i] = new ArrayList<>();

        for (int e[] : edges) {
            int u = e[0] - 1, v = e[1] - 1;
            adj[u].add(v);
            adj[v].add(u);
        }

        // dist[i][j] = shortest distance between nodes i and j.
        // Since the graph is a tree, running BFS from every node
        // computes all pairwise distances.
        int dist[][] = new int[n][n];

        for (int i = 0; i < n; i++)
            Arrays.fill(dist[i], -1);

        for (int i = 0; i < n; i++) {
            dist[i][i] = 0;

            Queue<int[]> q = new LinkedList<>();
            q.offer(new int[]{i, -1, 0});

            while (!q.isEmpty()) {
                int arr[] = q.poll();
                int u = arr[0], p = arr[1], d = arr[2];

                for (int v : adj[u]) {
                    if (v == p)
                        continue;

                    dist[i][v] = d + 1;
                    q.offer(new int[]{v, u, d + 1});
                }
            }
        }

        // res[d - 1] stores the number of connected subgraphs
        // having diameter d.
        int res[] = new int[n - 1];

        // Enumerate every non-empty subset of nodes.
        for (int mask = 1; mask < (1 << n); mask++) {

            boolean nodes[] = new boolean[n];
            int start = n;
            int count = 0;

            // Decode the bitmask.
            // Also remember one selected node to start the BFS.
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    nodes[i] = true;
                    start = Math.min(start, i);
                    count++;
                }
            }

            // Check whether the selected nodes form a connected subgraph.
            Queue<Integer> q = new LinkedList<>();
            Set<Integer> visited = new HashSet<>();

            visited.add(start);
            q.offer(start);

            while (!q.isEmpty()) {
                int u = q.poll();

                for (int v : adj[u]) {
                    if (nodes[v] && !visited.contains(v)) {
                        visited.add(v);
                        q.offer(v);
                    }
                }
            }

            // Ignore disconnected subsets.
            if (visited.size() != count)
                continue;

            // Compute the diameter by taking the maximum distance
            // among every pair of selected nodes.
            int maxD = 0;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (nodes[i] && nodes[j]) {
                        maxD = Math.max(maxD, dist[i][j]);
                    }
                }
            }

            // Diameter 0 corresponds to a single-node subset,
            // which is not counted in the answer.
            if (maxD >= 1)
                res[maxD - 1]++;
        }

        return res;
    }
}
```

### 💡 Approach 2: Adjacency matrix, Dynamic Programming , Graph Traversal  , Bit Manipulation .. — [`Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2.java`](./Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- There are different subsets or combinations of cities ;
- The adjacency matrix represents nodes or cities that are neighbors ;
**Approach**

<!-- Describe your approach to solving the problem. -->
- Create the adjacency matrix and assign the values within it ;
- Run a graph traversal algorithm to determine the distance between any two nodes ;
- Use dynamic programming  and bit manipulation to resolve the combinations or subsets of cities ;
- dynamics[i] represents the maximum distance between cities of the bitmask i ;
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- O ((n^2)*(2^n))
- The graph traversal algorithm used to manipulate the dynamic programming state array  ;
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- O(2^n)
- The number of subsets of nodes in the graph  ;

_Explanation source: [original post](https://leetcode.com/problems/count-subtrees-with-max-distance-between-cities/solutions/7451905/)_

```java
import java.util.*;

import java.util.Arrays; 
 
public class Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2 {  
    public static int[][] matrix ;    
    public static int[][] resonance ;    
    public static int[][] reference ;   
    public static int[] visited  ;  
    static {
        int spans=  (int)Math.pow(2,15) ; 
         reference = new int[spans][15] ; 
        for (int fc=0;fc<spans;fc++){
            int[] phase = convert (fc,15) ; 
            reference[fc] = phase ;  
        } 
    //    System.out.println (Arrays.deepToString (reference)) ; 
    }
    public static void traverse(int index){
        Queue<int[]> elements = new LinkedList<int[]>()   ; 
        elements.offer (new int[]{index,0}) ; 
        resonance[index][index] = 0 ; 
         while(elements.size()>0){
            int[] phase  = elements.element() ; 
            elements.poll() ; 
            int[] sequence =  matrix[phase[0]] ; 
            for(int fc=0;fc<sequence.length;fc++){
                int temps = fc;  
                if(sequence[temps]!=-2){
                    if(resonance[index][temps]<=phase[1]+1){continue ; } 
                    resonance[index][temps] = phase[1]+1 ; 
                    elements.offer ( new int[]{temps,phase[1]+1})  ;
                }
            }
         }
    }  
    public static int[] convert(int initial,int range){
        int[] theta = new int[range] ; 
        int index = 0  ;  
        int delta = initial ; 
        while(delta>0){
            theta[index] = delta%2 ; 
            delta = delta/2  ; 
            index = index+1 ;  
        } 
        return  theta ; 
    }
    public int[] countSubgraphsForEachDiameter(int n, int[][] edges) {
        int range = (int)Math.pow(2,n ) ;        
        int[] dynamics = new int[range ] ;
       // int [][] dynamics = new int[n][range ] ;   
        resonance = new int[n][ n] ;  //[range][range] ; 
        matrix = new int[n][n] ;    
        visited = new int[n] ; 
        for(int fe=n-1;fe>=0;fe--){ 
            Arrays.fill(matrix[fe],-2) ;   
            Arrays.fill(resonance[fe],n*n) ; 
            visited[fe] = -2 ;  
        } 
        for(int fe=0;fe<edges.length;fe++){
            int[] phase = edges[fe]  ;
            matrix[phase[1]-1][phase[0]-1] = -1 ; 
            matrix[phase[0]-1][phase[1]-1] = -1 ; 
        }   
        for(int fe=n-1;fe>=0;fe--){
            traverse(fe) ;   
         //   Arrays.fill(dynamics[fe],-2) ; 
        }  
    System.out.println(Arrays.deepToString (resonance)) ; 
       // dynamics[0][0] = -1 ;   
       Arrays.fill (dynamics,-1) ;  
       // dynamics[0] = 0 ;    
       Queue<Integer> capacitor = new LinkedList<Integer>() ; 
    capacitor.offer (Integer.valueOf(n-1)) ; 
  //   int[] visited = new int 
  visited[n-1]  =  -1 ; 
        while(capacitor.size()>0){
        Integer temps = capacitor.element() ;
     //  for(int fc=n-1;fc>=0;fc--){  
          //  dynamics[fc] =  
          capacitor.poll() ; 
          int previousC = (int)Math.pow(2,temps);  //fc) ; 
        dynamics[previousC] = 0 ; 
            for(int fe=range-1;fe>=0;fe--){
                if(dynamics[fe]!=-1){
                    int[] previous = reference[fe] ;   
                    boolean predicate = false ;  
                    int  delta = 0 ;   
        //            System.out.println(Arrays.toString(previous))  ; 
                     for(int fg=n-1;fg>=0;fg--){    
                        if(previous[fg]==1){
                        if(resonance[fg][temps]==1){predicate = true ; }  
                        delta = Math.max(resonance[fg][temps],delta) ;//(matrix[fg][fc],delta) ; }
                    }  }
                    if(predicate==true|fe==0){   
                         dynamics[fe|previousC] =  delta ;  
                    }
                }
            }  
            for(int fg=n-1;fg>=0;fg--){
               // int  temps = fg ; 
                if(matrix[temps][fg]==-1){
                    if(visited[fg]!=-1){
                        visited[fg] = -1  ;  
                        capacitor.offer(Integer.valueOf(fg)) ;
                      //  elements.offer(Integer.valueOf(fg)) ;
                    }  
                }
            }
        }   
      //  System.out.println(Arrays.toString(dynamics)) ;  
      int[] inductor = new int[n-1] ; 
      for(int fe=range-1;fe>=0;fe--){
        if(dynamics[fe]>=1){
            inductor[dynamics[fe]-1]++ ; 
        }
      }
        return inductor ;  // matrix[n-1] ; 
     }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1617_count_subtrees_with_max_distance_between_cities/java/Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1Test.java)
- [`Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1617_count_subtrees_with_max_distance_between_cities/java/Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
