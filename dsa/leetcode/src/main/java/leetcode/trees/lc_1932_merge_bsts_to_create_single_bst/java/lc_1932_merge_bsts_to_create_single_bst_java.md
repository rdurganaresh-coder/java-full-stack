<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1932 — Merge BSTs to Create Single BST

### *Trees & Tries · Array, Hash Table, Tree, Depth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1932** | 🔴 Hard | Array, Hash Table, Tree, Depth-First Search, Binary Search Tree, Binary Tree | [`Solution1932_MergeBstsToCreateSingleBst_Approach1.java`](./Solution1932_MergeBstsToCreateSingleBst_Approach1.java) · [`Solution1932_MergeBstsToCreateSingleBst_Approach2.java`](./Solution1932_MergeBstsToCreateSingleBst_Approach2.java) | [Open Problem](https://leetcode.com/problems/merge-bsts-to-create-single-bst/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given `n` **BST (binary search tree) root nodes** for `n` separate BSTs stored in an array `trees` (**0-indexed**). Each BST in `trees` has **at most 3 nodes** , and no two roots have the same value. In one operation, you can:

  * Select two **distinct** indices `i` and `j` such that the value stored at one of the **leaves** of `trees[i]` is equal to the **root value** of `trees[j]`.
  * Replace the leaf node in `trees[i]` with `trees[j]`.
  * Remove `trees[j]` from `trees`.



Return _the**root** of the resulting BST if it is possible to form a valid BST after performing _`n - 1` _operations, or_ __`null` _if it is impossible to create a valid BST_.

A BST (binary search tree) is a binary tree where each node satisfies the following property:

  * Every node in the node's left subtree has a value **strictly less** than the node's value.
  * Every node in the node's right subtree has a value **strictly greater** than the node's value.



A leaf is a node that has no children.

**Example 1:**

![](./images/lc_1932_merge_bsts_to_create_single_bst_img1.png)
    
    
    **Input:** trees = [[2,1],[3,2,5],[5,4]]
    **Output:** [3,2,5,1,null,4]
    **Explanation:**
    In the first operation, pick i=1 and j=0, and merge trees[0] into trees[1].
    Delete trees[0], so trees = [[3,2,5,1],[5,4]].
    ![](./images/lc_1932_merge_bsts_to_create_single_bst_img2.png)
    In the second operation, pick i=0 and j=1, and merge trees[1] into trees[0].
    Delete trees[1], so trees = [[3,2,5,1,null,4]].
    ![](./images/lc_1932_merge_bsts_to_create_single_bst_img3.png)
    The resulting tree, shown above, is a valid BST, so return its root.

**Example 2:**

![](./images/lc_1932_merge_bsts_to_create_single_bst_img4.png)
    
    
    **Input:** trees = [[5,3,8],[3,2,6]]
    **Output:** []
    **Explanation:**
    Pick i=0 and j=1 and merge trees[1] into trees[0].
    Delete trees[1], so trees = [[5,3,8,2,6]].
    ![](./images/lc_1932_merge_bsts_to_create_single_bst_img5.png)
    The resulting tree is shown above. This is the only valid operation that can be performed, but the resulting tree is not a valid BST, so return null.
    

**Example 3:**

![](./images/lc_1932_merge_bsts_to_create_single_bst_img6.png)
    
    
    **Input:** trees = [[5,4],[3]]
    **Output:** []
    **Explanation:** It is impossible to perform any operations.
    

**Constraints:**

  * `n == trees.length`
  * `1 <= n <= 5 * 10^4`
  * The number of nodes in each tree is in the range `[1, 3]`.
  * Each node in the input may have children but no grandchildren.
  * No two roots of `trees` have the same value.
  * All the trees in the input are **valid BSTs**.
  * `1 <= TreeNode.val <= 5 * 10^4`.

---

## ☕ Java Solutions

