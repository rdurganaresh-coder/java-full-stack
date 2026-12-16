[← Back to Trees & Tries](../../README.md)

# 🧩 #637 — Average of Levels in Binary Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the average value of the nodes on each level in the form of an array_. Answers within `10^-5` of the actual answer will be accepted. 

**Example 1:**

![](../java/images/lc_0637_average_of_levels_in_binary_tree_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** [3.00000,14.50000,11.00000]
    Explanation: The average value of nodes on level 0 is 3, on level 1 is 14.5, and on level 2 is 11.
    Hence return [3, 14.5, 11].
    

**Example 2:**

![](../java/images/lc_0637_average_of_levels_in_binary_tree_img2.jpg)
    
    
    **Input:** root = [3,9,20,15,7]
    **Output:** [3.00000,14.50000,11.00000]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-2^31 <= Node.val <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0637_AverageOfLevelsInBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0637_average_of_levels_in_binary_tree/Solution0637_AverageOfLevelsInBinaryTree_Approach1_test.py) · [`Solution0637_AverageOfLevelsInBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0637_average_of_levels_in_binary_tree/Solution0637_AverageOfLevelsInBinaryTree_Approach2_test.py) · [`Solution0637_AverageOfLevelsInBinaryTree_Approach3_test.py`](../../../../../../test/python/trees/lc_0637_average_of_levels_in_binary_tree/Solution0637_AverageOfLevelsInBinaryTree_Approach3_test.py)

### 🐍 Python 1: [Using BFS🔥] | Easiest Solution and Code🌲📊 | Java, Python, C++, JavaScript — [`Solution0637_AverageOfLevelsInBinaryTree_Approach1.py`](./Solution0637_AverageOfLevelsInBinaryTree_Approach1.py)

#### 📝 Explanation

**💡 Intuition**

We are asked to compute the **average value of nodes on each level** of a binary tree.
This is a straightforward **level order traversal (BFS)** problem.
We process each level, **accumulate the sum** of node values, and divide by the number of nodes at that level.

---

**🛠️ Approach**

- Use a **queue** to perform BFS.
- For each level:
  - Track the number of nodes.
  - Add all node values at that level.
  - Compute the average and store it.
- Repeat this for all levels.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(n)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/average-of-levels-in-binary-tree/solutions/6894465/)_

```python
from collections import deque

class Solution0637_AverageOfLevelsInBinaryTree_Approach1:
    def averageOfLevels(self, root: Optional[TreeNode]) -> List[float]:
        if not root: return []
        res, queue = [], deque([root])

        while queue:
            level_sum = 0
            count = len(queue)

            for _ in range(count):
                node = queue.popleft()
                level_sum += node.val
                if node.left: queue.append(node.left)
                if node.right: queue.append(node.right)

            res.append(level_sum / count)

        return res
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏 — [`Solution0637_AverageOfLevelsInBinaryTree_Approach2.py`](./Solution0637_AverageOfLevelsInBinaryTree_Approach2.py)

#### 📝 Explanation

---

**Intuition**

We need to calculate the average value of nodes on each level of a binary tree. The natural approach is to use Breadth-First Search (BFS) with a queue to process nodes level by level. At each level, calculate the sum of node values and divide by the count of nodes in that level to get the average.

---

**Approach**

1. Use a queue to traverse the tree level by level.
2. At each level, calculate the sum of node values and divide by the count of nodes to compute the average.
3. Append the average to the result list and continue until all levels are processed.

---

**Complexity**

- **Time complexity:** $$O(n)$$, where $$n$$ is the number of nodes in the tree. We visit each node once.
- **Space complexity:** $$O(m)$$, where $$m$$ is the maximum number of nodes in any level of the tree (the width of the tree).

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/average-of-levels-in-binary-tree/solutions/6269757/)_

```python
from collections import deque
from typing import List, Optional

class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution0637_AverageOfLevelsInBinaryTree_Approach2:
    def averageOfLevels(self, root: Optional[TreeNode]) -> List[float]:
        if not root:
            return []

        result = []
        queue = deque([root])
        while queue:
            level_sum, count = 0, len(queue)
            for _ in range(count):
                node = queue.popleft()
                level_sum += node.val
                if node.left:
                    queue.append(node.left)
                if node.right:
                    queue.append(node.right)
            result.append(level_sum / count)

        return result
```

### 🐍 Python 3: ✅ Two Simple Lines of Code — [`Solution0637_AverageOfLevelsInBinaryTree_Approach3.py`](./Solution0637_AverageOfLevelsInBinaryTree_Approach3.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

_Explanation source: [original post](https://leetcode.com/problems/average-of-levels-in-binary-tree/solutions/7536629/)_

```python
class Solution0637_AverageOfLevelsInBinaryTree_Approach3:
    def averageOfLevels(self, r: Optional[TreeNode]) -> List[float]:
        return [sum(n.val for n in q)/len(q) for q in takewhile(bool,accumulate(count(),
            lambda q,_:[c for n in q for c in (n.left,n.right) if c],initial=[r]))]
```
