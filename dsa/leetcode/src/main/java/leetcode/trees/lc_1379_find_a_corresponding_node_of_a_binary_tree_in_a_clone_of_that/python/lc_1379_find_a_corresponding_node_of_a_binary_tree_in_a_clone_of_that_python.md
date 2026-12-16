[← Back to Trees & Tries](../../README.md)

# 🧩 #1379 — Find a Corresponding Node of a Binary Tree in a Clone of That Tree (Python)

## 📖 Problem Statement

Given two binary trees `original` and `cloned` and given a reference to a node `target` in the original tree.

The `cloned` tree is a **copy of** the `original` tree.

Return _a reference to the same node_ in the `cloned` tree.

**Note** that you are **not allowed** to change any of the two trees or the `target` node and the answer **must be** a reference to a node in the `cloned` tree.

**Example 1:**

![](../java/images/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that_img1.png)
    
    
    **Input:** tree = [7,4,3,null,null,6,19], target = 3
    **Output:** 3
    **Explanation:** In all examples the original and cloned trees are shown. The target node is a green node from the original tree. The answer is the yellow node from the cloned tree.
    

**Example 2:**

![](../java/images/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that_img2.png)
    
    
    **Input:** tree = [7], target =  7
    **Output:** 7
    

**Example 3:**

![](../java/images/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that_img3.png)
    
    
    **Input:** tree = [8,null,6,null,5,null,4,null,3,null,2,null,1], target = 4
    **Output:** 4
    

**Constraints:**

  * The number of nodes in the `tree` is in the range `[1, 10^4]`.
  * The values of the nodes of the `tree` are unique.
  * `target` node is a node from the `original` tree and is not `null`.



**Follow up:** Could you solve the problem if repeated values on the tree are allowed?

---

## 🐍 Python Solutions

**Python tests:** [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1_test.py`](../../../../../../test/python/trees/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that/Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1_test.py) · [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2_test.py`](../../../../../../test/python/trees/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that/Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2_test.py) · [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3_test.py`](../../../../../../test/python/trees/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that/Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1.py`](./Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1.py)

```python
class Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1:
    def getTargetCopy(self, original: TreeNode, cloned: TreeNode, target: TreeNode) -> TreeNode:
        def inorder(o: TreeNode, c: TreeNode):
            if o:
                inorder(o.left, c.left)
                if o is target:
                    self.ans = c
                inorder(o.right, c.right)

        inorder(original, cloned)
        return self.ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2.py`](./Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2.py)

```python
class Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2:
    def getTargetCopy(self, original: TreeNode, cloned: TreeNode, target: TreeNode) -> TreeNode:
        stack_o, stack_c = [], []
        node_o, node_c = original, cloned

        while stack_o or node_c:
            while node_o:
                stack_o.append(node_o)
                stack_c.append(node_c)

                node_o = node_o.left
                node_c = node_c.left

            node_o = stack_o.pop()
            node_c = stack_c.pop()

            if node_o is target:
                return node_c

            node_o = node_o.right
            node_c = node_c.right
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3.py`](./Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3.py)

```python
class Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3:
    def getTargetCopy(self, original: TreeNode, cloned: TreeNode, target: TreeNode) -> TreeNode:
        queue_o = deque([original,])
        queue_c = deque([cloned,])

        while queue_o:
            node_o = queue_o.popleft()
            node_c = queue_c.popleft()

            if node_o is target:
                return node_c

            if node_o:
                queue_o.append(node_o.left)
                queue_o.append(node_o.right)

                queue_c.append(node_c.left)
                queue_c.append(node_c.right)
```
