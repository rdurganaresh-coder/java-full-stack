<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2440 — Create Components With Same Value

### *Trees & Tries · Array, Math, Tree, Depth-First Search, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2440** | 🔴 Hard | Array, Math, Tree, Depth-First Search, Enumeration | [`Solution2440_CreateComponentsWithSameValue_Approach1.java`](./Solution2440_CreateComponentsWithSameValue_Approach1.java) · [`Solution2440_CreateComponentsWithSameValue_Approach2.java`](./Solution2440_CreateComponentsWithSameValue_Approach2.java) · [`Solution2440_CreateComponentsWithSameValue_Approach3.java`](./Solution2440_CreateComponentsWithSameValue_Approach3.java) | [Open Problem](https://leetcode.com/problems/create-components-with-same-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from `0` to `n - 1`.

You are given a **0-indexed** integer array `nums` of length `n` where `nums[i]` represents the value of the `i^th` node. You are also given a 2D integer array `edges` of length `n - 1` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

You are allowed to **delete** some edges, splitting the tree into multiple connected components. Let the **value** of a component be the sum of **all** `nums[i]` for which node `i` is in the component.

Return _the**maximum** number of edges you can delete, such that every connected component in the tree has the same value._

**Example 1:**

![](./images/lc_2440_create_components_with_same_value_img1.png)
    
    
    **Input:** nums = [6,2,2,2,6], edges = [[0,1],[1,2],[1,3],[3,4]] 
    **Output:** 2 
    **Explanation:** The above figure shows how we can delete the edges [0,1] and [3,4]. The created components are nodes [0], [1,2,3] and [4]. The sum of the values in each component equals 6. It can be proven that no better deletion exists, so the answer is 2.
    

**Example 2:**
    
    
    **Input:** nums = [2], edges = []
    **Output:** 0
    **Explanation:** There are no edges to be deleted.
    

**Constraints:**

  * `1 <= n <= 2 * 10^4`
  * `nums.length == n`
  * `1 <= nums[i] <= 50`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= edges[i][0], edges[i][1] <= n - 1`
  * `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: In Depth Explanation || Factorization || Brute Force — [`Solution2440_CreateComponentsWithSameValue_Approach1.java`](./Solution2440_CreateComponentsWithSameValue_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
It is given in the question that we have an undirected tree from which we want to deleted edges such that the components created after deletion have the same sum.

Now, the property of undirected tree is such that there is only 1 unique path to reach each node from our chosen root since each node has only 1 parent except our
root node(No Parent).

So, when we delete an edge from the undirected tree, it is deleting an edge between a parent and it's child. This result's in 2 components:- The original Tree that the parent was part of, and the newly created Subtree with the child as root.

So, **whenever we delete an edge 1 new component is created** apart from the already present original tree.

The question asks us to find the maximum number of edges that can be deleted which is basically the maximum number of components that can be created having same sum.

So, how do we find the maximum number of components?

Well, we know that each component has the same sum. So, we can derive :-

**(Total Sum of Tree) / (Number of Components) = Sum of each Component**

We also know that the Sum of Each component must be an integer as well and Total Sum of Tree should be divisible by by the Number of Components that is :-

**(Total Sum Of Tree) % (Number Of Components) == 0**

**So, all the possible (Number Of Components) are nothing but all the factors of (Total Sum Of Tree)**

To Find the (Total Sum Of Tree), we sum up all the values in nums array that is given as input.

**We then create an array of factors that contains all the factors of the (Total Sum Of Tree).**

We iterate this array of factors and **try each factor as possible (Number Of Components)** . We know the sum of each component from the first formula.

Now, we will **perform dfs** and each node will return the sum of itself and all the nodes reachable from it (**dfs returns sum of subtree with the node as root**). If the s**um returned from node is equal to the component sum expected, we will increase the count of components created** and the parent of that node will **not add the child sum to it's sum**, else it will add.

**If the count of connected components is equal to the factor we are trying for, it is a possible ans and we will store the max of all such possible answers and return it.**

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    To Find Factors it takes root O(√N), to Do DFS i takes O(N),
So when we iterate for all possible factors of total sum, the max sum possible is (50) * (2 * 10^4) which is 10^6. the find factors for 10^6 it taks √(10^6), which is 10^3.

So we try 10^3 factors and for each try we perform dfs (worst case 2 * 10^4).

So the time complexity is (10^ 3) * (2 * 10^4) = 2 * 10^7, this is acceptable solution.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ --> O(N),
Since we create adjacency list.

_Explanation source: [original post](https://leetcode.com/problems/create-components-with-same-value/solutions/7073956/)_

```java
import java.util.*;

public class Solution2440_CreateComponentsWithSameValue_Approach1 {

    public void get_factors(ArrayList<Integer> factors, int sum) {

        for (int i = 1; i * i <= sum; ++i) {

            if (sum % i == 0) {

                factors.add(i);
                factors.add(sum / i);
            }
        }
    }

    public int dfs(ArrayList<ArrayList<Integer>> adj, int[] nums, int csum, int[] count, int i, int parent) {

        int sum = nums[i];

        for (int j : adj.get(i)) {

            if (j != parent) {

                int x = dfs(adj, nums, csum, count, j, i);

                if (x == csum) 
                    count[0]++;
                else
                    sum += x;
            }
        }

        return sum;
    }

    public int componentValue(int[] nums, int[][] edges) {
        
        int sum = 0;
        int ans = 0;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<Integer> factors = new ArrayList<>();

        for (int i : nums) {

            sum += i;
            adj.add(new ArrayList<>());
        }
        
        for (int[] i : edges) {

            adj.get(i[0]).add(i[1]);
            adj.get(i[1]).add(i[0]);
        }
        
        get_factors(factors, sum);

        for (int i : factors) {

            int[] count = new int[1];

            if (dfs(adj, nums, sum / i, count, 0, -1) == (sum / i))
                count[0]++;
            
            if (count[0] == i)
                ans = Math.max(i - 1, ans);
        }
       
        return ans;
    }
}
```

### 💡 Approach 2: Easy Solution || Beginner understandable solution  — [`Solution2440_CreateComponentsWithSameValue_Approach2.java`](./Solution2440_CreateComponentsWithSameValue_Approach2.java)

#### 📝 Explanation

**Intuition**

We want to divide the tree into the maximum number of connected components such that each component has the **same sum**.
If the total sum of the array is `S`, and we want `k` components, each must have sum `S / k`.

We try all possible values of `k` (from `n` down to `1`) and check if the tree can be partitioned accordingly.
A DFS is used to compute subtree sums:
- If a subtree sum equals the target, it becomes a new component.
- If it exceeds the target, the partition is invalid.

The goal is to find the **maximum number of components**, meaning maximum `k`.

---

**Approach**

1. Build an adjacency list for the tree.
2. Compute total sum `S`.
3. For each `k` from `n` to `1`:
   - Skip if `S % k != 0` (invalid split).
   - Run DFS with target `S / k`.
   - If DFS returns `0` (successful split), return `k - 1`
     (because the answer is number of edges removed = components - 1)
4. If nothing works, return 0.

**DFS Logic:**
- If a node’s subtree sum equals the target → return 0 (component completed).
- If sum exceeds target → invalid.
- Otherwise return partial sum upward.

---

**Complexity**

- **Time Complexity:** `O(n²)` in worst case (trying all `k` values with DFS each time)
- **Space Complexity:** `O(n)` for graph + recursion stack

---

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
…        if(sum == target) return 0;
        return sum;
    }
}
```{
        // Leaf node
        if (graph[node].size() == 1 && graph[node].get(0) == parent) {
            if (nums[node] > target) return -1;
            if (nums[node] == target) return 0;
            return nums[node];
        }

        int sum = nums[node];

        for (int nei : graph[node]) {
            if (nei == parent) continue;

            int val = helper(graph, nei, node, target);
            if (val == -1) return -1;

            sum += val;
        }

        if (sum > target) return -1;
        if (sum == target) return 0;
        return sum;
    }
}

_Explanation source: [original post](https://leetcode.com/problems/create-components-with-same-value/solutions/7399823/)_

```java
import java.util.*;

