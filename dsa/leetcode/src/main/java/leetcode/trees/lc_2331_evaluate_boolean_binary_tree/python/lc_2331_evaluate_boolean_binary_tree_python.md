[← Back to Trees & Tries](../../README.md)

# 🧩 #2331 — Evaluate Boolean Binary Tree (Python)

## 📖 Problem Statement

You are given the `root` of a **full binary tree** with the following properties:

  * **Leaf nodes** have either the value `0` or `1`, where `0` represents `False` and `1` represents `True`.
  * **Non-leaf nodes** have either the value `2` or `3`, where `2` represents the boolean `OR` and `3` represents the boolean `AND`.



The **evaluation** of a node is as follows:

  * If the node is a leaf node, the evaluation is the **value** of the node, i.e. `True` or `False`.
  * Otherwise, **evaluate** the node's two children and **apply** the boolean operation of its value with the children's evaluations.



Return _the boolean result of**evaluating** the _`root` _node._

A **full binary tree** is a binary tree where each node has either `0` or `2` children.

A **leaf node** is a node that has zero children.

**Example 1:**

![](../java/images/lc_2331_evaluate_boolean_binary_tree_img1.png)
    
    
    **Input:** root = [2,1,3,null,null,0,1]
    **Output:** true
    **Explanation:** The above diagram illustrates the evaluation process.
    The AND node evaluates to False AND True = False.
    The OR node evaluates to True OR False = True.
    The root node evaluates to True, so we return true.

**Example 2:**
    
    
    **Input:** root = [0]
    **Output:** false
    **Explanation:** The root node is a leaf node and it evaluates to false, so we return false.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `0 <= Node.val <= 3`
  * Every node has either `0` or `2` children.
  * Leaf nodes have a value of `0` or `1`.
  * Non-leaf nodes have a value of `2` or `3`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2331_EvaluateBooleanBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_2331_evaluate_boolean_binary_tree/Solution2331_EvaluateBooleanBinaryTree_Approach1_test.py) · [`Solution2331_EvaluateBooleanBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_2331_evaluate_boolean_binary_tree/Solution2331_EvaluateBooleanBinaryTree_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2331_EvaluateBooleanBinaryTree_Approach1.py`](./Solution2331_EvaluateBooleanBinaryTree_Approach1.py)

```python
class Solution2331_EvaluateBooleanBinaryTree_Approach1:
    def evaluateTree(self, root: Optional[TreeNode]) -> bool:
        if not root.left and not root.right:
            # Handles the case for leaf nodes.
            return root.val != 0

        # Store the evaluations for the left subtree and right subtree.
        evaluate_left_subtree = self.evaluateTree(root.left)
        evaluate_right_subtree = self.evaluateTree(root.right)
        if root.val == 2:
            evaluate_root = evaluate_left_subtree or evaluate_right_subtree
        else:
            evaluate_root = evaluate_left_subtree and evaluate_right_subtree

        return evaluate_root
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2331_EvaluateBooleanBinaryTree_Approach2.py`](./Solution2331_EvaluateBooleanBinaryTree_Approach2.py)

```python
class Solution2331_EvaluateBooleanBinaryTree_Approach2:
    def evaluateTree(self, root: Optional[TreeNode]) -> bool:
        stack = [root]
        evaluated = {}

        while stack:
            top_node = stack[-1]

            # If the node is a leaf node, store its value in the evaluated dictionary
            # and continue
            if not top_node.left and not top_node.right:
                stack.pop()
                evaluated[top_node] = top_node.val == 1
                continue

            # If both the children have already been evaluated, use their
            # values to evaluate the current node.
            if top_node.left in evaluated and top_node.right in evaluated:
                stack.pop()
                if top_node.val == 2:
                    evaluated[top_node] = evaluated[top_node.left] or evaluated[top_node.right]
                else:
                    evaluated[top_node] = evaluated[top_node.left] and evaluated[top_node.right]
            else:
                # If both the children are not leaf nodes, push the current
                # node along with its left and right child back into the stack.
                if top_node.left:
                    stack.append(top_node.left)
                if top_node.right:
                    stack.append(top_node.right)

        return evaluated[root]
```
