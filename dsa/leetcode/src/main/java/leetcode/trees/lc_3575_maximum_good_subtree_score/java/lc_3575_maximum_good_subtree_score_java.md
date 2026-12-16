<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3575 — Maximum Good Subtree Score

### *Trees & Tries · Array, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3575** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search, Bitmask | [`Solution3575_MaximumGoodSubtreeScore_Approach1.java`](./Solution3575_MaximumGoodSubtreeScore_Approach1.java) · [`Solution3575_MaximumGoodSubtreeScore_Approach2.java`](./Solution3575_MaximumGoodSubtreeScore_Approach2.java) · [`Solution3575_MaximumGoodSubtreeScore_Approach3.java`](./Solution3575_MaximumGoodSubtreeScore_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-good-subtree-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an undirected tree rooted at node 0 with `n` nodes numbered from 0 to `n - 1`. Each node `i` has an integer value `vals[i]`, and its parent is given by `par[i]`.

A **subset** of nodes within the **subtree** of a node is called **good** if every digit from 0 to 9 appears **at most** once in the decimal representation of the values of the selected nodes.

The **score** of a good subset is the sum of the values of its nodes.

Define an array `maxScore` of length `n`, where `maxScore[u]` represents the **maximum** possible sum of values of a good subset of nodes that belong to the subtree rooted at node `u`, including `u` itself and all its descendants.

Return the sum of all values in `maxScore`.

Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** vals = [2,3], par = [-1,0]

**Output:** 8

**Explanation:**

![](./images/lc_3575_maximum_good_subtree_score_img1.png)

  * The subtree rooted at node 0 includes nodes `{0, 1}`. The subset `{2, 3}` is __ good as the digits 2 and 3 appear only once. The score of this subset is `2 + 3 = 5`.
  * The subtree rooted at node 1 includes only node `{1}`. The subset `{3}` is __ good. The score of this subset is 3.
  * The `maxScore` array is `[5, 3]`, and the sum of all values in `maxScore` is `5 + 3 = 8`. Thus, the answer is 8.



**Example 2:**

**Input:** vals = [1,5,2], par = [-1,0,0]

**Output:** 15

**Explanation:**

**![](./images/lc_3575_maximum_good_subtree_score_img2.png)**

  * The subtree rooted at node 0 includes nodes `{0, 1, 2}`. The subset `{1, 5, 2}` is __ good as the digits 1, 5 and 2 appear only once. The score of this subset is `1 + 5 + 2 = 8`.
  * The subtree rooted at node 1 includes only node `{1}`. The subset `{5}` is __ good. The score of this subset is 5.
  * The subtree rooted at node 2 includes only node `{2}`. The subset `{2}` is __ good. The score of this subset is 2.
  * The `maxScore` array is `[8, 5, 2]`, and the sum of all values in `maxScore` is `8 + 5 + 2 = 15`. Thus, the answer is 15.



**Example 3:**

**Input:** vals = [34,1,2], par = [-1,0,1]

**Output:** 42

**Explanation:**

![](./images/lc_3575_maximum_good_subtree_score_img3.png)

  * The subtree rooted at node 0 includes nodes `{0, 1, 2}`. The subset `{34, 1, 2}` is __ good as the digits 3, 4, 1 and 2 appear only once. The score of this subset is `34 + 1 + 2 = 37`.
  * The subtree rooted at node 1 includes node `{1, 2}`. The subset `{1, 2}` is __ good as the digits 1 and 2 appear only once. The score of this subset is `1 + 2 = 3`.
  * The subtree rooted at node 2 includes only node `{2}`. The subset `{2}` is __ good. The score of this subset is 2.
  * The `maxScore` array is `[37, 3, 2]`, and the sum of all values in `maxScore` is `37 + 3 + 2 = 42`. Thus, the answer is 42.



**Example 4:**

**Input:** vals = [3,22,5], par = [-1,0,1]

**Output:** 18

**Explanation:**

  * The subtree rooted at node 0 includes nodes `{0, 1, 2}`. The subset `{3, 22, 5}` is __ not good, as digit 2 appears twice. Therefore, the subset `{3, 5}` is valid. The score of this subset is `3 + 5 = 8`.
  * The subtree rooted at node 1 includes nodes `{1, 2}`. The subset `{22, 5}` is __ not good, as digit 2 appears twice. Therefore, the subset `{5}` is valid. The score of this subset is 5.
  * The subtree rooted at node 2 includes `{2}`. The subset `{5}` is __ good. The score of this subset is 5.
  * The `maxScore` array is `[8, 5, 5]`, and the sum of all values in `maxScore` is `8 + 5 + 5 = 18`. Thus, the answer is 18.




