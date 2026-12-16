<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2003 — Smallest Missing Genetic Value in Each Subtree

### *Trees & Tries · Array, Dynamic Programming, Tree, Depth-First Search, Union-Find*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2003** | 🔴 Hard | Array, Dynamic Programming, Tree, Depth-First Search, Union-Find | [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1.java`](./Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1.java) · [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2.java`](./Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2.java) | [Open Problem](https://leetcode.com/problems/smallest-missing-genetic-value-in-each-subtree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a **family tree** rooted at `0` consisting of `n` nodes numbered `0` to `n - 1`. You are given a **0-indexed** integer array `parents`, where `parents[i]` is the parent for node `i`. Since node `0` is the **root** , `parents[0] == -1`.

There are `10^5` genetic values, each represented by an integer in the **inclusive** range `[1, 10^5]`. You are given a **0-indexed** integer array `nums`, where `nums[i]` is a **distinct** genetic value for node `i`.

Return _an array_`ans` _of length_`n` _where_`ans[i]`_is_ _the**smallest** genetic value that is **missing** from the subtree rooted at node_ `i`.

The **subtree** rooted at a node `x` contains node `x` and all of its **descendant** nodes.

**Example 1:**

![](./images/lc_2003_smallest_missing_genetic_value_in_each_subtree_img1.png)
    
    
    **Input:** parents = [-1,0,0,2], nums = [1,2,3,4]
    **Output:** [5,1,1,1]
    **Explanation:** The answer for each subtree is calculated as follows:
    - 0: The subtree contains nodes [0,1,2,3] with values [1,2,3,4]. 5 is the smallest missing value.
    - 1: The subtree contains only node 1 with value 2. 1 is the smallest missing value.
    - 2: The subtree contains nodes [2,3] with values [3,4]. 1 is the smallest missing value.
    - 3: The subtree contains only node 3 with value 4. 1 is the smallest missing value.
    

**Example 2:**

![](./images/lc_2003_smallest_missing_genetic_value_in_each_subtree_img2.png)
    
    
    **Input:** parents = [-1,0,1,0,3,3], nums = [5,4,6,2,1,3]
    **Output:** [7,1,1,4,2,1]
    **Explanation:** The answer for each subtree is calculated as follows:
    - 0: The subtree contains nodes [0,1,2,3,4,5] with values [5,4,6,2,1,3]. 7 is the smallest missing value.
    - 1: The subtree contains nodes [1,2] with values [4,6]. 1 is the smallest missing value.
    - 2: The subtree contains only node 2 with value 6. 1 is the smallest missing value.
    - 3: The subtree contains nodes [3,4,5] with values [2,1,3]. 4 is the smallest missing value.
    - 4: The subtree contains only node 4 with value 1. 2 is the smallest missing value.
    - 5: The subtree contains only node 5 with value 3. 1 is the smallest missing value.
    

**Example 3:**
    
    
    **Input:** parents = [-1,2,3,0,2,4,1], nums = [2,3,4,5,6,7,8]
    **Output:** [1,1,1,1,1,1,1]
    **Explanation:** The value 1 is missing from all the subtrees.
    

