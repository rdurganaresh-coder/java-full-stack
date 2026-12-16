[← Back to Trees & Tries](../../README.md)

# 🧩 #1261 — Find Elements in a Contaminated Binary Tree (Python)

## 📖 Problem Statement

Given a binary tree with the following rules:

  1. `root.val == 0`
  2. For any `treeNode`: 
     1. If `treeNode.val` has a value `x` and `treeNode.left != null`, then `treeNode.left.val == 2 * x + 1`
     2. If `treeNode.val` has a value `x` and `treeNode.right != null`, then `treeNode.right.val == 2 * x + 2`



Now the binary tree is contaminated, which means all `treeNode.val` have been changed to `-1`.

Implement the `FindElements` class:

  * `FindElements(TreeNode* root)` Initializes the object with a contaminated binary tree and recovers it.
  * `bool find(int target)` Returns `true` if the `target` value exists in the recovered binary tree.



**Example 1:**

![](../java/images/lc_1261_find_elements_in_a_contaminated_binary_tree_img1.jpg)
    
    
    **Input**
    ["FindElements","find","find"]
    [[[-1,null,-1]],[1],[2]]
    **Output**
    [null,false,true]
    **Explanation**
    FindElements findElements = new FindElements([-1,null,-1]); 
    findElements.find(1); // return False 
    findElements.find(2); // return True 

**Example 2:**

![](../java/images/lc_1261_find_elements_in_a_contaminated_binary_tree_img2.jpg)
    
    
    **Input**
    ["FindElements","find","find","find"]
    [[[-1,-1,-1,-1,-1]],[1],[3],[5]]
    **Output**
    [null,true,true,false]
    **Explanation**
    FindElements findElements = new FindElements([-1,-1,-1,-1,-1]);
    findElements.find(1); // return True
    findElements.find(3); // return True
    findElements.find(5); // return False

**Example 3:**

![](../java/images/lc_1261_find_elements_in_a_contaminated_binary_tree_img3.jpg)
    
    
    **Input**
    ["FindElements","find","find","find","find"]
    [[[-1,null,-1,-1,null,-1]],[2],[3],[4],[5]]
    **Output**
    [null,true,false,false,true]
    **Explanation**
    FindElements findElements = new FindElements([-1,null,-1,-1,null,-1]);
    findElements.find(2); // return True
    findElements.find(3); // return False
    findElements.find(4); // return False
    findElements.find(5); // return True
    

**Constraints:**

  * `TreeNode.val == -1`
  * The height of the binary tree is less than or equal to `20`
  * The total number of nodes is between `[1, 10^4]`
  * Total calls of `find()` is between `[1, 10^4]`
  * `0 <= target <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_1261_find_elements_in_a_contaminated_binary_tree/Solution1261_FindElementsInAContaminatedBinaryTree_Approach1_test.py) · [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_1261_find_elements_in_a_contaminated_binary_tree/Solution1261_FindElementsInAContaminatedBinaryTree_Approach2_test.py) · [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach3_test.py`](../../../../../../test/python/trees/lc_1261_find_elements_in_a_contaminated_binary_tree/Solution1261_FindElementsInAContaminatedBinaryTree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach1.py`](./Solution1261_FindElementsInAContaminatedBinaryTree_Approach1.py)

```python
class FindElements:
    def __init__(self, root: TreeNode):
        self.seen = set()
        self.dfs(root, 0)

    def find(self, target: int) -> bool:
        return target in self.seen

    def dfs(self, current_node, current_value):
        if current_node is None:
            return
        # visit current node by adding its value to seen
        self.seen.add(current_value)
        self.dfs(current_node.left, current_value * 2 + 1)
        self.dfs(current_node.right, current_value * 2 + 2)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach2.py`](./Solution1261_FindElementsInAContaminatedBinaryTree_Approach2.py)

```python
class FindElements:

    def __init__(self, root: TreeNode):
        self.seen = set()
        self.bfs(root)

    def find(self, target: int) -> bool:
        return target in self.seen

    def bfs(self, root: TreeNode) -> None:
        queue = [root]
        root.val = 0

        while queue:
            current_node = queue.pop(0)
            # visit current_node by adding its recovered value to the set
            self.seen.add(current_node.val)
            if current_node.left:
                current_node.left.val = current_node.val * 2 + 1
                queue.append(current_node.left)
            if current_node.right:
                current_node.right.val = current_node.val * 2 + 2
                queue.append(current_node.right)
```

### 🐍 Python 3: Beats 100% | Efficient Binary Tree Recovery | Bit Manipulation & Set Storage 🌳 — [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach3.py`](./Solution1261_FindElementsInAContaminatedBinaryTree_Approach3.py)

#### 📝 Explanation

**Youtube**

---

**🚀 **Beats 100% | Efficient Binary Tree Recovery | Bit Manipulation & Set Storage 🌳**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

Given a corrupted binary tree where all node values are initialized to `-1`, recover the tree such that:
- The root node is set to `0`.
- Left child = `2 * parent + 1`.
- Right child = `2 * parent + 2`.

Implement a class `FindElements` with the following methods:
- **Constructor:** Recovers the tree by traversing and recalculating all node values.
- **`find(target)`:** Returns `true` if the target value is present in the recovered tree.

---

**Approach Overview**

- **Recovery:**
  Recursively set each node's value using the given rules.
  Store all recovered values in a data structure (`BitSet`, `set`, etc.) for fast lookup.

- **Finding Values:**
  Directly check if a target exists in the recovered data structure.

---

**Why This Approach?**

1. **Guaranteed Correctness:**
   The recovery rules ensure each node value is unique and correctly calculated.

2. **Efficient Lookup:**
   Using `BitSet` or `set` allows `O(1)` lookup time for the `find` method.

3. **Optimal Time Complexity:**
   - Tree recovery takes `O(n)` time, where `n` is the number of nodes in the tree.
   - Each `find` operation takes `O(1)` time.

---

**Complexity Analysis**

- **Time Complexity:**
  - `O(n)` for recovery (traverse all nodes once).
  - `O(1)` for each `find` operation.

- **Space Complexity:**
  - `O(n)` for storing all recovered node values.

---

**📝 Code Implementations**

---

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python3 Solution**

---

**🔴 JavaScript Solution**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/find-elements-in-a-contaminated-binary-tree/solutions/6449454/)_

```python
class FindElements:
    def __init__(self, root):
        self.recoveredValues = set()
        root.val = 0
        self.recoverTree(root)

    def recoverTree(self, root):
        if not root:
            return
        self.recoveredValues.add(root.val)
        if root.left:
            root.left.val = 2 * root.val + 1
            self.recoverTree(root.left)
        if root.right:
            root.right.val = 2 * root.val + 2
            self.recoverTree(root.right)

    def find(self, target):
        return target in self.recoveredValues
```
