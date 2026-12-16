<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #701 — Insert into a Binary Search Tree

### *Trees & Tries · Tree, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#701** | 🟡 Medium | Tree, Binary Search Tree, Binary Tree | [`Solution0701_InsertIntoABinarySearchTree.java`](./Solution0701_InsertIntoABinarySearchTree.java) | [Open Problem](https://leetcode.com/problems/insert-into-a-binary-search-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` node of a binary search tree (BST) and a `value` to insert into the tree. Return _the root node of the BST after the insertion_. It is **guaranteed** that the new value does not exist in the original BST.

**Notice** that there may exist multiple valid ways for the insertion, as long as the tree remains a BST after insertion. You can return **any of them**.

**Example 1:**

![](./images/lc_0701_insert_into_a_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [4,2,7,1,3], val = 5
    **Output:** [4,2,7,1,3,5]
    **Explanation:** Another accepted tree is:
    ![](./images/lc_0701_insert_into_a_binary_search_tree_img2.jpg)
    

**Example 2:**
    
    
    **Input:** root = [40,20,60,10,30,50,70], val = 25
    **Output:** [40,20,60,10,30,50,70,null,null,25]
    

**Example 3:**
    
    
    **Input:** root = [4,2,7,1,3,null,null,null,null,null,null], val = 5
    **Output:** [4,2,7,1,3,5]
    

**Constraints:**

  * The number of nodes in the tree will be in the range `[0, 10^4]`.
  * `-10^8 <= Node.val <= 10^8`
  * All the values `Node.val` are **unique**.
  * `-10^8 <= val <= 10^8`
  * It's **guaranteed** that `val` does not exist in the original BST.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0701_InsertIntoABinarySearchTree.java`](./Solution0701_InsertIntoABinarySearchTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**So Ladies n Gentlemen without any further due let\'s start,**
`In this problem given a root node of binary search tree and the value & that value we need to add in Binary Search Tree & also saying all the nodes in BST have unique value & the value we need to add is not present in tree.`

**Approach Explain :**

**Summary :**
If the **root** is empty, the new tree node can be returned as the root node.

Otherwise compare **root. val** is related to the size of the target value:

* If **root.val** is greater than the **target value**, indicating that the target value should be inserted into the **left subtree of the root**, and the problem becomes root. Insert the target value in the left and recursively call the current function;
* If **root.val** is less than the **target value**, indicating that the target value should be inserted into the **right subtree of the root**, and the problem becomes root. Insert the target value in right and recursively call the current function.

**Explanation:**
In Binary search tree follow the property, all the nodes on **right subtree**, value is **greater** then the **root value** & all the nodes on **left subtree**, value is **less** then the **root value**.

So, now let\'s say we need to **add 5**. We will first compare with the **root node**. If it is less then we go on to the left subtree, if it is greater then we go to the right subtree. So, in this **example** **right subtree exist** and we will compare with **7**. Then it will go to the left & left subtree doesn\'t exist over here, then we will add the new node over here.
Now let\'s say we need to add **8**, then we will go again the right step and here we will **add 8**

*Hope you got the point*

**Let\'s Code it up:**

 **Method - 1: Recursive**

*Recursive Code line explain\'s :* `Similar for C++, Java, Python` **{Only Syntax Difference}** approach same

**Java**

**C++**

**Python**

ANALYSIS :-
* **Time Complexity :-** BigO(N)

* **Space Complexity :-** BigO(H) as considering recursion stack, takes place in internal memory, if not consider then  O(1)

**Method - 2: Iterative**

*Iterative Code line explain\'s :* `Similar for C++, Java` **{Only Syntax Difference}** approach same

**Java**

**C++**

ANALYSIS :-
* **Time Complexity :-** BigO(N), where N is height of binary search tree

* **Space Complexity :-** BigO(1)

_Explanation source: [original post](https://leetcode.com/problems/insert-into-a-binary-search-tree/solutions/1683942/)_

```java
import java.util.*;

public class Solution0701_InsertIntoABinarySearchTree {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) return new TreeNode(val);
        TreeNode curr = root;
        while(true){
            if(curr.val <= val){
                if(curr.right != null){
                    curr = curr.right;
                }else{
                    curr.right = new TreeNode(val);
                    break;
                }
            }else{
                if(curr.left != null) curr = curr.left;
                else{
                    curr.left = new TreeNode(val);
                    break;
                }
            }
        }
        return root;
    }

  /*          Using Recursive Solution
  -------------------------------------------------------------------
     public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) return new TreeNode(val);
        if(root.val <= val){
            root.right = insertIntoBST(root.right, val); 
        }else{
            root.left = insertIntoBST(root.left, val);
        }
        return root;
    }
  -------------------------------------------------------------------
  */  
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0701_InsertIntoABinarySearchTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0701_insert_into_a_binary_search_tree/java/Solution0701_InsertIntoABinarySearchTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
