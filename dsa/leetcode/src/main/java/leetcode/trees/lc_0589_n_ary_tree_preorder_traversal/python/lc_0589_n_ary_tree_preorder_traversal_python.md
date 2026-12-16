[← Back to Trees & Tries](../../README.md)

# 🧩 #589 — N-ary Tree Preorder Traversal (Python)

## 📖 Problem Statement

Given the `root` of an n-ary tree, return _the preorder traversal of its nodes' values_.

Nary-Tree input serialization is represented in their level order traversal. Each group of children is separated by the null value (See examples)

**Example 1:**

![](../java/images/lc_0589_n_ary_tree_preorder_traversal_img1.png)
    
    
    **Input:** root = [1,null,3,2,4,null,5,6]
    **Output:** [1,3,5,6,2,4]
    

**Example 2:**

![](../java/images/lc_0589_n_ary_tree_preorder_traversal_img2.png)
    
    
    **Input:** root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
    **Output:** [1,2,3,6,7,11,14,4,8,12,5,9,13,10]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `0 <= Node.val <= 10^4`
  * The height of the n-ary tree is less than or equal to `1000`.



**Follow up:** Recursive solution is trivial, could you do it iteratively?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0589_NAryTreePreorderTraversal_test.py`](../../../../../../test/python/trees/lc_0589_n_ary_tree_preorder_traversal/Solution0589_NAryTreePreorderTraversal_test.py)

### 🐍 Python 1: Depth First Search | Easy Solution | Beats 100% | Python | Java | O(n) — [`Solution0589_NAryTreePreorderTraversal.py`](./Solution0589_NAryTreePreorderTraversal.py)

#### 📝 Explanation

**Intuition**

**In preorder traversal we visit the root first followed by the left child and finally the right child. But since we have to traverse an N-ary tree so first we visit the root and then recursively visit each child from left to right**

---

**Approach**

1. Use a helper function that takes a node and the result list
2. If the node is null, we return
3. Else we add the current node's value to the list
4. Then we recursively call the helper on each child of the node

---

**Complexity**

- Time complexity: $$O(n)$$ — each node is visited exactly once
- Space complexity: $$O(n)$$ — $$O(n)$$ for the result list, plus $$O(h)$$ recursion stack where $$h$$ is the tree height (worst case $$O(n)$$ for a skewed tree)

---

**If this helped, please Upvote! 🙂**

---

_Explanation source: [original post](https://leetcode.com/problems/n-ary-tree-preorder-traversal/solutions/7852811/)_

```python
class Solution0589_NAryTreePreorderTraversal:    
    def get_preorder(self, n, arr):
        if not n:
            return


        arr.append(n.val)


        for child in n.children:
            self.get_preorder(child, arr)


    def preorder(self, root: 'Node') -> List[int]:
        arr = []
        self.get_preorder(root, arr)
        return arr
```