**Constraints:**

  * `n == parents.length == nums.length`
  * `2 <= n <= 10^5`
  * `0 <= parents[i] <= n - 1` for `i != 0`
  * `parents[0] == -1`
  * `parents` represents a valid tree.
  * `1 <= nums[i] <= 10^5`
  * Each `nums[i]` is distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: O(n) | DFS | Tree Traversal — [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1.java`](./Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The first observation is that if a node's subtree does not contain the value 1, its answer will always be 1, because 1 is the smallest positive integer.

Therefore, we do not need to calculate the answer for every node independently. We only need to focus on the node whose value is 1 and its ancestors, because only their subtrees can contain 1.

Now, how do we calculate the answer for these nodes efficiently?

We start from the node containing 1 and traverse upwards towards the root. For each node, we need to determine which values are present in its subtree and find the smallest positive integer that is missing.

The key observation is that as we move from a node to its parent, the parent's subtree contains everything in the child's subtree, plus additional nodes. So, instead of starting from scratch for every ancestor, we can maintain a shared array that records which values have already appeared.

We first process the subtree of the node containing 1. Then, as we move to each ancestor, we explore only the newly included parts of its subtree, avoiding the child subtree that we have already processed. This allows us to keep accumulating the values present without repeating the same work.

We also maintain a variable representing the current smallest missing value. Since moving upwards only adds more values to the set, the smallest missing value can never decrease. We can therefore continue from our previous position instead of checking all values from 1 every time.

Finally, we assign 1 to all nodes whose answers have not been calculated, since their subtrees do not contain 1.

**Approach**

<!-- Describe your approach to solving the problem. -->
Build an undirected adjacency list representing the tree.

Find the node whose value is 1. If no such node exists, return an array filled with 1.

Starting from that node, perform DFS to mark all values present in its subtree.

Find the smallest positive integer that has not been marked and store it as the current missing value.

Move upwards from the node containing 1 towards the root. At each ancestor:
- Explore the newly included part of its subtree while excluding the child subtree already processed.
- Mark all newly encountered values in the shared presence array.
- Advance the current missing value until it points to a value that is absent.
- Store that value as the answer for the current ancestor.

Assign 1 to all nodes whose answers remain uninitialized and return the result.

**Complexity**

1. Time Complexity: \(O(n + M)\), where \(n\) is the number of nodes and \(M\) is the maximum possible value tracked in the presence array. Each node is processed at most once by the DFS traversals, and the missing-value pointer only moves forward. With values bounded by \(10^5\), this is effectively \(O(n)\) for the given constraints.

1. Space Complexity: \(O(n + M)\), for the adjacency list, recursion stack, presence array, and result array. With \(M = 10^5\), this is \(O(n)\) under the given constraints.

_Explanation source: [original post](https://leetcode.com/problems/smallest-missing-genetic-value-in-each-subtree/solutions/8582827/)_

```java
import java.util.*;

public class Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1 {
    List<List<Integer>> adj;
    int vals[];
    int nums[];
    public void helper(int node, int par , int restrict){
        //base
        vals[nums[node]] = 1;
        for(int neigh : adj.get(node)){
            if(neigh == par) continue;
            if(neigh == restrict) continue;

            helper(neigh, node , -1);
        }
    }
    public int[] smallestMissingValueSubtree(int[] parents, int[] nums) {
        //the nodes not having 1 in there subtree will have 1 as the asnwer for them
        //and the node having 1 as value...for that node i need to find the smallest value which is not present.....and the sibling, child, uncles will have 1 as the answer..only the ancestor of this node will have some other answers....so i need to calculate the answer for that node nad then traverse from that node to the root node  
        vals = new int[(int)1e5+1];
        this.nums = nums;
        int n = nums.length;
        adj = new ArrayList<>();
        for(int i= 0;i < n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 1; i < n;i++){
            adj.get(i).add(parents[i]);
            adj.get(parents[i]).add(i);
        }

        //if there is no 1 in the tree then sab ke liye answer 1 hoga
        int node = -1;
        for(int i = 0; i < n;i++){
            if(nums[i] == 1){
                node = i;
                break;
            } 
        }
        int res[] = new int[n];
        if(node == -1){
            Arrays.fill(res , 1);
            return res;
        }

        helper(node , parents[node] , -1);
        int yo = 0;
        for(int i = 1; i < vals.length;i++){
            if(vals[i] == 0) {
                res[node] = i;
                yo = i; //tells us the progress of current values present
                break;
            }
        }
        int child = node;
        node = parents[node];
        while(node != -1){
            helper(node , parents[node] , child);

            while(yo <= (int)1e5 && vals[yo] == 1){
                yo++;
            }

            res[node] = yo;

            child = node;
            node = parents[node];
        }
        for(int i = 0; i < res.length; i++){
            if(res[i] == 0) res[i] = 1;
        }

        return res;
    }
}
```

### 💡 Approach 2: clean&simple Solution — [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2.java`](./Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/smallest-missing-genetic-value-in-each-subtree/solutions/8468124/)_

```java
import java.util.*;

public class Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2 {
    public void func(int c, int node, List<List<Integer>> adj, HashSet<Integer> set, int[] vis, int[] ans, int[] nums) {
        for(int adjNode: adj.get(node)) {
            if(vis[adjNode] == 0) {
                vis[adjNode] = 1;
                ans[adjNode] = 1;
                set.add(nums[adjNode]);
                func(c, adjNode, adj, set, vis, ans, nums);
                if(c == 0) vis[adjNode] = 0;
            }
        }
        
    }
    public int[] smallestMissingValueSubtree(int[] parents, int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++) adj.add(new ArrayList<>());
        for(int i=0; i<n; i++) {
            if(parents[i] == -1) continue;
            adj.get(parents[i]).add(i);
        }

        int[] vis = new int[n];
        HashSet<Integer> set = new HashSet<>();
        int node = 1;
        for(int i=0; i<n; i++) {
            if(nums[i] == 1) {
                node = i; break;
            }
        }
        func(1, node, adj, set, vis, ans, nums);
        int missing = 1;
        while(node != -1) {
            set.add(nums[node]);
            for(int adjNode: adj.get(node)) {
                if(vis[adjNode] == 0) {
                     func(0, adjNode, adj, set, vis, ans, nums);
                }
                set.add(nums[adjNode]);
            }
            while(set.contains(missing)) {
                missing++;
            }
            ans[node] = missing;
            vis[node] = 1;
            node = parents[node];
        }

       for(int i=0; i<n; i++) {
        if(vis[i] == 0) ans[i] = 1;
       }

       return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2003_smallest_missing_genetic_value_in_each_subtree/java/Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1Test.java)
- [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2003_smallest_missing_genetic_value_in_each_subtree/java/Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
