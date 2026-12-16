[← Back to Trees & Tries](../../README.md)

# 🧩 #988 — Smallest String Starting From Leaf (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree where each node has a value in the range `[0, 25]` representing the letters `'a'` to `'z'`.

Return _the**lexicographically smallest** string that starts at a leaf of this tree and ends at the root_.

As a reminder, any shorter prefix of a string is **lexicographically smaller**.

  * For example, `"ab"` is lexicographically smaller than `"aba"`.



A leaf of a node is a node that has no children.

**Example 1:**

![](../java/images/lc_0988_smallest_string_starting_from_leaf_img1.png)
    
    
    **Input:** root = [0,1,2,3,4,3,4]
    **Output:** "dba"
    

**Example 2:**

![](../java/images/lc_0988_smallest_string_starting_from_leaf_img2.png)
    
    
    **Input:** root = [25,1,3,1,3,0,2]
    **Output:** "adz"
    

**Example 3:**

![](../java/images/lc_0988_smallest_string_starting_from_leaf_img3.png)
    
    
    **Input:** root = [2,2,1,null,1,0,null,0]
    **Output:** "abc"
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 8500]`.
  * `0 <= Node.val <= 25`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0988_SmallestStringStartingFromLeaf_Approach1_test.py`](../../../../../../test/python/trees/lc_0988_smallest_string_starting_from_leaf/Solution0988_SmallestStringStartingFromLeaf_Approach1_test.py) · [`Solution0988_SmallestStringStartingFromLeaf_Approach2_test.py`](../../../../../../test/python/trees/lc_0988_smallest_string_starting_from_leaf/Solution0988_SmallestStringStartingFromLeaf_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0988_SmallestStringStartingFromLeaf_Approach1.py`](./Solution0988_SmallestStringStartingFromLeaf_Approach1.py)

```python
class Solution0988_SmallestStringStartingFromLeaf_Approach1:
    def smallestFromLeaf(self, root: Optional[TreeNode]) -> str:
        self.smallest_string = ""
        self.dfs(root, "")
        return self.smallest_string

    # Helper function to find the lexicographically smallest string
    def dfs(self, root, current_string):
        # If the current node is NULL, return
        if not root:
            return

        # Construct the current string by appending 
        # the character corresponding to the node's value
        current_string = chr(root.val + ord('a')) + current_string

        # If the current node is a leaf node
        if not root.left and not root.right:
            # If the current string is smaller than the result 
            # or if the result is empty
            if not self.smallest_string or self.smallest_string > current_string:
                self.smallest_string = current_string

        # Recursively traverse the left subtree
        if root.left:
            self.dfs(root.left, current_string)

        # Recursively traverse the right subtree
        if root.right:
            self.dfs(root.right, current_string)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0988_SmallestStringStartingFromLeaf_Approach2.py`](./Solution0988_SmallestStringStartingFromLeaf_Approach2.py)

```python
class Solution0988_SmallestStringStartingFromLeaf_Approach2:
    def smallestFromLeaf(self, root: Optional[TreeNode]) -> str:
        smallest_string = ""
        node_queue = deque()

        # Add root node to deque along with its value converted to a character
        node_queue.append([root, chr(root.val + ord('a'))])

        # Perform BFS traversal until deque is empty
        while node_queue:
            # Pop the leftmost node and its corresponding string from deque
            node, current_string = node_queue.popleft()

            # If current node is a leaf node
            if not node.left and not node.right:
                # Update smallest_string if it's empty or current string is smaller
                smallest_string = min(smallest_string, current_string) if smallest_string else current_string

            # If current node has a left child, append it to deque
            if node.left:
                node_queue.append([node.left, chr(node.left.val + ord('a')) + current_string])

            # If current node has a right child, append it to deque
            if node.right:
                node_queue.append([node.right, chr(node.right.val + ord('a')) + current_string])

        return smallest_string
```