public class Solution2440_CreateComponentsWithSameValue_Approach2 {
    int[] nums;

    public int componentValue(int[] nums, int[][] edges) {
        int n = nums.length;
        this.nums = nums;

        // Build graph
        List<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] e : edges) {
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }

        // Compute total sum
        int sum = 0;
        for (int v : nums) sum += v;

        // Try maximum possible components (k = n → 1)
        for (int k = n; k > 0; k--) {
            if (sum % k != 0) continue;

            int target = sum / k;
            int ans = helper(graph, 0, -1, target);

            // Successful split
            if (ans == 0) return k - 1;
        }# Intuition
<!-- Describe your first thoughts on how to solve this problem. -->

# Approach
<!-- Describe your approach to solving the problem. -->

# Complexity
- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
…        if(sum == target) return 0;
        return sum;
    }
}
```

### 💡 Approach 3: Java | Simple | DFS — [`Solution2440_CreateComponentsWithSameValue_Approach3.java`](./Solution2440_CreateComponentsWithSameValue_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/create-components-with-same-value/solutions/8525477/)_

```java
import java.util.*;

public class Solution2440_CreateComponentsWithSameValue_Approach3 {
    public int componentValue(int[] nums, int[][] edges) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
            adj.add(new ArrayList<>());
        for(int edge[]:edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        
        int total=0;
        for(Integer it:nums)
            total+=it;
        for(int k=nums.length;k>=1;k--){
            if(total%k!=0)
                continue;
            int target=total/k;
            int visited[]=new int[nums.length];
            if(dfs(adj,0,visited,nums,target)==0){
                //max k components can be created by removing k-1 edges;
                return k-1;
            }
        }
        return 0;
    }
    public int dfs(List<List<Integer>> adj,int V,int visited[],int nums[],int target){
        int sum=nums[V];
        visited[V]=1;
        for(Integer it:adj.get(V)){
            if(visited[it]==0){
                int val=dfs(adj,it,visited,nums,target);
                if(val==-1)
                    return val;//Not possible as one compoennts value is greater that target;
                    //Sum will be case node 2
                sum+=val;
            }
        }
        if(sum==target)
            return 0;//Created a new component;//Case node 4
        else if(sum<target)
            return sum;//node 3 with value 2, it will be used by parent
        else
            return -1; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2440_CreateComponentsWithSameValue_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2440_create_components_with_same_value/java/Solution2440_CreateComponentsWithSameValue_Approach1Test.java)
- [`Solution2440_CreateComponentsWithSameValue_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2440_create_components_with_same_value/java/Solution2440_CreateComponentsWithSameValue_Approach2Test.java)
- [`Solution2440_CreateComponentsWithSameValue_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2440_create_components_with_same_value/java/Solution2440_CreateComponentsWithSameValue_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
