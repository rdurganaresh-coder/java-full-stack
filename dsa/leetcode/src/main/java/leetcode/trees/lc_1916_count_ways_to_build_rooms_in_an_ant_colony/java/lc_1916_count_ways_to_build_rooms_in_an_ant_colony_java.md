<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1916 — Count Ways to Build Rooms in an Ant Colony

### *Trees & Tries · Array, Math, Dynamic Programming, Tree, Depth-First Search, Graph Theory, Topological Sort, Combinatorics, DP on Trees, Fermat's Little Theorem*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1916** | 🔴 Hard | Array, Math, Dynamic Programming, Tree, Depth-First Search, Graph Theory, Topological Sort, Combinatorics, DP on Trees, Fermat's Little Theorem | [`Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1.java`](./Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1.java) · [`Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2.java`](./Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-ways-to-build-rooms-in-an-ant-colony/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are an ant tasked with adding `n` new rooms numbered `0` to `n-1` to your colony. You are given the expansion plan as a **0-indexed** integer array of length `n`, `prevRoom`, where `prevRoom[i]` indicates that you must build room `prevRoom[i]` before building room `i`, and these two rooms must be connected **directly**. Room `0` is already built, so `prevRoom[0] = -1`. The expansion plan is given such that once all the rooms are built, every room will be reachable from room `0`.

You can only build **one room** at a time, and you can travel freely between rooms you have **already built** only if they are **connected**. You can choose to build **any room** as long as its **previous room** is already built.

Return _the**number of different orders** you can build all the rooms in_. Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](./images/lc_1916_count_ways_to_build_rooms_in_an_ant_colony_img1.jpg)
    
    
    **Input:** prevRoom = [-1,0,1]
    **Output:** 1
    **Explanation:** There is only one way to build the additional rooms: 0 → 1 → 2
    

**Example 2:**

**![](./images/lc_1916_count_ways_to_build_rooms_in_an_ant_colony_img2.jpg)**
    
    
    **Input:** prevRoom = [-1,0,0,1,2]
    **Output:** 6
    **Explanation:** The 6 ways are:
    0 → 1 → 3 → 2 → 4
    0 → 2 → 4 → 1 → 3
    0 → 1 → 2 → 3 → 4
    0 → 1 → 2 → 4 → 3
    0 → 2 → 1 → 3 → 4
    0 → 2 → 1 → 4 → 3
    

**Constraints:**

  * `n == prevRoom.length`
  * `2 <= n <= 10^5`
  * `prevRoom[0] == -1`
  * `0 <= prevRoom[i] < n` for all `1 <= i < n`
  * Every room is reachable from room `0` once all the rooms are built.

---

## ☕ Java Solutions

### 💡 Approach 1: O(N) time+space iterative, using dp + multinomial coefficient + inv factorial precomp — [`Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1.java`](./Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

If a tree has k subtrees with s_i sizes and subtrees can be build in n_i ways then the number of ways in which can the tree be build

sum(s_i)! * mul(n_i) / mul(s_i!)

So we use dfs/bfs to traverse all nodes and compute sizes of their subtrees and ways in which can they be built.

As we calculate in modular arithmetics we can substitute division by number with multiplication with it\'s mod inverse.

