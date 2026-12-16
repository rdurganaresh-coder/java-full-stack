[← Back to Trees & Tries](../../README.md)

# 🧩 #429 — N-ary Tree Level Order Traversal (Python)

## 📖 Problem Statement

Given an n-ary tree, return the _level order_ traversal of its nodes' values.

_Nary-Tree input serialization is represented in their level order traversal, each group of children is separated by the null value (See examples)._

**Example 1:**

![](../java/images/lc_0429_n_ary_tree_level_order_traversal_img1.png)
    
    
    **Input:** root = [1,null,3,2,4,null,5,6]
    **Output:** [[1],[3,2,4],[5,6]]
    

**Example 2:**

![](../java/images/lc_0429_n_ary_tree_level_order_traversal_img2.png)
    
    
    **Input:** root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
    **Output:** [[1],[2,3,4,5],[6,7,8,9,10],[11,12,13],[14]]
    

**Constraints:**

  * The height of the n-ary tree is less than or equal to `1000`
  * The total number of nodes is between `[0, 10^4]`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0429_NAryTreeLevelOrderTraversal_test.py`](../../../../../../test/python/trees/lc_0429_n_ary_tree_level_order_traversal/Solution0429_NAryTreeLevelOrderTraversal_test.py)

### 🐍 Python 1: Breadth First Search | Easy Solution | Beats 93% | Python | Java | O(n) — [`Solution0429_NAryTreeLevelOrderTraversal.py`](./Solution0429_NAryTreeLevelOrderTraversal.py)

#### 📝 Explanation

**Intuition**

**Use BFS to traverse the tree level by level, collecting all children nodes in a queue before evaluating the next node**

---

**Approach**

1. Initialize a queue with the root node
2. For each level we process all nodes currently in the queue  which we track through the queue's length
3. For each node, record its value and enqueue all its children
4. Append the collected values for that level to the result list

---

**Complexity**

- Time complexity: $$O(n)$$ — Every node is visited exactly once
- Space complexity: $$O(n)$$ — The queue can hold up to the widest level of the tree, which in the worst case is $$O(n)$$

---

**If this helped, please Upvote! 🙂**

---

_Explanation source: [original post](https://leetcode.com/problems/n-ary-tree-level-order-traversal/solutions/7917086/)_

```python
class Solution0429_NAryTreeLevelOrderTraversal:
    def levelOrder(self, root: 'Node') -> List[List[int]]:
        lvls = []


        if not root:
            return lvls


        q = deque([root])


        while q:
            l = len(q)
            curr_lvl = []


            for _ in range(l):
                n = q.popleft()
                curr_lvl.append(n.val)


                for child in n.children:
                    q.append(child)


            lvls.append(curr_lvl)


        return lvls
```