### 💡 Approach 1: BEATS 96% ✅🔥 | STEP BY STEP EXPLANATION 🔥🔥🔥 | BEST APPROACH ✅ — [`Solution1932_MergeBstsToCreateSingleBst_Approach1.java`](./Solution1932_MergeBstsToCreateSingleBst_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- We are given multiple small BSTs where some trees’ roots may be present as leaves of other trees.
- The task is to merge them into a single valid BST if possible.
- The root of the final tree should be the one that is not a child in any other tree.
- Then, by connecting matching leaf values to the corresponding BST roots,
we try to construct one single BST and check if it remains valid.

**STEP BY STEP SOLUTION.**

<!-- Describe your approach to solving the problem. -->
**Step 1: Find the root of the final BST**

- Every tree’s root value is unique.

- Some of these root values appear as child values in other trees.

- The true root of the merged tree is the one whose root value never appears as a child.

**Step 2: Store all trees for quick access**

- Make a HashMap<rootValue, TreeNode> so you can find a tree in O(1) by its root value.

**Step 3: Merge trees**

- Start from the final root.

- Use DFS to visit each node:

 - If a leaf value matches a root value from the map,
 - replace that leaf with the entire matching tree from the map.

- Remove that tree from the map so it isn’t merged again.

**Step 4: Check if all trees were merged**

 - If the map still has more than 1 tree after merging → merge failed → return null.

**Step 5: Check if merged tree is a valid BST**

- Do inorder traversal of the merged tree.

Inorder result must be strictly increasing for a valid BST.

**Step 6: Return the result**

- If it’s a valid BST → return the merged tree root.

- Else → return null.