_Explanation source: [original post](https://leetcode.com/problems/count-ways-to-build-rooms-in-an-ant-colony/solutions/1300951/)_

```java
import java.util.*;

public class Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1 {
    public static final int MOD = (int)1e9 + 7;
    public int waysToBuildRooms(int[] prevRoom) {
        /*
        can view the rooms as a tree with 0 as the root.
        An order of building the rooms is represented by the order in which new nodes of the tree are traversed when going in a special way.
        Always start with the root node of the tree as build always starts with 0.
        From here, can go to any of the root nodes immediate children (i.e. any with prevRoom[i] = 0)
        
        Assume the root node as children c_1 - c_k. 
        If we want to calculate the travsersals/build orders if we first build c_i, observe what can do. 

        Obviously, can treat c_i as new root to it's own subtree and compute it's different traversal orders as a subproblem i.e. dp. 
        However, at any point can also return to start/build diffeernet child paths in c_1 - c_k of original tree.

        Let dp[i] be the ways to build all the rooms in the i-rooted subtree.
        
        Since we can branch and switch between child paths at any time, we can "interlace" different child paths. 

        So each child of i has dp[child[i]] orders for their own subtree, each of which we can combine with the other child orders, to get a product of all child
        orders. Additionally, these child orders can be interlaced in various ways. i.e. child1Tree, child2Tree, child1Tree -> child1Tree, child1Tree, child2Tree or 
        child2Tree, child1Tree, child1Tree are all valid if in tree orderings are valid as both trees should be disjoint. 

        Thus in addition to the combination of orders for dp[i] = product(dp[child[i]]) need to choose ways to interlace.
        know that ith (root) wiill always come first and there will be sz[i]-1 nodes in remaingin tree.
        Therefore sum(sz[child[i]]) for all children of i = sz[i]-1, or there are sz[i]-1 total descendants of ith node.

        Instead of interlacing all at once, we can set up arbitrary indices 1 - (sz[i]-1) where we we choose sz[child] of these indices for the subtree
        rooted at some direct descendant "child" of i to occupy. This gives ((sz[i]-1) choose sz[child]) seleections. 
        Then for the next child, "child2" of i, those indices have already been chosen so only have sz[i]-sz[child1]-1 indices to choose from so there are 
        ((sz[i]-sz[child]-1) choose sz[child2]) selections. This continues for all children until the last where we get 
        sz[child_k] choose sz[child_k] or 1 selection as it must take all not yet selected indices. 

        This means number of interlacings of any set of orderigns of children of tree rooted at i = 
        product((sz[i] - 1 - (sum(child_j) j = 1 to k-1) choose child_k) from k = 1 to s, where s is number of children of i. 
        Let this product = interlace. 

        then dp[i] = product(dp[child] for all children) * interlace.

        this interlace product is also just a multinomial coefficient (sz[i] - 1 choose (sz[child1], sz[child2], ... sz[childk])) = 
        could use the product of binomials for this or could use def = (sz[i]-1)! / (sz[child1]! * sz[child2]! * ...sz[childk]!)

        since am computing answer modulo, would use mod inverse not div, and since sizes are bounded up to n, can just precompute all 
        factorials and mod inv factorials, then compute 
        interlace = (sz[i]-1)! * invFact[sz[child1]] * ... invFact[sz[childk]]

        base case is for leaf nodes with no children, these obviously have one ordering of just themselves. 

        */
        int n = prevRoom.length;
        long[] dp = new long[n];
        Arrays.fill(dp, 1); //since all dp relations are products, fill with multiplicative identity to start with for convenience
        int[] sz = new int[n];
        Arrays.fill(sz, 1); //also all sizes default are 1 as has at least their own node.

        long[] factorial = new long[n];
        long[] invFactorial = new long[n];
        factorial[0] = 1;
        for(int i = 1; i < n; i++) {
            factorial[i] = (factorial[i-1]*i) % MOD;
        }
        invFactorial[n-1] = modExp(factorial[n-1], MOD-2);
        for(int i = n-1; i > 0; i--) {
            invFactorial[i-1] = (invFactorial[i] * i) % MOD; 
        }

        int[] childCnt = new int[n];
        int leaves = n;
        for(int i = 1; i < n; i++) {
            if(++childCnt[prevRoom[i]] == 1) leaves--;
        }

        int[] topoQueue = new int[leaves];
        int queueRight = 0, queueLeft = 0;
        for(int i = 0; i < n; i++) {
            if(childCnt[i] == 0) {
                topoQueue[queueRight++] = i; //leaf nodes are base case with answers = 1 and should be processed first in topological order.
            }
        }
        queueRight = 0;
        
        while(topoQueue[queueLeft] != 0) {
            int curr = topoQueue[queueLeft], parent = prevRoom[curr];
            queueLeft = (queueLeft + 1) % leaves; 

            dp[parent] = (dp[parent] * dp[curr]) % MOD;
            dp[parent] = (dp[parent] * invFactorial[sz[curr]]) % MOD;
            sz[parent] += sz[curr];
            if(--childCnt[parent] == 0) { //if processed all children, then finish dp calc and queue for topo processing
                dp[parent] = (dp[parent] * factorial[sz[parent]-1]) % MOD;
                topoQueue[queueRight] = parent;
                queueRight = (queueRight + 1) % leaves;
            }
        }

        return (int)dp[0];
    }


    private int modExp(long base, int exp) {
        long mult = base, res = 1;
        while(exp > 0) {
            if((exp & 1) == 1) res = (res * mult) % MOD;
            mult = (mult * mult) % MOD;
            exp >>= 1;
        }
        return (int)res;
    }

    
}
```

### 💡 Approach 2: Beats 98%, Java — [`Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2.java`](./Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2.java)

```java
import java.math.BigInteger;
import java.util.*;

public class Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2 {
    private static final int p = 1_000_000_007;
    private static final BigInteger bigP = BigInteger.valueOf(p);


    public int waysToBuildRooms(int[] prevRoom) {
        int n = prevRoom.length;
        List<Integer>[] children = new List[n];
        for (int i = 1; i < n; i++) {
            int father = prevRoom[i];
            if (children[father] == null) children[father] = new LinkedList<>();
            children[father].add(i);
        }

        int[] factors = new int[n];
        int[] inverses = new int[n];
        int[] reverseFactors = new int[n];
        factors[0] = 1;
        reverseFactors[0] = 1;
        for (int i = 1; i < n; i++) {
            factors[i] = (int) (factors[i - 1] * (long) i % p);
            inverses[i] = BigInteger.valueOf(i).modInverse(bigP).intValue();
            reverseFactors[i] = (int) (reverseFactors[i - 1] * (long) inverses[i] % p);
        }

        int[] size = new int[n];
        Arrays.fill(size, 1);
        long[] dp = new long[n];
        Arrays.fill(dp, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        queue.addLast(0);
        while (!queue.isEmpty()) {
            Integer peek = queue.peekLast();
            if (dp[peek] == -1) {
                dp[peek] = 1;
                if (children[peek] != null) {
                    for (Integer child : children[peek]) {
                        queue.addLast(child);
                    }
                }
            } else {
                queue.pollLast();
                if (children[peek] != null) {
                    for (Integer child : children[peek]) {
                        size[peek] += size[child];
                        dp[peek] = dp[peek] * dp[child] % p * reverseFactors[size[child]] % p;
                    }
                    dp[peek] = dp[peek] * factors[size[peek] - 1] % p;
                }
            }
        }
        return (int) dp[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1916_count_ways_to_build_rooms_in_an_ant_colony/java/Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1Test.java)
- [`Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1916_count_ways_to_build_rooms_in_an_ant_colony/java/Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
