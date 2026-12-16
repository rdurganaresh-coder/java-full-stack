[← Back to Trees & Tries](../../README.md)

# 🧩 #1609 — Even Odd Tree (Python)

## 📖 Problem Statement

A binary tree is named **Even-Odd** if it meets the following conditions:

  * The root of the binary tree is at level index `0`, its children are at level index `1`, their children are at level index `2`, etc.
  * For every **even-indexed** level, all nodes at the level have **odd** integer values in **strictly increasing** order (from left to right).
  * For every **odd-indexed** level, all nodes at the level have **even** integer values in **strictly decreasing** order (from left to right).



Given the `root` of a binary tree, _return_`true` _if the binary tree is**Even-Odd** , otherwise return _`false` _._

**Example 1:**

![](../java/images/lc_1609_even_odd_tree_img1.png)
    
    
    **Input:** root = [1,10,4,3,null,7,9,12,8,6,null,null,2]
    **Output:** true
    **Explanation:** The node values on each level are:
    Level 0: [1]
    Level 1: [10,4]
    Level 2: [3,7,9]
    Level 3: [12,8,6,2]
    Since levels 0 and 2 are all odd and increasing and levels 1 and 3 are all even and decreasing, the tree is Even-Odd.
    

**Example 2:**

![](../java/images/lc_1609_even_odd_tree_img2.png)
    
    
    **Input:** root = [5,4,2,3,3,7]
    **Output:** false
    **Explanation:** The node values on each level are:
    Level 0: [5]
    Level 1: [4,2]
    Level 2: [3,3,7]
    Node values in level 2 must be in strictly increasing order, so the tree is not Even-Odd.
    

**Example 3:**

![](../java/images/lc_1609_even_odd_tree_img3.png)
    
    
    **Input:** root = [5,9,1,3,5,7]
    **Output:** false
    **Explanation:** Node values in the level 1 should be even integers.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1609_EvenOddTree_Approach1_test.py`](../../../../../../test/python/trees/lc_1609_even_odd_tree/Solution1609_EvenOddTree_Approach1_test.py) · [`Solution1609_EvenOddTree_Approach2_test.py`](../../../../../../test/python/trees/lc_1609_even_odd_tree/Solution1609_EvenOddTree_Approach2_test.py) · [`Solution1609_EvenOddTree_Approach3_test.py`](../../../../../../test/python/trees/lc_1609_even_odd_tree/Solution1609_EvenOddTree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1609_EvenOddTree_Approach1.py`](./Solution1609_EvenOddTree_Approach1.py)

```python
class Solution1609_EvenOddTree_Approach1:
    def isEvenOddTree(self, root: Optional[TreeNode]) -> bool:
        prev = []

        def dfs(current: TreeNode, level: int) -> bool:
            # Base case, an empty tree is Even-Odd
            if current is None:
                return True

            # Compare the parity of current and level
            if current.val % 2 == level % 2:
                return False

            # Add a new level to prev if we've reached a new level
            while(len(prev) <= level):
                prev.append(0)

            # If there are previous nodes on this level, check increasing/decreasing
            # If on an even level, check that current's value is greater than the previous on this level
            # If on an odd level, check that current's value is less than the previous on this level
            if prev[level] != 0 and \
                    ((level % 2 == 0 and current.val <= prev[level]) or \
                     (level % 2 == 1 and current.val >= prev[level])):
                return False

            # Add current value to prev at index level
            prev[level] = current.val

            # Recursively call DFS on the left and right children
            return dfs(current.left, level + 1) and dfs(current.right, level + 1)

        current = root
        return dfs(current, 0)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1609_EvenOddTree_Approach2.py`](./Solution1609_EvenOddTree_Approach2.py)

```python
class Solution1609_EvenOddTree_Approach2:
    def isEvenOddTree(self, root: Optional[TreeNode]) -> bool:
        # Create a queue for nodes that need to be visited and add the root
        queue = deque()
        current = root
        queue.append(current)

        # Keeps track of whether we are on an even level
        even = True

        # While there are more nodes in the queue
        # Determine the size of the level and handle the nodes
        while queue:
            size = len(queue)

            # Prev holds the value of the previous node in this level
            prev = float("inf")
            if even:
                prev = -prev

            # While there are more nodes in this level
            # Remove a node, check whether it satisfies the conditions
            # Add its children to the queue
            while size > 0:
                current = queue.popleft()

                # If on an even level, check that the node's value is odd and greater than prev
                # If on an odd level, check that the node's value is even and less than prev
                if (even and (current.val % 2 == 0 or current.val <= prev)) or \
                        (not even and (current.val % 2 == 1 or current.val >= prev)):
                    return False

                prev = current.val
                if current.left:
                    queue.append(current.left)
                if current.right:
                    queue.append(current.right)
                # Decrement size, we have handled a node on this level
                size -= 1

            # Flip the value of even, the next level will be opposite
            even = not even

        # If every node meets the conditions, the tree is Even-Odd
        return True
```

### 🐍 Python 3: NeetCode Python — [`Solution1609_EvenOddTree_Approach3.py`](./Solution1609_EvenOddTree_Approach3.py)

```python
class Solution1609_EvenOddTree_Approach3:
    def isEvenOddTree(self, root: Optional[TreeNode]) -> bool:
        even = True
        q = deque([root])

        while q:
            prev = float("-inf") if even else float("inf")
            for _ in range(len(q)):
                node = q.popleft()

                if even and (node.val % 2 == 0 or node.val <= prev):
                    return False
                elif not even and (node.val % 2 == 1 or node.val >= prev):
                    return False
                
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
                prev = node.val
            even = not even
        return True
```
