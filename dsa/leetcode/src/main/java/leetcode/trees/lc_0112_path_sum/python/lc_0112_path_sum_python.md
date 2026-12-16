[← Back to Trees & Tries](../../README.md)

# 🧩 #112 — Path Sum (Python)

## 📖 Problem Statement

Given the `root` of a binary tree and an integer `targetSum`, return `true` if the tree has a **root-to-leaf** path such that adding up all the values along the path equals `targetSum`.

A **leaf** is a node with no children.

**Example 1:**

![](../java/images/lc_0112_path_sum_img1.jpg)
    
    
    **Input:** root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
    **Output:** true
    **Explanation:** The root-to-leaf path with the target sum is shown.
    

**Example 2:**

![](../java/images/lc_0112_path_sum_img2.jpg)
    
    
    **Input:** root = [1,2,3], targetSum = 5
    **Output:** false
    **Explanation:** There are two root-to-leaf paths in the tree:
    (1 --> 2): The sum is 3.
    (1 --> 3): The sum is 4.
    There is no root-to-leaf path with sum = 5.
    

**Example 3:**
    
    
    **Input:** root = [], targetSum = 0
    **Output:** false
    **Explanation:** Since the tree is empty, there are no root-to-leaf paths.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 5000]`.
  * `-1000 <= Node.val <= 1000`
  * `-1000 <= targetSum <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0112_PathSum_Approach1_test.py`](../../../../../../test/python/trees/lc_0112_path_sum/Solution0112_PathSum_Approach1_test.py) · [`Solution0112_PathSum_Approach2_test.py`](../../../../../../test/python/trees/lc_0112_path_sum/Solution0112_PathSum_Approach2_test.py) · [`Solution0112_PathSum_Approach3_test.py`](../../../../../../test/python/trees/lc_0112_path_sum/Solution0112_PathSum_Approach3_test.py)

### 🐍 Python 1: 【Video】Using DFS. — [`Solution0112_PathSum_Approach1.py`](./Solution0112_PathSum_Approach1.py)

#### 📝 Explanation

**Intuition**

Using DFS.

---

**Solution Video**

**[⭐️ Path Sum video is available from here](https://youtu.be/pAZ3HqA7awU)**

Thank you for your support!

---

**Approach**

The description says "return true if the tree has a root-to-leaf path such that adding up all the values along the path equals targetSum."

That's why we should sue DFS for this question.

We will find leaf nodes. Question is how can we find leaf nodes?

---

⭐️ Points

Condition to find leaf nodes is

**root.left is null and root.right is null**

---

Until we find one of leaf nodes, **we will subtract node value we find from targetSum** so that we will be able to make sure the current path is `true` case or `false` case.

Let's see one by one.

We start from root node. That is not one of leaf nodes, so just subtract the value from `targetSum`.

Let's move left side first. The next value is `4` and that is not one of leaf nodes.

Next, we find `11`.

Next we find `7`. That is one of leaf nodes.

Now `targetSum` is `-5` which is false case, **because if it's true case, `targetSum` should be `0` at one of leaf nodes.**

Let's go back to `11`. We change direction. That means we go right. Current `targetSum` should be `2`. And we find `2`.

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
If the input is a skewed tree.

**Step by Step Algorithm**

**Step 1: Base Case - Check if the Tree is Empty**

**Explanation**

- If `root` is `None` (i.e., the tree is empty or we reach a null node in recursion), return `False`.
- This means there is no path available to check.

---

**Step 2: Check if the Current Node is a Leaf Node**

**Explanation**

- If the current node **does not** have left or right children, it is a **leaf node**.
- Check if `targetSum - root.val == 0` (i.e., whether the remaining sum after subtracting `root.val` equals zero).
- If `True`, return `True` because a valid path is found; otherwise, return `False`.

---

**Step 3: Update the Target Sum**

**Explanation**

- Subtract the current node's value from `targetSum`.
- This reduces the problem to checking whether there exists a path in the left or right subtree with the updated `targetSum`.

---

**Step 4: Recursive Calls to Left and Right Subtrees**

**Explanation**

- Recursively call `hasPathSum` on the **left** and **right** children with the updated `targetSum`.
- If **either** the left or right subtree has a valid path, return `True` (using the `or` operator).
- If neither subtree contains a valid path, return `False`.

---

Thank you for reading my post.

⭐️ related video

_Explanation source: [original post](https://leetcode.com/problems/path-sum/solutions/6434241/)_

```python
class Solution0112_PathSum_Approach1:
    def hasPathSum(self, root: Optional[TreeNode], targetSum: int) -> bool:
        if not root:
            return False

        if not root.left and not root.right:
            return targetSum - root.val == 0

        targetSum -= root.val

        return self.hasPathSum(root.left, targetSum) or self.hasPathSum(root.right, targetSum)
