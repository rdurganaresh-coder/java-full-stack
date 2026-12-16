[← Back to Trees & Tries](../../README.md)

# 🧩 #2385 — Amount of Time for Binary Tree to Be Infected (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree with **unique** values, and an integer `start`. At minute `0`, an **infection** starts from the node with value `start`.

Each minute, a node becomes infected if:

  * The node is currently uninfected.
  * The node is adjacent to an infected node.



Return _the number of minutes needed for the entire tree to be infected._

**Example 1:**

![](../java/images/lc_2385_amount_of_time_for_binary_tree_to_be_infected_img1.png)
    
    
    **Input:** root = [1,5,3,null,4,10,6,9,2], start = 3
    **Output:** 4
    **Explanation:** The following nodes are infected during:
    - Minute 0: Node 3
    - Minute 1: Nodes 1, 10 and 6
    - Minute 2: Node 5
    - Minute 3: Node 4
    - Minute 4: Nodes 9 and 2
    It takes 4 minutes for the whole tree to be infected so we return 4.
    

**Example 2:**

![](../java/images/lc_2385_amount_of_time_for_binary_tree_to_be_infected_img2.png)
    
    
    **Input:** root = [1], start = 1
    **Output:** 0
    **Explanation:** At minute 0, the only node in the tree is infected so we return 0.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^5`
  * Each node has a **unique** value.
  * A node with a value of `start` exists in the tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1_test.py`](../../../../../../test/python/trees/lc_2385_amount_of_time_for_binary_tree_to_be_infected/Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1_test.py) · [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2_test.py`](../../../../../../test/python/trees/lc_2385_amount_of_time_for_binary_tree_to_be_infected/Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1.py`](./Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1:
    def amountOfTime(self, root: TreeNode, start: int) -> int:
        tree_map: Dict[int, Set[int]] = {}
        self.convert(root, 0, tree_map)
        queue = deque([start])
        minute = 0
        visited = {start}

        while queue:
            level_size = len(queue)
            while level_size > 0:
                current = queue.popleft()
                for num in tree_map[current]:
                    if num not in visited:
                        visited.add(num)
                        queue.append(num)
                level_size -= 1
            minute += 1

        return minute - 1

    def convert(
        self, current: TreeNode, parent: int, tree_map: Dict[int, Set[int]]
    ):
        if current is None:
            return
        if current.val not in tree_map:
            tree_map[current.val] = set()
        adjacent_list = tree_map[current.val]
        if parent != 0:
            adjacent_list.add(parent)
        if current.left:
            adjacent_list.add(current.left.val)
        if current.right:
            adjacent_list.add(current.right.val)
        self.convert(current.left, current.val, tree_map)
        self.convert(current.right, current.val, tree_map)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2.py`](./Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2:
    def __init__(self):
        self.max_distance = 0

    def amountOfTime(self, root, start):
        self.traverse(root, start)
        return self.max_distance

    def traverse(self, root, start):
        depth = 0
        if root is None:
            return depth

        left_depth = self.traverse(root.left, start)
        right_depth = self.traverse(root.right, start)

        if root.val == start:
            self.max_distance = max(left_depth, right_depth)
            depth = -1
        elif left_depth >= 0 and right_depth >= 0:
            depth = max(left_depth, right_depth) + 1
        else:
            distance = abs(left_depth) + abs(right_depth)
            self.max_distance = max(self.max_distance, distance)
            depth = min(left_depth, right_depth) - 1

        return depth
```