**Constraints:**

  * `1 <= n == vals.length <= 500`
  * `1 <= vals[i] <= 10^9`
  * `par.length == n`
  * `par[0] == -1`
  * `0 <= par[i] < n` for `i` in `[1, n - 1]`
  * The input is generated such that the parent array `par` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: [JAVA] Bitmask + DP — [`Solution3575_MaximumGoodSubtreeScore_Approach1.java`](./Solution3575_MaximumGoodSubtreeScore_Approach1.java)

```java
import java.util.*;

public class Solution3575_MaximumGoodSubtreeScore_Approach1 {

    static int mod = 1_000_000_007 ;

    public int goodSubtreeSum(int[] vals, int[] par) {

        /*
            Complexity Analysis:
            --------------------
            Time Complexity:
                → Building the adjacency list: O(n).
                → DFS traversal over all nodes: O(n).
                → For each subtree, `calcMaxScore` is called.
                   - Each call runs in O(m * 2^10), where m = size of the subtree.
                   - Since digit space is only 10, the DP is bounded by 1024 states.
                → Overall: O(n * m * 2^10). In practice, efficient since mask space is small.

            Space Complexity:
                → Tree adjacency list: O(n).
                → Recursive DFS stack: O(n).
                → DP array in `calcMaxScore`: O(2^10) = O(1024).
                → Extra lists for collecting subtree nodes: O(n).
                → Overall: O(n).

            -------------------------------------------------------------------------
            Note:
            -----
            I always write my solutions in this narrative + editorial style because:
            1. It makes my reasoning explicit (tree building, subtree collection, digit masking).
            2. Helps me ensure I haven’t missed any base cases (e.g., duplicate digits).
            3. Turns the solution into a mini-editorial that can help others.
            4. Easier to revisit and extend (e.g., if digit-space increases beyond 0–9).
            
            If this helped, please consider giving it an upvote ❤️ 
            so others can benefit too!

            -------------------------------------------------------------------------
            Intuition:
            ----------
            We are given a rooted tree with values at each node.
            For each subtree:
                - Collect all node values inside it.
                - Select a subset of these values such that 
                  no two numbers share the same digit.
                - Compute the maximum possible sum for that subtree.

            The final answer = sum of maximum scores across all subtrees.

            -------------------------------------------------------------------------
            Approach:
            ---------
            1. Build an adjacency list from the `par[]` array.
            2. Run DFS from the root:
                → Collect all values in the current subtree.
                → Compute `calcMaxScore` on this list.
                → Add the result to the global answer.
            3. `calcMaxScore` uses DP + bitmasking:
                → Each mask (10 bits) represents which digits are used.
                → dp[mask] stores the maximum sum achievable with that digit set.
                → For each number:
                    - If its digit mask conflicts with the current mask → skip.
                    - Otherwise → update dp[newMask] = max(dp[newMask], dp[mask] + num).
                → Return the maximum dp value.
            4. Return the accumulated result modulo 1e9+7.

            -------------------------------------------------------------------------
        */

        int n = vals.length ;

        List<List<Integer>> tree = new ArrayList<>() ;
        for (int i = 0 ; i < n ; i ++) 
        {
            tree.add(new ArrayList<>()) ;
        }

        int root = -1 ;

        for (int u = 0 ; u < n ; u ++) 
        {
            int v = par[u] ;

            if (v == -1) 
            {
                root = u ;
                continue ;
            }

            tree.get(v).add(u) ;
        }

        int[] res = new int[1] ;

        dfs(root, tree, vals, res) ;

        return res[0] % mod ;
    }

    
    List<Integer> dfs(int root, List<List<Integer>> tree, int[] vals, int[] res) 
    {
        List<Integer> nums = new ArrayList<>() ;

        nums.add(vals[root]) ;

        for (int child : tree.get(root)) 
        {
            nums.addAll(dfs(child, tree, vals, res)) ;
        }

        res[0] = (res[0] + calcMaxScore(nums)) % mod ;

        return nums;
    }

    int calcMaxScore(List<Integer> nums) 
    {
        long[] dp = new long[1 << 10] ;

        for (int num : nums) 
        {
            int mask = digitMask(num) ;

            if (mask == -1) continue ;

            long[] newDp = dp.clone() ;

            for (int used = 0 ; used < (1 << 10) ; used ++) 
            {

                if ((used & mask) == 0) 
                {
                    int newMask = used | mask ;
                    newDp[newMask] = Math.max(newDp[newMask], (dp[used] + num) % mod) ;
                }
            }

            dp = newDp ;
        }

        long max = 0 ;

        for (long v : dp) 
        {
            max = Math.max(max, v % mod) ;
        }

        return (int)(max % mod) ;
    }

    int digitMask(int num) 
    {
        if (num == 0) return 1 << 0 ;

        int mask = 0 ;

        while (num > 0) 
        {
            int d = num % 10 ;
            if ((mask & (1 << d)) != 0) return -1 ; 
            mask |= (1 << d) ;
            num /= 10 ;
        }

        return mask ;
    }
}
```

