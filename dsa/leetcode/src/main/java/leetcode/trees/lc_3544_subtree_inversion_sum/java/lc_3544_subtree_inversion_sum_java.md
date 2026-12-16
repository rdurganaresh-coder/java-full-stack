<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3544 — Subtree Inversion Sum

### *Trees & Tries · Array, Dynamic Programming, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3544** | 🔴 Hard | Array, Dynamic Programming, Tree, Depth-First Search | [`Solution3544_SubtreeInversionSum_Approach1.java`](./Solution3544_SubtreeInversionSum_Approach1.java) · [`Solution3544_SubtreeInversionSum_Approach2.java`](./Solution3544_SubtreeInversionSum_Approach2.java) · [`Solution3544_SubtreeInversionSum_Approach3.java`](./Solution3544_SubtreeInversionSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/subtree-inversion-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an undirected tree rooted at node `0`, with `n` nodes numbered from 0 to `n - 1`. The tree is represented by a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates an edge between nodes `u_i` and `v_i`.

You are also given an integer array `nums` of length `n`, where `nums[i]` represents the value at node `i`, and an integer `k`.

You may perform **inversion operations** on a subset of nodes subject to the following rules:

  * **Subtree Inversion Operation:**

    * When you invert a node, every value in the subtree rooted at that node is multiplied by -1.

  * **Distance Constraint on Inversions:**

    * You may only invert a node if it is "sufficiently far" from any other inverted node.

    * Specifically, if you invert two nodes `a` and `b` such that one is an ancestor of the other (i.e., if `LCA(a, b) = a` or `LCA(a, b) = b`), then the distance (the number of edges on the unique path between them) must be at least `k`.




Return the **maximum** possible **sum** of the tree's node values after applying **inversion operations**.

**Example 1:**

**Input:** edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]], nums = [4,-8,-6,3,7,-2,5], k = 2

**Output:** 27

**Explanation:**

![](./images/lc_3544_subtree_inversion_sum_img1.jpg)

  * Apply inversion operations at nodes 0, 3, 4 and 6.
  * The final `nums` array is `[-4, 8, 6, 3, 7, 2, 5]`, and the total sum is 27.



**Example 2:**

**Input:** edges = [[0,1],[1,2],[2,3],[3,4]], nums = [-1,3,-2,4,-5], k = 2

**Output:** 9

**Explanation:**

![](./images/lc_3544_subtree_inversion_sum_img2.jpg)

  * Apply the inversion operation at node 4.
  * The final `nums` array becomes `[-1, 3, -2, 4, 5]`, and the total sum is 9.



**Example 3:**

**Input:** edges = [[0,1],[0,2]], nums = [0,-1,-2], k = 3

**Output:** 3

**Explanation:**

Apply inversion operations at nodes 1 and 2.

**Constraints:**

  * `2 <= n <= 5 * 10^4`
  * `edges.length == n - 1`
  * `edges[i] = [u_i, v_i]`
  * `0 <= u_i, v_i < n`
  * `nums.length == n`
  * `-5 * 10^4 <= nums[i] <= 5 * 10^4`
  * `1 <= k <= 50`
  * The input is generated such that `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: DP based off choosing which subtree roots to invert. With Explanation. — [`Solution3544_SubtreeInversionSum_Approach1.java`](./Solution3544_SubtreeInversionSum_Approach1.java)

#### 📝 Explanation

It feels like a dp problem initially as we are taking the sum of different subtrees so that makes it seem like we should be able to break it into

dp[root] = some root term + sum(dp[children] terms)

however, we can alternate between flipping all of the subtree from pos to neg, so need to take that into account.

in order to do that, will need to know when we can and when we can't flip, so in addition to doing dp on the subtree root parameter, also add a parameter "x", where x is the amount of nodes down until we can invert again.

This will allow us to do a pattern like
dp[root][x] = root term + sum(dp[children][x-1])
as long as x > 0, as when it's > 0, we can't invert just yet as there still lingers an ancestor k-x above which was inverted.

for the x = 0 case, can simply split into two different calculations:
    - trying to invert
    - not inverting
if we don't immediately invert, then we take root term + sum(dp[children][0]), as x still remains 0 for children because we haven't added a new closer ancestor to push distance farther down the tree

if we do invert then need to somehow propogate this up the tree to all in the child subtrees.

Cant simply do -root_term - sum(dp[children]), as dp has the goal of maximizing sum, which means negating it would minimize the sum! This is the opposite of what we want.

So could solve this by calcing a min and max for dp as -1*min should be max, however we can also just keep it one single dp and add a sign paramter so the later maximizing for dp sums takes into account the flipped sign and returns the max sum with said flipped sign

So this gives a 3D dp state of dp[i][x][s] = the max sum of subtree vals rooted at 'i' where can make the next flip at x further deep into the tree with the current sign "flip state" = s.

have dp[i][x][s] = s*nums[i] + (sum[dp[child][x-1][s]]) for all x > 0

for x = 0 have
dp[i][0][s]
= MAX(s*nums[i] + sum[dp[child][0][s]], -s*nums[i] + sum[dp[child][k-1][-s]]) as the second term in max represents flipping the sign, so add -s*num instead of s*num, flip sign to -s for all future children, and reset the flip distance all the way back to k-1 for children.

_Explanation source: [original post](https://leetcode.com/problems/subtree-inversion-sum/solutions/6731248/)_

```java
import java.util.*;

