[← Back to Trees & Tries](../../README.md)

# 🧩 #1022 — Sum of Root To Leaf Binary Numbers (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree where each node has a value `0` or `1`. Each root-to-leaf path represents a binary number starting with the most significant bit.

  * For example, if the path is `0 -> 1 -> 1 -> 0 -> 1`, then this could represent `01101` in binary, which is `13`.



For all leaves in the tree, consider the numbers represented by the path from the root to that leaf. Return _the sum of these numbers_.

The test cases are generated so that the answer fits in a **32-bits** integer.

**Example 1:**

![](../java/images/lc_1022_sum_of_root_to_leaf_binary_numbers_img1.png)
    
    
    **Input:** root = [1,0,1,0,1,0,1]
    **Output:** 22
    **Explanation:**(100) + (101) + (110) + (111) = 4 + 5 + 6 + 7 = 22
    

**Example 2:**
    
    
    **Input:** root = [0]
    **Output:** 0
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `Node.val` is `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1022_SumOfRootToLeafBinaryNumbers_Approach1_test.py`](../../../../../../test/python/trees/lc_1022_sum_of_root_to_leaf_binary_numbers/Solution1022_SumOfRootToLeafBinaryNumbers_Approach1_test.py) · [`Solution1022_SumOfRootToLeafBinaryNumbers_Approach2_test.py`](../../../../../../test/python/trees/lc_1022_sum_of_root_to_leaf_binary_numbers/Solution1022_SumOfRootToLeafBinaryNumbers_Approach2_test.py)

### 🐍 Python 1: 🔥Naruto Beats 100% | See It In Action | Video🔥 — [`Solution1022_SumOfRootToLeafBinaryNumbers_Approach1.py`](./Solution1022_SumOfRootToLeafBinaryNumbers_Approach1.py)

#### 📝 Explanation

**[SEE IT VISUALLY](https://code-crusaders-leetcode.vercel.app/potd/1022-sum-root-to-leaf-binary-numbers)🔥🔗**

 [potd/1022-sum-root-to-leaf-binary-numbers](https://code-crusaders-leetcode.vercel.app/potd/1022-sum-root-to-leaf-binary-numbers)🔗👆

**Explained Simply 👇**

---

**1022. Sum of Root To Leaf Binary Numbers**

---

**Problem Understanding**

You’re given a binary tree.

Each node has value:

Every root → leaf path forms a **binary number**.

You must:

1. Convert each root → leaf path into a decimal number.
2. Add all of them.
3. Return the total sum.

---

**Key Idea**

When moving down the tree:

If current number = `curr`
Next node value = `bit`

We update:

Because:

Appending a binary digit = multiply by 2 and add the digit.

Example:

That’s exactly what we do while going down the tree.

---

**Approach**

We use **DFS (Depth First Search)**.

At each node:

1. Update current number.
2. If it is a leaf → return current number.
3. Otherwise → return left sum + right sum.

---

**Why DFS?**

Because we need to explore every root → leaf path.

> "Naruto: So we go deep till the end of one path first? 🌪️"
> "Kakashi: Exactly. One full path. Then the next."

---

**Step-by-Step Flow**

Suppose tree is:

Paths:

Sum:

> "Naruto: Each path is like forming a secret code scroll 🌀"

---

**Complexity**

Time Complexity:

(visit every node once)

Space Complexity:

(recursion stack height)

Worst case: O(n)
Balanced tree: O(log n)

---

**Recap**

* Start with number = 0
* Move down the tree
* Shift left (×2)
* Add node value
* If leaf → add to answer
* Return total

> "Naruto: So we build the number while walking down the path? ⚡"
> "Sasuke: Yes. No strings. Just logic."

**PLEASE UPVOTE IF IT HELPED 😊👍**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/solutions/7604274/)_

```python
class Solution1022_SumOfRootToLeafBinaryNumbers_Approach1:
    def sumRootToLeaf(self, root):

        def dfs(node, current):
            if not node:
                return 0

            # Build binary number
            current = current * 2 + node.val

            # If leaf node
            if not node.left and not node.right:
                return current

            # Return sum of left and right subtree
            return dfs(node.left, current) + dfs(node.right, current)

        return dfs(root, 0)
```

### 🐍 Python 2: Python3 ||  dfs  || T/S: 99% / 79% — [`Solution1022_SumOfRootToLeafBinaryNumbers_Approach2.py`](./Solution1022_SumOfRootToLeafBinaryNumbers_Approach2.py)

#### 📝 Explanation

[https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/submissions/1929065885/](https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/submissions/1929065885/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*H*), in which *N* ~ the number of nodes, and *H* ~ the height of the tree.

_Explanation source: [original post](https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/solutions/7603871/)_

```python
class Solution1022_SumOfRootToLeafBinaryNumbers_Approach2:
    def sumRootToLeaf(self, root: TreeNode) -> int:

        def dfs(node: TreeNode, n = 0)-> None:
            if not node: return

            n = 2 * n + node.val
            if not node.left and not node.right:
                self.ans+= n
                return

            dfs(node.left , n)
            dfs(node.right, n)
            return


        self.ans = 0
        dfs(root)
        return self.ans
```
