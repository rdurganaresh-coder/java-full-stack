<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #3530 — Maximum Profit from Valid Topological Order in DAG

### *Graphs & Shortest Path · Array, Dynamic Programming, Bit Manipulation, Graph Theory, Topological Sort, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3530** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Graph Theory, Topological Sort, Bitmask | [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1.java`](./Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1.java) · [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2.java`](./Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2.java) · [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3.java`](./Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **Directed Acyclic Graph (DAG)** with `n` nodes labeled from `0` to `n - 1`, represented by a 2D array `edges`, where `edges[i] = [u_i, v_i]` indicates a directed edge from node `u_i` to `v_i`. Each node has an associated **score** given in an array `score`, where `score[i]` represents the score of node `i`.

You must process the nodes in a **valid topological order**. Each node is assigned a **1-based position** in the processing order.

The **profit** is calculated by summing up the product of each node's score and its position in the ordering.

Return the **maximum** possible profit achievable with an optimal topological order.

A **topological order** of a DAG is a linear ordering of its nodes such that for every directed edge `u → v`, node `u` comes before `v` in the ordering.

**Example 1:**

**Input:** n = 2, edges = [[0,1]], score = [2,3]

**Output:** 8

**Explanation:**

![](./images/lc_3530_maximum_profit_from_valid_topological_order_in_dag_img1.png)

Node 1 depends on node 0, so a valid order is `[0, 1]`.

Node | Processing Order | Score | Multiplier | Profit Calculation  
---|---|---|---|---  
0 | 1st | 2 | 1 | 2 × 1 = 2  
1 | 2nd | 3 | 2 | 3 × 2 = 6  
  
The maximum total profit achievable over all valid topological orders is `2 + 6 = 8`.

**Example 2:**

**Input:** n = 3, edges = [[0,1],[0,2]], score = [1,6,3]

**Output:** 25

**Explanation:**

![](./images/lc_3530_maximum_profit_from_valid_topological_order_in_dag_img2.png)

Nodes 1 and 2 depend on node 0, so the most optimal valid order is `[0, 2, 1]`.

Node | Processing Order | Score | Multiplier | Profit Calculation  
---|---|---|---|---  
0 | 1st | 1 | 1 | 1 × 1 = 1  
2 | 2nd | 3 | 2 | 3 × 2 = 6  
1 | 3rd | 6 | 3 | 6 × 3 = 18  
  
The maximum total profit achievable over all valid topological orders is `1 + 6 + 18 = 25`.

