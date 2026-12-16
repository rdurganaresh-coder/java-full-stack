<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #863 — All Nodes Distance K in Binary Tree

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#863** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0863_AllNodesDistanceKInBinaryTree_Approach1.java`](./Solution0863_AllNodesDistanceKInBinaryTree_Approach1.java) · [`Solution0863_AllNodesDistanceKInBinaryTree_Approach2.java`](./Solution0863_AllNodesDistanceKInBinaryTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, the value of a target node `target`, and an integer `k`, return _an array of the values of all nodes that have a distance_`k` _from the target node._

You can return the answer in **any order**.

**Example 1:**

![](./images/lc_0863_all_nodes_distance_k_in_binary_tree_img1.png)
    
    
    **Input:** root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
    **Output:** [7,4,1]
    Explanation: The nodes that are a distance 2 from the target node (with value 5) have values 7, 4, and 1.
    

**Example 2:**
    
    
    **Input:** root = [1], target = 1, k = 3
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 500]`.
  * `0 <= Node.val <= 500`
  * All the values `Node.val` are **unique**.
  * `target` is the value of one of the nodes in the tree.
  * `0 <= k <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Most easy and intuitive solution | Beats 97.37% ✨ — [`Solution0863_AllNodesDistanceKInBinaryTree_Approach1.java`](./Solution0863_AllNodesDistanceKInBinaryTree_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to find all the nodes in a binary tree that are at a distance `k` from a **target node**. The challenge here is that the tree only allows moving to child nodes (left and right), but we also need to move **upward** to the parent node.

---

**Approach**

**Step 1: Build Parent Map**

- To move **upward** in the tree, we first record each node's **parent** in a `HashMap`.
- This is done using a helper function `buildmap(TreeNode node)`, which recursively maps each child node to its parent.

For example, in this tree:

The `parentmap` will look like:

---

**Step 2: DFS from the Target Node**

- Start from the **target node** and perform a Depth First Search (DFS).
- Keep track of the current **distance** as you move:
   - **Move to the left child**.
   - **Move to the right child**.
   - **Move to the parent node** (using the `parentmap`).
- Use a **HashSet** (`visited`) to ensure that each node is only processed once and to avoid cycles.

**Step 3: Collect Nodes at Distance `k`**

- If the current `distance` equals `k`, add the node’s value to the result list.

---

**Complexity**

**Time Complexity**

- **O(N)**, where `N` is the total number of nodes in the tree.
   - Building the parent map requires visiting all nodes once.
   - The DFS to find nodes at distance `k` also visits each node once.

**Space Complexity**

- **O(N)** for the `parentmap` and `visited` set.
- The recursion stack may take up to **O(H)** space, where `H` is the height of the tree.

---
**Complete code**

**Code Walkthrough**

Here’s a breakdown of the code:

1. **Parent Map Creation**:

   - This records the parent of every node.

2. **DFS from Target**:

3. **Driver Method**:

---

**How It Works ?**

For this tree:

If the **target = 5** and **k = 2**:
1. Build parent map.
2. Start DFS from node `5`.
3. At `distance = 2`, collect nodes `7`, `4`, and `3`.

**Output**: `[7, 4, 3]`.

---

**Why Use `visited`?**

Without `visited`, the DFS might revisit nodes (e.g., parent → child → parent), causing an infinite loop.

Thank You !!

_Explanation source: [original post](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/solutions/6156145/)_

```java
import java.util.*;

public class Solution0863_AllNodesDistanceKInBinaryTree_Approach1 {
    List<Integer> result = new ArrayList<>();
    Map<TreeNode,TreeNode> parentmap = new HashMap<>();
    Set<TreeNode> visited = new HashSet<>();

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        buildmap(root);
        FindTarget(target,0,k);
        return result;
    }

    public void buildmap(TreeNode node){
        if(node.left != null){
            parentmap.put(node.left,node);
            buildmap(node.left);
        }
        if(node.right != null){
            parentmap.put(node.right,node);
            buildmap(node.right);
        }
    }

    public void FindTarget(TreeNode node ,int distance , int k){

       if(node == null || visited.contains(node)){
        return;
       }
       visited.add(node);
       
        if(distance == k){
            result.add(node.val);
            return ;
        }
        if(node.left != null){
            FindTarget(node.left,distance+1,k);
        }
        if(node.right != null){
            FindTarget(node.right,distance+1,k);
        }
        if(parentmap.get(node) != null){
            FindTarget(parentmap.get(node),distance+1,k);
        }
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0863_AllNodesDistanceKInBinaryTree_Approach2.java`](./Solution0863_AllNodesDistanceKInBinaryTree_Approach2.java)

```java
import java.util.*;

//Just store the value for parent values of the nodes in a map and just do bfs as we do in graph.

public class Solution0863_AllNodesDistanceKInBinaryTree_Approach2 {

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        HashMap<TreeNode, TreeNode> map = new HashMap<>();
        //First bfs to make a mapping to the parent nodes
        Queue<TreeNode> q1 = new LinkedList<>();
        q1.offer(root);
        while (!q1.isEmpty()) {
            int size = q1.size();
            for (int i = 0; i < size; i++) {
                TreeNode cur = q1.poll();
                if (cur.left != null) {
                    q1.offer(cur.left);
                    map.put(cur.left, cur);
                }
                if (cur.right != null) {
                    q1.offer(cur.right);
                    map.put(cur.right, cur);
                }
            }
        }
        //Now do the bfs
        //Same as we do in graphs with a visited set
        Queue<TreeNode> q2 = new LinkedList<>();
        HashSet<TreeNode> vis = new HashSet<>();
        List<Integer> ans = new ArrayList<>();
        int dis = 0;
        q2.offer(target);
        while (!q2.isEmpty()) {
            int size = q2.size();
            for (int i = 0; i < size; i++) {
                TreeNode cur = q2.poll();
                if (!vis.contains(cur)) {
                    if (cur.left != null) q2.offer(cur.left);
                    if (cur.right != null) q2.offer(cur.right);
                    if (map.get(cur) != null) q2.offer(map.get(cur));
                    if (dis == k) {
                        ans.add(cur.val);
                    }
                }
                vis.add(cur);
            }
            dis++;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0863_AllNodesDistanceKInBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0863_all_nodes_distance_k_in_binary_tree/java/Solution0863_AllNodesDistanceKInBinaryTree_Approach1Test.java)
- [`Solution0863_AllNodesDistanceKInBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0863_all_nodes_distance_k_in_binary_tree/java/Solution0863_AllNodesDistanceKInBinaryTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