public class Solution3544_SubtreeInversionSum_Approach1 {
    public long subtreeInversionSum(int[][] edges, int[] nums, int k) {

        int n = nums.length;
        int[] deg = new int[n];
        for(int[] edge : edges) {
            deg[edge[0]]++;
            deg[edge[1]]++;
        }
        int[][] tree = new int[n][];
        for(int i = 0; i < n; i++) tree[i] = new int[deg[i]];
        Arrays.fill(deg, 0);
        for(int[] edge : edges) {
            tree[edge[0]][deg[edge[0]]++] = edge[1];
            tree[edge[1]][deg[edge[1]]++] = edge[0];
        }
        
        long[][][] dp = new long[n][k][2];
        for(long[][] mat : dp) for(long[] row : mat) Arrays.fill(row, 1L << 36);

        return compute(0, -1, 0, k, 1, tree, nums, dp);
    }


    private long compute(int node, int parent, int x, int k, int sign, int[][] tree, int[] nums, long[][][] dp) {
        if(dp[node][x][(sign + 1)/2] != (1L << 36)) return dp[node][x][(sign + 1)/2];
        long res = sign*nums[node];
        int next = x == 0 ? 0 : x-1;
        for(int child : tree[node]) {
            if(child == parent) continue;
            res += compute(child, node, next, k, sign, tree, nums, dp);
        }
        if(x == 0) {
            long inverseSum = -sign*nums[node];
            for(int child : tree[node]) {
                if(child == parent) continue;
                inverseSum += compute(child, node, k-1, k, -sign, tree, nums, dp);
            }
            res = Math.max(res, inverseSum);
        }
        return dp[node][x][(sign + 1)/2] = res;
    }
}
```

### 💡 Approach 2: Tree DP | Memoization | Parity and Distance States — [`Solution3544_SubtreeInversionSum_Approach2.java`](./Solution3544_SubtreeInversionSum_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The first observation is that in a tree, inverting a subtree changes the signs of all values inside that subtree. If we invert a subtree, every value in it changes from positive to negative or vice versa, while inversions performed on nested subtrees can change the signs again.

So, instead of explicitly performing inversions, we can keep track of the parity of the number of inversions affecting the current node. If the parity is even, its value retains its original sign; if it is odd, its sign is reversed.

Now, there is an additional restriction: we can only perform another inversion when the distance condition represented by k is satisfied. Therefore, we also need to track the distance from the most recent inversion boundary, capped at k. This tells us whether another inversion is currently allowed.

These observations lead us to a tree DP with three states: node, parity, and dist.

For each node, we consider two possibilities:
- **Do not invert the current subtree: The current node retains its sign according to the existing parity. We recursively process its children with the same parity, while increasing the distance, capped at k.**
- **Invert the current subtree: This is allowed only when dist >= k. The parity flips, so the current node's sign changes. We then process the children with the new parity and reset the distance to 1.
We take the maximum of these two possibilities and memoize the result so that each state is computed only once.**

**Approach**

<!-- Describe your approach to solving the problem. -->
Build an adjacency list from the given edges to represent the tree.

Define dp[node][parity][dist] as the maximum inversion sum obtainable from the subtree rooted at node, given the current inversion parity and distance state.

In the recursive function:
- Return the memoized result if the state has already been computed.
- Calculate the result without inverting the current subtree.
- If dist >= k, calculate the result after inverting the current subtree, flipping the parity and resetting the distance for its children.
- Store and return the maximum of both choices.

Start the recursion from node 0, with initial parity 0 and distance k.

**Complexity**

- Time complexity: **\(O(nk)\), because there are \(n * 2 * (k+1)\) possible DP states, and each state processes its children.**

- Space complexity: **\(O(nk)\), for the memoization table and the recursion stack/tree representation.**

_Explanation source: [original post](https://leetcode.com/problems/subtree-inversion-sum/solutions/8586314/)_

```java
import java.util.*;

