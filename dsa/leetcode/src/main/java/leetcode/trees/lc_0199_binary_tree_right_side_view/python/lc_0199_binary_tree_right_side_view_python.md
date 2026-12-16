[← Back to Trees & Tries](../../README.md)

# 🧩 #199 — Binary Tree Right Side View (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, imagine yourself standing on the **right side** of it, return _the values of the nodes you can see ordered from top to bottom_.

**Example 1:**

**Input:** root = [1,2,3,null,5,null,4]

**Output:** [1,3,4]

**Explanation:**

![](../java/images/lc_0199_binary_tree_right_side_view_img1.png)

**Example 2:**

**Input:** root = [1,2,3,4,null,null,null,5]

**Output:** [1,3,4,5]

**Explanation:**

![](../java/images/lc_0199_binary_tree_right_side_view_img2.png)

**Example 3:**

**Input:** root = [1,null,3]

**Output:** [1,3]

**Example 4:**

**Input:** root = []

**Output:** []

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 100]`.
  * `-100 <= Node.val <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0199_BinaryTreeRightSideView_Approach1_test.py`](../../../../../../test/python/trees/lc_0199_binary_tree_right_side_view/Solution0199_BinaryTreeRightSideView_Approach1_test.py) · [`Solution0199_BinaryTreeRightSideView_Approach2_test.py`](../../../../../../test/python/trees/lc_0199_binary_tree_right_side_view/Solution0199_BinaryTreeRightSideView_Approach2_test.py) · [`Solution0199_BinaryTreeRightSideView_Approach3_test.py`](../../../../../../test/python/trees/lc_0199_binary_tree_right_side_view/Solution0199_BinaryTreeRightSideView_Approach3_test.py)

### 🐍 Python 1: Detailed BFS Guide | O(n) | C++ and others ✅ — [`Solution0199_BinaryTreeRightSideView_Approach1.py`](./Solution0199_BinaryTreeRightSideView_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When viewing a binary tree from the right side, only the rightmost node at each depth is visible. That means for every level of the tree, we need to capture the last node in that level’s traversal.

**Approach**

<!-- Add ascii flow diagrams/charts, illustrate heaviliy -->

We can solve this with BFS (level order traversal):
1. Use a queue to traverse the tree level by level.
2. At each level, iterate through all nodes.
3. The last node in the level (rightmost one) is added to the result.
4. Push children (left, then right) to continue traversal.

**Visual Approach**

Here's how our algorithm thinks through the problem:

**Algorithm Flow Chart**

**Test Cases**

**Test Case 1: Standard Tree**

**Test Case 2: Only Left Children**

**Test Case 3: Single Node**

**Test Case 4: Empty Tree**

**Complexity**

- Time complexity: $$O(n)$$ &mdash; We visit each node once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$ &mdash; The queue can hold up to all nodes at the widest level.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-right-side-view/solutions/7191855/)_

```python
from collections import deque

class Solution0199_BinaryTreeRightSideView_Approach1:
    def rightSideView(self, root):
        if not root:
            return []
        res, q = [], deque([root])

        while q:
            size = len(q)
            for i in range(size):
                node = q.popleft()
                # if last node of this level → visible
                if i == size - 1:
                    res.append(node.val)
                # push children
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
        return res
```

### 🐍 Python 2: 【Video】BFS & DFS Solution — [`Solution0199_BinaryTreeRightSideView_Approach2.py`](./Solution0199_BinaryTreeRightSideView_Approach2.py)

#### 📝 Explanation

**Intuition**

Using BFS.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

The first key point is that we need to find the rightmost node at each level of the tree, so it's natural to use BFS to traverse the nodes level by level — this is something most people can easily imagine.

The second key point is that instead of traversing from right to left, it's actually better to traverse from left to right. The reason is that if we go from left to right, the last node we encounter at each level will be the rightmost one. In that case, we can simply update the target node whenever we find a new one, and by the end of the level, we’ll have the correct rightmost node. See the solution codes below.

**How it works**

First of all, we traverse a top level which is node `1`. We initialize deque with root node, so we already have node `1` in deque.

Pop the most left node in deque which is the current most right node at current level. Then check if the node has child nodes. In this case, node `1` has node `2` and node `3`. Add them to deque so that we can traverse them at the next level.

At last, if right is not `null`, add right to `res`.

We will repeat the same algorithm until deque is empty. I'll speed up.

This is the second level.

Next, this is the third level.

Next, we don't have any nodes in deque, so we stop traversing.

---

---

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. **Initialize**

- Create an empty list `res` to store the result (rightmost values at each level).
- Create a queue `q` using `deque()` for BFS traversal.
- Add the `root` node to the queue.

---

**2. **Start BFS Loop**

- While the queue is not empty:
  - Set a placeholder `right_side = None` to keep track of the last non-null node at the current level.

---

**3. **Process One Level at a Time**

- For every node in the current level (determined by `len(q)`):
  - Remove (`popleft`) a node from the front of the queue.
  - If the node is not `None`:
    - Update `right_side` to this node (we're scanning left → right, so the last non-null node is the rightmost one).
    - Add the node’s left and right children to the queue **(even if they are `None`)**.

---

**4. **After the Level is Processed**

- If `right_side` is not `None`, add its value to the result list `res`.

---

**5. **Repeat**

- Go back to Step 2 until the queue is empty.

---

**6. **Return the Result**

---

**Coding Exercise 1**

What if we have to traverse from right to left.

**Coding Exercise 2**

DFS solution

---

Thank you for reading my post.

⭐️ Other Tree Question

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-right-side-view/solutions/6816129/)_

```python
class Solution0199_BinaryTreeRightSideView_Approach2:
    def rightSideView(self, root: Optional[TreeNode]) -> List[int]:
        res = []

        q = deque()
        q.append(root)

        while q:
            right_side = None

            for _ in range(len(q)):
                node = q.popleft()
                if node:
                    right_side = node
                    q.append(node.left)
                    q.append(node.right)

            if right_side:
                res.append(right_side.val)

        return res
```

### 🐍 Python 3: Python3   ||    dfs, recursion, 10 lines  ||    T/S: 94% /  99% — [`Solution0199_BinaryTreeRightSideView_Approach3.py`](./Solution0199_BinaryTreeRightSideView_Approach3.py)

#### 📝 Explanation

Here's the plan:

- We *dfs*-traverse the tree, *right*-first (opposite of the usual *left*-first method)

- We keep track of the tree levels as we proceed.
- The first node we visit on each level is the right-side view node. We know it's the first because the level will be one greater than the length of the current answer list.

[https://leetcode.com/problems/binary-tree-right-side-view/submissions/1749439202/](https://leetcode.com/problems/binary-tree-right-side-view/submissions/1749439202/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ the number of nodes.

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-right-side-view/solutions/2265611/)_

```python
class Solution0199_BinaryTreeRightSideView_Approach3:
    def rightSideView(self, root: TreeNode) -> list[int]:

        def dfs(node =root,level=1):
            if not node: return

            if len(ans) < level: 
                ans.append(node.val)
            dfs(node.right,level+1)         #  <--- right first
            dfs(node.left ,level+1)         #  <--- then left

            return

        ans =[]
        dfs()
        return ans
```