### 💡 Approach 2: [Java/Javascript] dfs + dp + bitmask — [`Solution3575_MaximumGoodSubtreeScore_Approach2.java`](./Solution3575_MaximumGoodSubtreeScore_Approach2.java)

#### 📝 Explanation

[2360 ELO rating](https://zerotrac.github.io/leetcode_problem_rating/#/). Tough question. Also tough description. But also beautiful!

Consepts required to solve:
- DFS. Graphs
- Bitmask
- DP. Dynamic programming

**Intuition**

First of all I looked at constraints. Main thing is this `1 <= n == vals.length <= 500`. Amount of nodes is not big.

Also we care about used digits `[0, 9]`. When constraits are this low I usually start to think about bitmasks.

---

Let's first talks about bitmasking. We care that we use only unique digits in our `vals` array. We can represent our state as:

But since we use only digits `[0, 9]` it can also be represented as integer array of length `2 ^ 10`. 1 bit for every digit. Digits can be represented as as powers of 2.

I would also define a function to transform a number to bitmask like so. If number contains duplicate digit we return `-1`:

---

Let's think for a little bit. How we can get `maxScore` for individual node. At first I thought that it would be $$n ^ 2$$. Because we have to inspect every possible path.

But we can use `dp` to store our state as `Map<digits used, max score of path>`. Since we use bitmask we can simplify that to int array of length 1024.

Let's define our `dfs`. To prevent revisiting same nodes we just return our array of masks to our parent nodes and *merge* results

---

That's it. All that remains is to get our max score for every node. We can simply do that when we merge `currMask` with `nextMask` and update max value for `curr` node.

**Complexity**

- Time complexity: $$O(n * 1024 ^ 2)$$

Bitmask for every node in graph + `maxScore` array of length `n`.
- Space complexity is something around: $$O(n * 1024)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-good-subtree-score/solutions/7467510/)_

```java
import java.util.*;

public class Solution3575_MaximumGoodSubtreeScore_Approach2 {
    public int toMask(int num) {
        int res = 0;
    
        while (num > 0) {
            int rem = num % 10;
            int m = 1 << rem;
    
            if ((m & res) > 0) return -1;
    
            res ^= m;
            num /= 10;
        }
    
        return res;
    }
}
```

### 💡 Approach 3: Explained line by line like to a kid || 12ms only , top 1% beats 98.39 || Java Solution — [`Solution3575_MaximumGoodSubtreeScore_Approach3.java`](./Solution3575_MaximumGoodSubtreeScore_Approach3.java)

#### 📝 Explanation

-----
**Problem Explanation**

You are given a tree with n nodes (n ≤ 500), rooted at node 0, where each node i has a value vals[i] (1 ≤ vals[i] ≤ 10^9) and parent par[i]. The tree is undirected but rooted, with par = -1.

