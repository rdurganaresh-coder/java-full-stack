[← Back to Trees & Tries](../../README.md)

# 🧩 #2471 — Minimum Number of Operations to Sort a Binary Tree by Level (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree with **unique values**.

In one operation, you can choose any two nodes **at the same level** and swap their values.

Return _the minimum number of operations needed to make the values at each level sorted in a**strictly increasing order**_.

The **level** of a node is the number of edges along the path between it and the root node _._

**Example 1:**

![](../java/images/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level_img1.png)
    
    
    **Input:** root = [1,4,3,7,6,8,5,null,null,null,null,9,null,10]
    **Output:** 3
    **Explanation:**
    - Swap 4 and 3. The 2^nd level becomes [3,4].
    - Swap 7 and 5. The 3^rd level becomes [5,6,8,7].
    - Swap 8 and 7. The 3^rd level becomes [5,6,7,8].
    We used 3 operations so return 3.
    It can be proven that 3 is the minimum number of operations needed.
    

**Example 2:**

![](../java/images/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level_img2.png)
    
    
    **Input:** root = [1,3,2,7,6,5,4]
    **Output:** 3
    **Explanation:**
    - Swap 3 and 2. The 2^nd level becomes [2,3].
    - Swap 7 and 4. The 3^rd level becomes [4,6,5,7].
    - Swap 6 and 5. The 3^rd level becomes [4,5,6,7].
    We used 3 operations so return 3.
    It can be proven that 3 is the minimum number of operations needed.
    

**Example 3:**

![](../java/images/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level_img3.png)
    
    
    **Input:** root = [1,2,3,4,5,6]
    **Output:** 0
    **Explanation:** Each level is already sorted in increasing order so return 0.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^5`
  * All the values of the tree are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1_test.py`](../../../../../../test/python/trees/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level/Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1_test.py) · [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2_test.py`](../../../../../../test/python/trees/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level/Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2_test.py) · [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3_test.py`](../../../../../../test/python/trees/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level/Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1.py`](./Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1.py)

```python
class Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1:
    def minimumOperations(self, root: Optional["TreeNode"]) -> int:
        queue = deque([root])
        total_swaps = 0

        # Process tree level by level using BFS
        while queue:
            level_size = len(queue)
            level_values = []

            # Store level values and add children to queue
            for _ in range(level_size):
                node = queue.popleft()
                level_values.append(node.val)

                if node.left:
                    queue.append(node.left)
                if node.right:
                    queue.append(node.right)

            # Add minimum swaps needed for current level
            total_swaps += self._get_min_swaps(level_values)

        return total_swaps

    # Calculate minimum swaps needed to sort an array
    def _get_min_swaps(self, original: list) -> int:
        swaps = 0
        target = sorted(original)

        # Map to track current positions of values
        pos = {val: idx for idx, val in enumerate(original)}

        # For each position, swap until correct value is placed
        for i in range(len(original)):
            if original[i] != target[i]:
                swaps += 1

                # Update position of swapped values
                cur_pos = pos[target[i]]
                pos[original[i]] = cur_pos
                original[cur_pos] = original[i]

        return swaps
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2.py`](./Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2.py)

```python
class Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2:
    # Constants for bit manipulation
    _SHIFT = 20
    _MASK = 0xFFFFF

    def minimumOperations(self, root: Optional["TreeNode"]) -> int:
        queue = deque([root])
        swaps = 0

        # Process tree level by level using BFS
        while queue:
            level_size = len(queue)
            nodes = []

            # Store node values with encoded positions
            for i in range(level_size):
                node = queue.popleft()
                # Encode value and index: high 20 bits = value, low 20 bits = index
                nodes.append((node.val << self._SHIFT) + i)

                if node.left:
                    queue.append(node.left)
                if node.right:
                    queue.append(node.right)

            # Sort nodes by their values (high 20 bits)
            nodes.sort()

            # Count swaps needed to match indices with original positions
            i = 0
            while i < level_size:
                orig_pos = nodes[i] & self._MASK
                if orig_pos != i:
                    # Swap nodes and decrement i to recheck current position
                    nodes[i], nodes[orig_pos] = nodes[orig_pos], nodes[i]
                    swaps += 1
                    i -= 1
                i += 1

        return swaps
```

### 🐍 Python 3: BFS levelwise transversal+compare with sorted or dfs cycle lengths||29 ms Beats 97.95% — [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3.py`](./Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use BFS to perform levelwise transversal.
To count how many swaps by using comparing with sorted array.

2nd approach computes the number of swaps using the following formula
$$
swaps=\sum_{cycle\ in\ G} |cycle|-1
$$
where `|cycle|` is the length for cycle & $G$ is the graph built by edges `(x, idx[x])` given by `id=[0,1,..qz-1]->[idx[x] for x in id ]`
A Math explanation is given. C++ & Python codes are made for the 2nd approach.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn English subtiles if necessary]
1. construct a queue `q` holding `TreeNode*` for BFS
2. push `root` to `q`
3. Initialize `swaps=0`
4. BFS performs while `q` is not empty:
    * let `qz=|q|`
    * let `idx=[0, 1,...,qz-1]`
    * let `arr` contain the values for the nodes on this level
    * Perform the loop:

5.  While performing the level transversal, there are 2 other things to do:

6. For coounting the swaps, it needs

7. return `swaps`
8. A slight version is C-style version instead of queue & vector, C-array is used which is faster.
9. 2nd approach using DFS cycle lengths' formula is also done.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n\log n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
**Code BFS+ compare with sorted||C++ 43 ms Beats 95.31%|| 2nd C style version 29ms Beats 97.95%**

**2nd approach swaps computing using DFS cycle lengths' formula||34ms**

2nd approach deals with with cycle lengths. This approach is more Math. That one is related to the permutation group on `[0,1,..qz-1]`. That one is based on the fact that each permutation is a series of cyclic transformations.

A cyclic transformation can be denoted by $(i_0, i_1,..., i_k)$ which is fn fact $i_0 \to i_1, i_1 \to i_2,\cdots, i_{k-1} \to i_k, i_k\to i_0$. A cyclic transformation  of length k+1 can be performed by k  2-cycles(i.e. swaps).

The length's counting is using DFS.

For better understanding the permuation, let's consider the nodes on 2th level. `arr=[7,6,8,5]`=> `idx=[2,1,3,0]` The permutations are listed by the following

They can be represented by a cyclic transform `(0,2,3)` which has length 3. This cyclic transform of length 3 can be proceeded by 2 swaps `(2,3)` then `(0, 2)` (order cannot be reversed, `2=|cycle|-1=3-1`)
**C++ & Python codes for 2nd approach**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-sort-a-binary-tree-by-level/solutions/6175677/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3:
    def minimumOperations(self, root: Optional[TreeNode]) -> int:
        def dfs(i, idx, viz):
            if viz[i]: return 0
            viz[i]=True
            j=idx[i]
            return 1+dfs(j, idx, viz)

        q=deque()
        q.append(root)
        swaps=0
        while q:
            qz=len(q)
            arr=[0]*qz
            for i in range(qz):
                node=q.popleft()
                arr[i]=node.val
                if node.left: q.append(node.left)
                if node.right: q.append(node.right)
            idx=sorted(range(qz), key = lambda k : arr[k])

            viz=[False]*qz
            for i in range(qz):
                if not viz[i]:
                    swaps+=dfs(i, idx, viz)-1
        return swaps
```