```

### 🐍 Python 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0112_PathSum_Approach2.py`](./Solution0112_PathSum_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem requires checking if there is a **root-to-leaf path** in a binary tree whose nodes sum up to a given `targetSum`. A **leaf node** is defined as a node with no children. We can solve this problem using **Depth-First Search (DFS)** or **Breadth-First Search (BFS)**.

**Approach**

1. **Depth-First Search (DFS) Recursive**:
   - Traverse the tree in a depth-first manner.
   - At each node, subtract its value from the current `targetSum`.
   - If you reach a leaf node and the remaining `targetSum` becomes zero, return `True`.
   - If no valid path is found, return `False`.

2. **Breadth-First Search (BFS) Iterative**:
   - Use a queue to traverse the tree level by level.
   - Keep track of the cumulative sum along the path.
   - If a leaf node is reached and its cumulative sum equals `targetSum`, return `True`.
   - If all nodes are processed and no valid path is found, return `False`.

---

**Algorithm**.**

**DFS Recursive**

1. If the tree is empty (`root == None`), return `False`.
2. Subtract the current node’s value from the `targetSum`.
3. If the node is a leaf and the remaining `targetSum` equals `0`, return `True`.
4. Recursively call the function for left and right subtrees.
5. Return `True` if either subtree returns `True`.

**DFS Code (Python, C++, Java)** : (comments are added for easy to understand )**

---

**Python Solution (DFS)**

---

**C++ Solution (DFS)**

---

**Java Solution (DFS)**

---

**Time Complexity**

- **DFS**: O(n), where n is the number of nodes in the tree. Each node is visited once.
- **Space Complexity**:
  - O(h), where h is the height of the tree for recursive call stack in DFS.
  - In the worst case, h = O(n) for a skewed tree, and O(log n) for a balanced tree.

---

**Alternative Approach: BFS**

**Python BFS Solution**

**Advantages of BFS**

- If the tree is wide and shallow, BFS may find the result earlier than DFS.

_Explanation source: [original post](https://leetcode.com/problems/path-sum/solutions/6110639/)_

```python
class Solution0112_PathSum_Approach2:
    def hasPathSum(self, root: TreeNode, targetSum: int) -> bool:
        if not root:
            return False

        # Subtract current node's value from targetSum
        targetSum -= root.val

        # Check if it's a leaf node and targetSum becomes zero
        if not root.left and not root.right:
            return targetSum == 0

        # Recursively check left and right subtrees
        return self.hasPathSum(root.left, targetSum) or self.hasPathSum(root.right, targetSum)
```

### 🐍 Python 3: NeetCode Python — [`Solution0112_PathSum_Approach3.py`](./Solution0112_PathSum_Approach3.py)

```python
# Recursive Solution
class Solution0112_PathSum_Approach3:
    def hasPathSum(self, root, sum):
        if not root:
            return False
        sum -= root.val
        if not root.left and not root.right:
            return sum == 0
        return self.hasPathSum(root.left, sum) or self.hasPathSum(root.right, sum)
      
# Iterative Solution
class Solution0112_PathSum_Approach3:
    def hasPathSum(self, root, sum):
        de = [
            (root, sum - root.val),
        ]
        while de:
            node, curr_sum = de.pop()
            if not node.left and not node.right and curr_sum == 0:
                return True
            if node.right:
                de.append((node.right, curr_sum - node.right.val))
            if node.left:
                de.append((node.left, curr_sum - node.left.val))
        return False
```