For each node u, you need to find maxScore[u]: the maximum sum of values from any subset of nodes in the subtree rooted at u (including u and all descendants) such that the subset is "good". A subset is good if, across the decimal representations of all selected values, each digit (0-9) appears at most once. Note:
- A node's value may use multiple digits (e.g., 34 uses 3 and 4).
- If a single value has duplicate digits (e.g., 22 has two 2's), it cannot be included in any good subset, as it violates the rule even alone.
- The empty subset is always good (sum 0), but we aim for the maximum sum.
- Digits are considered across the entire subset's values, so overlapping digits between nodes make them incompatible.

The final answer is the sum of all maxScore[u] for u from 0 to n-1, modulo 10^9 + 7.

**Key Insight**: This is a tree knapsack problem where nodes are "items" with values and digit "costs" (bitmasks of used digits). We select a subset per subtree with no overlapping digits to maximize the sum. Since n=500 and digits=10 (2^10=1024 states), bitmask DP is feasible, but we need tree-specific optimizations for efficiency.

**Examples Recap**:
- In Example 4 (vals=, par=[-1,0,1]): Node 1 (22) uses digit 2 twice, so it cannot be included. For root 0, max is 3+5=8 (nodes 0 and 2).

**Approach**

We use bottom-up tree DP with bitmasks to track digits. For each subtree rooted at u:

- Compute a DP array where **dp[mask]** = maximum sum of a good subset using only digits that are a subset of the bits in mask (mask is a bitmask where bit j set means digit j is allowed).
- The maxScore[u] is dp (1023 = 2^10 - 1, allowing all digits 0-9), as it covers the maximum over all possible digit subsets.

**Why this DP definition?**
- It allows efficient updates: when adding a node with digit mask `state`, we update dp[m] for all m that can accommodate state (i.e., supersets of state) by adding the node's value to compatible prior sums.
- Merging subtrees becomes combining their DP arrays implicitly.

**Handling Nodes**:
- Compute `state = getMask(vals[u])`: Bitmask of unique digits in vals[u]. If any digit repeats, return -1 (node cannot be included).
- To add a node to DP: For all prior combinations using digits disjoint from state, add vals[u] and shift to the new mask.

**Tree Traversal and Merging**:
- Use DFS to build the tree adjacency list.
- Compute subtree sizes (`count[u]`) during DFS.
- For efficiency, use **small-to-large merging**: Build on the DP of the heaviest child (largest subtree size), add the current node u, then incorporate lighter children by adding their nodes individually (traversing the light subtrees).
- This avoids expensive DP merges for large subtrees.

**Why small-to-large?**
- Naive merging of DP arrays (e.g., convolution-like for disjoint masks) would be O(3^10) per merge (~59k operations), leading to O(n * 3^10) in worst-case bushy trees (too slow for n=500).
- Small-to-large ensures logarithmic merges, with cost O(n log n * 2^10).

**Detailed Solution Steps**

1. **Build the Tree**:
   - Create adjacency list `graph` from par[] (edges from parents to children).
   - `n = par.length`.

2. **DFS Function**:
   - Takes current node u, returns the DP array for u's subtree.
   - Also updates `res[u]` (maxScore[u]) and `count[u]` (subtree size).
   - Steps inside DFS(u):
     - Increment `count[u]` (include self).
     - Recurse on all children v, collect their DP arrays, update counts, and track the heaviest child (max size, its DP, and index).
     - If no children, initialize `dp = new long` (all 0).
     - Otherwise, set `dp` to the heaviest child's DP (reuses computation for the large part).
     - **Add current node u**: If `state = getMask(vals[u]) >= 0`, update `dp`:
       - `init = 1023 - state` (masks disjoint from state).
       - Enumerate submasks i of init (using `i = (i-1) & init` for efficiency and in-place safety).
       - For each i, `dp[i | state] = max(dp[i | state], dp[i] + vals[u])`.
       - Separately, `dp[state] = max(dp[state], vals[u])` (handles i=0 case).
       - This effectively sets `dp[m] = max(dp[m], prior_sum + vals[u])` for all m superset of state, where prior_sum uses digits <= (m & ~state).
     - **Add light children**: For each child v != heaviest, call `update(v, dp)` to incorporate v's subtree node-by-node.
     - Set `res[u] = dp`.
     - Return dp.

3. **Update Function** (for light subtrees):
   - Traverses the subtree rooted at u, adding each node to the passed `dp`.
   - Compute `state = getMask(vals[u])`.
   - If state >= 0, perform the same submask update as above to add vals[u].
   - Recurse on all children v of u: `update(v, dp)`.
   - Note: This re-processes nodes in light subtrees, but only O(log n) times per node due to small-to-large.

4. **getMask Function**:
   - Extracts digits from x (vals[u]).
   - Builds mask by setting bits for each digit (x % 10).
   - If any digit repeats (bit already set), return -1.
   - Handles positive integers; skips if x=0 (but vals >=1).

5. **Final Answer**:
   - Call DFS from root 0, populate `result[]`.
   - Sum all `result[i]`, take modulo 10^9+7.

**Correctness**:
- DP updates ensure only disjoint digit sets are combined (via submask checks).
- Empty subset (sum 0) is implicitly included.
- Nodes with state=-1 are skipped, correctly excluding them.
- Small-to-large ensures we reuse heavy computations without redundant merges.

**Optimizations**

- **Bitmask DP**: Limits states to 1024 (2^10), as only 10 digits exist. This is crucial for feasibility.
- **Submask Enumeration**: Updates in O(2^10) per node add (enumerates ~1024 submasks), done in-place safely with the reverse order `(i-1) & init` to avoid overwriting.
- **Small-to-Large Merging**: By reusing the heavy child's DP and adding light subtrees node-by-node, we achieve O(log n) re-processing per node. Without this, time could degrade to O(n^2 * 2^10) in stars (bushy trees).
  - Heuristic: Heaviest child by subtree size (`count[v]`) ensures the "small" side is minimized.
- **Discarding Light DPs**: We compute but discard light children's DPs, re-adding their nodes directly—this is cheaper for small sizes.
- **Modulo Handling**: Applied only at the end on the sum, as individual sums fit in long (n*10^9 < 2^63).
- **No Extra Data Structures**: DP arrays are created per DFS call, but recursion depth is O(n) worst-case (chain), fine for n=500.

**Time and Space Complexity**

- **Time**: O(n log n * 2^10) ≈ 500 * 9 * 1024 ≈ 4.6M operations (fast). The log n comes from small-to-large re-adds; each update costs O(2^10).
- **Space**: O(n) for graph, result, count + O(1024 * d) for recursion stack (d = tree depth ≤ n), plus temporary DPs. Total ~O(n + 1024 n) worst-case, but practical for n=500.

_Explanation source: [original post](https://leetcode.com/problems/maximum-good-subtree-score/solutions/7107492/)_

```java
import java.util.*;

public class Solution3575_MaximumGoodSubtreeScore_Approach3 {
    static int mod = (int)1e9 + 7;
    public int goodSubtreeSum(int[] vals, int[] par) {

        int n = par.length;
        List<Integer>[] graph = new ArrayList[n];
        Arrays.setAll(graph, i -> new ArrayList<>());
        for (int i = 1; i < n; i++) 
            graph[par[i]].add(i);

        long[] result = new long[n];
        dfs(vals, graph, 0, result, new int[n]);
        
        long ans = 0;
        for (long x : result) 
            ans += x;
            
        
        return (int) (ans % mod);
    }

    private long[] dfs(int[] vals, List<Integer>[] graph, int u, long[] res, int[] count) {
        count[u]++;
        long[] dp = null;
        int max = 0;
        int maxI = -1;
        for (int v : graph[u]) {
            long[] j = dfs(vals, graph, v, res, count);
            count[u] += count[v];
            if (count[v] > max) {
                max = count[v];
                dp = j;
                maxI = v;
            }
        }
        if (null == dp) 
            dp = new long[1024];

        int state = getMask(vals[u]);
        if (state >= 0) {
            int init = dp.length - 1 - state;
            for (int i = init; i > 0; i = (i - 1) & init) 
                dp[i | state] = Math.max(dp[i | state], dp[i] + vals[u]);
            
            dp[state] = Math.max(dp[state], vals[u]);
        }

        for (int v : graph[u]) {
            if (v != maxI) 
                update(vals, graph, v, dp);
        }

        res[u] = dp[dp.length - 1];
        return dp;
    }

    private int getMask(int x) {
        int mask = 0;
        for (int i = x; i > 0; i /= 10) {
            int j = i % 10;
            if ((mask & (1 << j)) != 0) 
                return -1;
            
            mask |= 1 << j;
        }
        return mask;
    }

    private void update(int[] vals, List<Integer>[] graph, int u, long[] dp) {
        int state = getMask(vals[u]);
        if (state >= 0) {
            int init = dp.length - 1 - state;
            for (int i = init; i > 0; i = (i - 1) & init) 
                dp[i | state] = Math.max(dp[i | state], dp[i] + vals[u]);
            
            dp[state] = Math.max(dp[state], vals[u]);
        }

        for (int v : graph[u]) 
            update(vals, graph, v, dp);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3575_MaximumGoodSubtreeScore_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3575_maximum_good_subtree_score/java/Solution3575_MaximumGoodSubtreeScore_Approach1Test.java)
- [`Solution3575_MaximumGoodSubtreeScore_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3575_maximum_good_subtree_score/java/Solution3575_MaximumGoodSubtreeScore_Approach2Test.java)
- [`Solution3575_MaximumGoodSubtreeScore_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3575_maximum_good_subtree_score/java/Solution3575_MaximumGoodSubtreeScore_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