public class Solution3544_SubtreeInversionSum_Approach2 {
    List<List<Integer>>adj;
    int k;
    int nums[];
    Long dp[][][];
    public Long helper(int node, int par, int parity, int dist){
        
        if(dp[node][parity][dist] != null) return dp[node][parity][dist];
        long yo = Long.MIN_VALUE;
        if(dist >= k){
            int newParity = 1-parity; 
            if((newParity & 1) == 0) yo = nums[node];
            else yo = (-1 * nums[node]);
            for(int neigh : adj.get(node)){
                if(neigh == par) continue;

                yo += helper(neigh, node, newParity, 1);
            }
        }

        long curr = (parity & 1) == 0 ? nums[node] : (-1*nums[node]);
        for(int neigh : adj.get(node)){
            if(neigh == par) continue;
            int newDist = dist == k ? k : dist+1; 
            curr += helper(neigh, node, parity, newDist);
        }

        return dp[node][parity][dist] = Math.max(yo, curr);
    }
    public long subtreeInversionSum(int[][] edges, int[] nums, int k) {
        //eze
        this.nums = nums;
        this.k = k;
        adj = new ArrayList<>();
        for(int i = 0; i < nums.length;i++){
            adj.add(new ArrayList<>());
        }

        for(int edge[] : edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        dp = new Long[nums.length+1][2][k+1];
        for(int i = 0; i <= nums.length;i++){
            for(int j = 0; j < 2 ;j++){
                Arrays.fill(dp[i][j] , null);
            }
        }

        //so the states would be node, parity, dist
        return helper(0, -1, 0, k);
    }
}
```

### 💡 Approach 3: simple easy to understand PostOrder and DP solution. — [`Solution3544_SubtreeInversionSum_Approach3.java`](./Solution3544_SubtreeInversionSum_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
dp[i][j][1] implies maximum value we can obtain that has flipped node at a distance of j in subtree, dp[i][j][0] implies minimum value for the same.

**Approach**

<!-- Describe your approach to solving the problem. -->
Order edges edges are unordered i.e edge(u,v) implies either u->v or v <-u.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n*K)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n*K)

_Explanation source: [original post](https://leetcode.com/problems/subtree-inversion-sum/solutions/6753666/)_

```java
import java.util.*;

public class Solution3544_SubtreeInversionSum_Approach3 {
    long dp[][][];
    HashMap<Integer, HashSet<Integer>> adj = new HashMap<>();

    public void postOrder(int i, int nums[], int n, int k) {
        if (adj.get(i) == null || adj.get(i).size() == 0) {
            for (int t = k; t > 0; t--) {
                dp[i][t][0] = nums[i];
                dp[i][t][1] = nums[i];
            }
            dp[i][0][0] = Math.min(nums[i], -nums[i]);
            dp[i][0][1] = Math.max(nums[i], -nums[i]);
            return;
        }
        for (int j : adj.get(i)) {
            postOrder(j, nums, n, k);
            for (int t = k; t > 0; t--) {
                dp[i][t][0] += dp[j][t - 1][0];
                dp[i][t][1] += dp[j][t - 1][1];
            }
            dp[i][0][0] -= dp[j][k][1];
            dp[i][0][1] -= dp[j][k][0];
        }
        dp[i][k][0] += nums[i];
        dp[i][k][1] += nums[i];
        dp[i][0][0] -= nums[i];
        dp[i][0][1] -= nums[i];

        for (int t = k - 1; t > 0; t--) {
            dp[i][t][0] += nums[i];
            dp[i][t][1] += nums[i];
            dp[i][t][0] = Math.min(dp[i][t][0], dp[i][t + 1][0]);
            dp[i][t][1] = Math.max(dp[i][t][1], dp[i][t + 1][1]);
        }
        dp[i][0][0] = Math.min(dp[i][0][0], dp[i][1][0]);
        dp[i][0][1] = Math.max(dp[i][0][1], dp[i][1][1]);
    }

    public long subtreeInversionSum(int[][] edges, int[] nums, int k) {
        if(k==0 || k==1){
            long sum=0;
            for(int i:nums){
                sum+=Math.max(i,-i);
            }
            return sum;
        }
        k -= 1;
        int n=nums.length;
        for (int edge[] : edges) {
            if (adj.get(edge[0]) == null) {
                adj.put(edge[0], new HashSet<Integer>());
            }
            if (adj.get(edge[1]) == null) {
                adj.put(edge[1], new HashSet<Integer>());
            }
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        int topo[] = new int[n];
        // int i = 0;
        int c = 0;
        for (int i = 0; i < n; i++) {
            for (int j : adj.get(topo[i])) {
                adj.get(j).remove(topo[i]);
                topo[++c] = j;
            }

        }

        // int n = nums.length;
        dp = new long[n][k + 1][2];
        postOrder(0, nums, n, k);
        // System.out.println(Arrays.deepToString(dp));
        return dp[0][0][1];

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3544_SubtreeInversionSum_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3544_subtree_inversion_sum/java/Solution3544_SubtreeInversionSum_Approach1Test.java)
- [`Solution3544_SubtreeInversionSum_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3544_subtree_inversion_sum/java/Solution3544_SubtreeInversionSum_Approach2Test.java)
- [`Solution3544_SubtreeInversionSum_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3544_subtree_inversion_sum/java/Solution3544_SubtreeInversionSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
