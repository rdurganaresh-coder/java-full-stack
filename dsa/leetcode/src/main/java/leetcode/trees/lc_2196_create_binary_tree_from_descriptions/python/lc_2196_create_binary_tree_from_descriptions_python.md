[← Back to Trees & Tries](../../README.md)

# 🧩 #2196 — Create Binary Tree From Descriptions (Python)

## 📖 Problem Statement

You are given a 2D integer array `descriptions` where `descriptions[i] = [parent_i, child_i, isLeft_i]` indicates that `parent_i` is the **parent** of `child_i` in a **binary** tree of **unique** values. Furthermore,

  * If `isLeft_i == 1`, then `child_i` is the left child of `parent_i`.
  * If `isLeft_i == 0`, then `child_i` is the right child of `parent_i`.



Construct the binary tree described by `descriptions` and return _its**root**_.

The test cases will be generated such that the binary tree is **valid**.

**Example 1:**

![](../java/images/lc_2196_create_binary_tree_from_descriptions_img1.png)
    
    
    **Input:** descriptions = [[20,15,1],[20,17,0],[50,20,1],[50,80,0],[80,19,1]]
    **Output:** [50,20,80,15,17,19]
    **Explanation:** The root node is the node with value 50 since it has no parent.
    The resulting binary tree is shown in the diagram.
    

**Example 2:**

![](../java/images/lc_2196_create_binary_tree_from_descriptions_img2.png)
    
    
    **Input:** descriptions = [[1,2,1],[2,3,0],[3,4,1]]
    **Output:** [1,2,null,null,3,4]
    **Explanation:** The root node is the node with value 1 since it has no parent.
    The resulting binary tree is shown in the diagram.
    

**Constraints:**

  * `1 <= descriptions.length <= 10^4`
  * `descriptions[i].length == 3`
  * `1 <= parent_i, child_i <= 10^5`
  * `0 <= isLeft_i <= 1`
  * The binary tree described by `descriptions` is valid.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2196_CreateBinaryTreeFromDescriptions_Approach1_test.py`](../../../../../../test/python/trees/lc_2196_create_binary_tree_from_descriptions/Solution2196_CreateBinaryTreeFromDescriptions_Approach1_test.py) · [`Solution2196_CreateBinaryTreeFromDescriptions_Approach2_test.py`](../../../../../../test/python/trees/lc_2196_create_binary_tree_from_descriptions/Solution2196_CreateBinaryTreeFromDescriptions_Approach2_test.py) · [`Solution2196_CreateBinaryTreeFromDescriptions_Approach3_test.py`](../../../../../../test/python/trees/lc_2196_create_binary_tree_from_descriptions/Solution2196_CreateBinaryTreeFromDescriptions_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2196_CreateBinaryTreeFromDescriptions_Approach1.py`](./Solution2196_CreateBinaryTreeFromDescriptions_Approach1.py)

```python
class Solution2196_CreateBinaryTreeFromDescriptions_Approach1:
    def createBinaryTree(
        self, descriptions: List[List[int]]
    ) -> Optional[TreeNode]:
        # Sets to track unique children and parents
        children = set()
        parents = set()
        # Dictionary to store parent to children relationships
        parentToChildren = {}

        # Build graph from parent to child, and add nodes to sets
        for d in descriptions:
            parent, child, isLeft = d
            parents.add(parent)
            parents.add(child)
            children.add(child)
            if parent not in parentToChildren:
                parentToChildren[parent] = []
            parentToChildren[parent].append((child, isLeft))

        # Find the root node by checking which node is
        # in parents but not in children
        for parent in parents.copy():
            if parent in children:
                parents.remove(parent)

        root = TreeNode(next(iter(parents)))

        # Starting from root, use BFS to construct binary tree
        queue = deque([root])

        while queue:
            parent = queue.popleft()
            # Iterate over children of current parent
            for childValue, isLeft in parentToChildren.get(parent.val, []):
                child = TreeNode(childValue)
                queue.append(child)
                # Attach child node to its parent based on isLeft flag
                if isLeft == 1:
                    parent.left = child
                else:
                    parent.right = child

        return root
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2196_CreateBinaryTreeFromDescriptions_Approach2.py`](./Solution2196_CreateBinaryTreeFromDescriptions_Approach2.py)

```python
class Solution2196_CreateBinaryTreeFromDescriptions_Approach2:
    def createBinaryTree(
        self, descriptions: List[List[int]]
    ) -> Optional[TreeNode]:
        # Step 1: Organize data
        parent_to_children = {}
        all_nodes = set()
        children = set()

        for parent, child, is_left in descriptions:
            # Store child information under parent node
            if parent not in parent_to_children:
                parent_to_children[parent] = []
            parent_to_children[parent].append((child, is_left))
            all_nodes.add(parent)
            all_nodes.add(child)
            children.add(child)

        # Step 2: Find the root
        root_val = (all_nodes - children).pop()

        # Step 3 & 4: Build the tree using DFS
        def _dfs(val):
            # Create new TreeNode for current value
            node = TreeNode(val)

            # If current node has children, recursively build them
            if val in parent_to_children:
                for child, is_left in parent_to_children[val]:
                    # Attach child node based on is_left flag
                    if is_left:
                        node.left = _dfs(child)
                    else:
                        node.right = _dfs(child)
            return node

        return _dfs(root_val)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2196_CreateBinaryTreeFromDescriptions_Approach3.py`](./Solution2196_CreateBinaryTreeFromDescriptions_Approach3.py)

```python
class Solution2196_CreateBinaryTreeFromDescriptions_Approach3:
    def createBinaryTree(
        self, descriptions: List[List[int]]
    ) -> Optional[TreeNode]:
        # Maps values to TreeNode pointers
        node_map = {}

        # Stores values which are children in the descriptions
        children = set()

        # Iterate through description to create nodes and set up tree structure
        for description in descriptions:
            # Extract parent value, child value, and whether
            # it is a left child (1) or right child (0)
            parent_value = description[0]
            child_value = description[1]
            is_left = bool(description[2])

            # Create parent and child nodes if not already created
            if parent_value not in node_map:
                node_map[parent_value] = TreeNode(parent_value)
            if child_value not in node_map:
                node_map[child_value] = TreeNode(child_value)

            # Attach child node to parent's left or right branch
            if is_left:
                node_map[parent_value].left = node_map[child_value]
            else:
                node_map[parent_value].right = node_map[child_value]

            # Mark child as a child in the set
            children.add(child_value)

        # Find and return the root node
        for node in node_map.values():
            if node.val not in children:
                return node  # Root node found

        return None  # Should not occur according to problem statement
```