**Constraints:**

  * `1 <= n == score.length <= 22`
  * `1 <= score[i] <= 10^5`
  * `0 <= edges.length <= n * (n - 1) / 2`
  * `edges[i] == [u_i, v_i]` denotes a directed edge from `u_i` to `v_i`.
  * `0 <= u_i, v_i < n`
  * `u_i != v_i`
  * The input graph is **guaranteed** to be a **DAG**.
  * There are no duplicate edges.

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/C++/Python] Mask DP — [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1.java`](./Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1.java)

#### 📝 Explanation

**Intuition**

We have 22 nodes, looks good for a mask DP solution..

**Explanation**

The code uses bitmask dynamic programming.
need[i] tracks the set of nodes that must be completed before node i, built from the edges using `need[j] |= (1 << i)`.
dp[mask] stores the maximum profit for the set of nodes processed represented by `mask`, where `mask` is a bitmask.
Initially, `dp[0] = 0` because no nodes are processed and profit is zero.
Then, for each `mask`, if `dp[mask] != -1`, the code tries to process every node `i` that has not yet been processed, checking if all prerequisites `need[i]` are satisfied by the current `mask` (i.e., `(mask & need[i]) == need[i]`).
If node `i` can be processed, it creates a new state `mask2 = mask | (1 << i)` and updates `dp[mask2]` to be the maximum of its current value and `dp[mask] + score[i] * pos`, where `pos` is the 1-based position (computed as `mask.bit_count() + 1`).
Finally, it returns `dp[(1 << n) - 1]`, which is the maximum profit when all nodes are processed.

**Complexity**

Time `O(n * 2^n)`
Space `O(2^n)`
<br>

**More DP problems**

Here is small DP problem list.
Good luck and have fun.
- [3530. Maximum Profit from Valid Topological Order in DAG](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/solutions/6689419/javacpython-mask-dp-by-lee215-pfmk/)
- [3459. Length of Longest V-Shaped Diagonal Segment](https://leetcode.com/problems/length-of-longest-v-shaped-diagonal-segment/solutions/6427839/python-dp/)
- [3363. Find the Maximum Number of Fruits Collected](https://leetcode.com/problems/find-the-maximum-number-of-fruits-collected/discuss/6075890/JavaC%2B%2BPython-First-child-go-diagonal)
- [3352. Count K-Reducible Numbers Less Than N](https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/discuss/6028638/JavaC%2B%2BPython-DP)
- [3351. Sum of Good Subsequences](https://leetcode.com/problems/sum-of-good-subsequences/discuss/6028686/JavaC%2B%2BPython-DP)
- [3336. Find the Number of Subsequences With Equal GCD](https://leetcode.com/problems/find-the-number-of-subsequences-with-equal-gcd/discuss/5973616/JavaC%2B%2BPython-2D-DP)
- [3335. Total Characters in String After Transformations I](https://leetcode.com/problems/total-characters-in-string-after-transformations-i/discuss/5973021/Python-DP)
- [3316. Find Maximum Removals From Source String](https://leetcode.com/problems/find-maximum-removals-from-source-string/discuss/5904277/JavaC%2B%2BPython-DP)
- [3202. Find the Maximum Length of Valid Subsequence II](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/discuss/5389350/JavaC%2B%2BPython-1d-DP)
- [3193. Count the Number of Inversions](https://leetcode.com/problems/count-the-number-of-inversions/discuss/5353127/Python-DP)
- [3177. Find the Maximum Length of a Good Subsequence II](https://leetcode.com/problems/find-the-maximum-length-of-a-good-subsequence-ii/discuss/5280172/JavaC%2B%2BPython-DP-Solution)
- [3148. Maximum Difference Score in a Grid](https://leetcode.com/problems/maximum-difference-score-in-a-grid/discuss/5145704/JavaC%2B%2BPython-Minimum-on-Top-Left)
- [3147. Taking Maximum Energy From the Mystic Dungeon](https://leetcode.com/problems/taking-maximum-energy-from-the-mystic-dungeon/discuss/5145723/JavaC%2B%2BPython-DP)
- [2920. Maximum Points After Collecting Coins From All Nodes](https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/discuss/4220643/JavaC%2B%2BPython-DP)
- [2919. Minimum Increment Operations to Make Array Beautiful](https://leetcode.com/problems/minimum-increment-operations-to-make-array-beautiful/discuss/4220717/JavaC%2B%2BPython-Easy-and-Concise-DP-O(1)-Space)
- [2896. Apply Operations to Make Two Strings Equal](https://leetcode.com/problems/apply-operations-to-make-two-strings-equal/discuss/4144041/JavaC%2B%2BPython-DP-One-Pass-O(1)-Space)
- [2830. Maximize the Profit as the Salesman](https://leetcode.com/problems/maximize-the-profit-as-the-salesman/discuss/3934188/JavaC%2B%2BPython-DP)
- [2008. Maximum Earnings From Taxi](https://leetcode.com/problems/maximum-earnings-from-taxi/discuss/1470941/JavaC%2B%2BPython-DP-solution)
- [1751. Maximum Number of Events That Can Be Attended II](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/discuss/1052581/Python-DP)
- [1235. Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/discuss/409009/Python-DP-Solution)

_Explanation source: [original post](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/solutions/6689419/)_

```java
import java.util.*;

public class Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1 {
    public int maxProfit(int n, int[][] edges, int[] score) {
            int[] need = new int[n];
            for (int[] e : edges) {
                int i = e[0], j = e[1];
                need[j] |= (1 << i);
            }
            int[] dp = new int[1 << n];
            Arrays.fill(dp, -1);
            dp[0] = 0;
            for (int mask = 0; mask < (1 << n); ++mask) {
                if (dp[mask] == -1) continue;
                int pos = Integer.bitCount(mask) + 1;
                for (int i = 0; i < n; ++i) {
                    if (((mask >> i) & 1) == 0 && (mask & need[i]) == need[i]) {
                        int mask2 = mask | (1 << i);
                        dp[mask2] = Math.max(dp[mask2], dp[mask] + score[i] * pos);
                    }
                }
            }
            return dp[(1 << n) - 1];
        }
}
```

### 💡 Approach 2: Bottom up Bitmask DP + Marking necessary predecessor/prereq masks — [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2.java`](./Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2.java)