_Explanation source: [original post](https://leetcode.com/problems/merge-bsts-to-create-single-bst/solutions/7038648/)_

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class Solution1932_MergeBstsToCreateSingleBst_Approach1 {
    ArrayList<Integer> arr = new ArrayList<>();
    public TreeNode canMerge(List<TreeNode> trees) {
        
        if(trees.size() == 1) return trees.get(0);
        TreeNode parent = null;
        HashMap<Integer, TreeNode> map = new HashMap<>();
        HashSet<Integer> children = new HashSet<>();
        // Putting all children nodes in a hashset
        for(int i = 0; i< trees.size(); i++){
            TreeNode temp = trees.get(i);
            if(temp.left != null){
                children.add(temp.left.val);
            }
            if(temp.right != null){
                children.add(temp.right.val);
            }
            
        }
        //Getting Parent
        for(int i=0; i< trees.size(); i++){
            TreeNode temp = trees.get(i);

            if(!children.contains(temp.val)){
                if(parent != null) return null;
                parent = temp;
            }
        }
        for(int i = 0; i<trees.size(); i++){
            TreeNode temp = trees.get(i);
            map.put(temp.val, temp);
        }
        helper(parent, map);
        if(map.size() != 1) return null;
        validate(parent);
        for(int i = 1; i< arr.size(); i++){
            if(arr.get(i) <= arr.get(i-1)) return null;
        }
        
        return parent;
    }

    public TreeNode helper(TreeNode root, HashMap<Integer, TreeNode> map){
        if(root == null) return null;

        if(root.left != null && map.containsKey(root.left.val)){
            root.left = map.get(root.left.val);
            map.remove(root.left.val);
            helper(root.left, map);
        }
        if(root.right!= null && map.containsKey(root.right.val)){
            root.right = map.get(root.right.val);
            map.remove(root.right.val);
            helper(root.right, map);
        }
        return root;
    }
    public void validate(TreeNode root){
        if(root == null) return;

        validate(root.left);
        arr.add(root.val);
        validate(root.right);

    }
    
}
```

### 💡 Approach 2: Easy-to-Understand Java Solution | Intuitive Approach — [`Solution1932_MergeBstsToCreateSingleBst_Approach2.java`](./Solution1932_MergeBstsToCreateSingleBst_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The key idea is to identify the root of the final tree and iteratively attach other trees as subtrees.

**Approach**

**1. Identify Leaf Nodes**

A Set (leafNodes) is used to store the values of all leaf nodes (children of other nodes) across the given trees.
Why? Leaf nodes cannot be root nodes in the final BST.

**2. Find the Root of the Final Tree**

The root of the final BST must not appear in the leafNodes set because it cannot be a child of any other node.
If no such root is found, return null since merging is not possible.

**3. Prepare a Map of Other Trees**

A Map (rootNodes) is used to store all the other trees, indexed by their root values. This allows quick access to any tree during the merging process.

**4. Merge Trees into the Final Tree**

Recursively traverse the root tree and attempt to attach subtrees from the rootNodes map whenever a matching value is found.
Once a subtree is merged, it is removed from the rootNodes map to ensure no duplicates.

**5. Validate the Final Tree**

Check if the merged tree satisfies the BST properties using an in-order traversal (validateBST function).
Also ensure all nodes in rootNodes are merged (i.e., rootNodes.size() == 0).

**Helper Functions**

1. **mergeBST:**
Recursively merges subtrees into the root tree using the rootNodes map.
If the current node's value matches a key in rootNodes, attach the corresponding tree to this node.
1. **validateBST:**
Performs an in-order traversal to verify the BST property (left < root < right).
Tracks the previous node value using an array to ensure order.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/merge-bsts-to-create-single-bst/solutions/6226855/)_

```java
import java.util.*;

public class Solution1932_MergeBstsToCreateSingleBst_Approach2 {
    public TreeNode canMerge(List<TreeNode> trees) {
        // Step 1: Collect all leaf node values in a set
        Set<Integer> leafNodes = new HashSet<>();

        for(TreeNode node : trees){

            if(node.left != null){
                leafNodes.add(node.left.val);
            }

            if(node.right != null){
                leafNodes.add(node.right.val);
            }

        }

        // Step 2: Find the root node for the final BST
        TreeNode root = null;
        for(TreeNode node : trees){
            if(!leafNodes.contains(node.val)){ // Root cannot be a leaf node
                root = node;
            }
        }

        // If no root is found, merging is not possible
        if(root == null){
            return null;
        }


        Map<Integer,TreeNode> rootNodes = new HashMap<>();
        // Step 3: Add all other trees to a map for quick lookup by their root values
        for(TreeNode node : trees){
            if(node != root){ // Skip the identified root
                rootNodes.put(node.val,node);
            }
        }

        // Step 4: Merge all subtrees into the root tree
        root = mergeBST(root,rootNodes);

        // Step 5: Validate the merged tree and check if all subtrees are used
        if(validateBST(root,new int[] {-1}) && rootNodes.size() == 0){
            return root;
        }

        // Return null if the tree is not a valid BST or if some subtrees are unused
        return null;

    }

    TreeNode mergeBST(TreeNode root,Map<Integer,TreeNode> rootNodes){

        if(root == null){
            return null;
        }

        // If current node matches a subtree root, merge the subtree
        if(rootNodes.containsKey(root.val)){
            TreeNode node = rootNodes.get(root.val);

            root.left = node.left;
            root.right = node.right;

            rootNodes.remove(root.val);

        }

        root.left = mergeBST(root.left,rootNodes);
        root.right = mergeBST(root.right,rootNodes);

        return root;
    }

    boolean validateBST(TreeNode root,int []prev){
        if(root != null){

            if(! validateBST(root.left,prev)){
                return false;
            }

            if(prev[0] != -1 && root.val <= prev[0]){
                return false;
            }

            prev[0] = root.val;

            return validateBST(root.right,prev);
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1932_MergeBstsToCreateSingleBst_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1932_merge_bsts_to_create_single_bst/java/Solution1932_MergeBstsToCreateSingleBst_Approach1Test.java)
- [`Solution1932_MergeBstsToCreateSingleBst_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1932_merge_bsts_to_create_single_bst/java/Solution1932_MergeBstsToCreateSingleBst_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