```java
import java.util.*;

public class Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2 {
    public int maxProfit(int n, int[][] edges, int[] score) {
        //shouldn't greedy work here as can always choose smallest score available topologically first to save larger for the end, as not forced to go down chosen branches, just unlocks
        //only reason would want to defy is maybe to unlock a branch early, but would only want to reach early if it has a low score
        //so a not greedy case would have something like Node(Score 8) --> node [score 1]    Node(score 5) greedy 5*1 + 8*2 + 3 = 24, vs 8*1 + 1*2 + 5*3 = 25

        //maybe dp then, let dp[mask] = the max score with all nodes marked by mask processed, and not marked unprocessed. for every mask of processed, 
        //the processed will unlock a set of unprocessed to allow, so 

        int[] predMasks = new int[n]; //mark all necessary predecessors to process before node with masks
        for(int[] edge : edges) predMasks[edge[1]] |= (1 << edge[0]);

        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1); //fill all masks with -1 initially to denote impossible/uncalced
        dp[0] = 0;
        for(int mask = 1; mask < 1 << n; mask++) {
            int pos = Integer.bitCount(mask); //as the bit count gives bits processed so if i bits were processed then the last processed bit/node was in ith pos/idx
            for(int lastProcessed = 0; lastProcessed < n; lastProcessed++) {
                if((mask & (1 << lastProcessed)) == 0) continue; //skip values that aren't in the processed mask/set at all
                if((mask & predMasks[lastProcessed]) != predMasks[lastProcessed] || dp[mask & ~(1 << lastProcessed)] == -1) continue; 
                dp[mask] = Math.max(dp[mask], dp[mask & ~(1 << lastProcessed)] + pos*score[lastProcessed]);
            }
        }

        return dp[(1 << n)-1];
    }
}
```

### 💡 Approach 3: [Explained] Easy & concise solution — [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3.java`](./Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3.java)

#### 📝 Explanation

**Intuition**

- The constraints for the problem (around 22) hints that this is a 2^n time complexity problem instead of n!. So a straightforward backtracking won't work. DP is common in converting n! into 2^n (another example of this is travelling salesman problem).
- dp[mask] holds the max score we can get starting from the point k nodes are visited which are defined by the mask. if ith bit of mask is 1, it means that in the current state ith node is already visited.

**Approach**

- In the solve method we consider each one of the possible nodes we can visit: whose indegree is 0 and that we havent visited before. We find the max of scoreFromCurrentVisit + maxScoreFromRestOfTheVisits(dp value). We save this to the dp array for future use.

**Complexity**

- Time complexity:
$$O(n * 2^n )$$ even though number of states is 2^n, each solve method does O(n) work, so complexity becomes n * 2^n.

- Space complexity:
$$O(2^n)$$ for the dp array

_Explanation source: [original post](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/solutions/6693358/)_

```java
import java.util.*;

public class Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3 {
    int[] dp;
    int n;
    List<List<Integer>> adjList;
    int[] score;
    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;
        adjList = new ArrayList<>();
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) adjList.add(new ArrayList<>());
        for (int[] edge : edges) {
            adjList.get(edge[0]).add(edge[1]);
            indegree[edge[1]]++;
        }
        dp = new int[1 << n];
        Arrays.fill(dp, -1);

        return solve(0, indegree, new ArrayList<>());
    }

    int solve(int mask, int[] indegree, List<Integer> visitOrder) {
        if (mask == (1 << n) - 1) {
            // We visited all the nodes, there's nothing else to do.
            // return 0 as the max score starting from this state.
            return 0;
        }
        if (dp[mask] != -1) return dp[mask];

        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0 && (mask & (1 << i)) == 0) {
                // try visiting i
                int newMask = mask | 1 << i;
                visitOrder.add(i);
                for (int edge: adjList.get(i)) indegree[edge]--;
                int scoreFromVisit = score[i] * (Integer.bitCount(mask) + 1);
                ans = Math.max(ans, scoreFromVisit + solve(newMask, indegree, visitOrder));
                // backtrack the state not to affect the rest of the computations
                visitOrder.removeLast();
                for (int edge: adjList.get(i)) {
                    indegree[edge]++;
                }
            }
        }
        dp[mask] = ans;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_3530_maximum_profit_from_valid_topological_order_in_dag/java/Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1Test.java)
- [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_3530_maximum_profit_from_valid_topological_order_in_dag/java/Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2Test.java)
- [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_3530_maximum_profit_from_valid_topological_order_in_dag/java/Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
