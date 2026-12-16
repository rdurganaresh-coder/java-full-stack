[← Back to Trees & Tries](../../README.md)

# 🧩 #2265 — Count Nodes Equal to Average of Subtree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the number of nodes where the value of the node is equal to the**average** of the values in its **subtree**_.

**Note:**

  * The **average** of `n` elements is the **sum** of the `n` elements divided by `n` and **rounded down** to the nearest integer.
  * A **subtree** of `root` is a tree consisting of `root` and all of its descendants.



**Example 1:**

![](../java/images/lc_2265_count_nodes_equal_to_average_of_subtree_img1.png)
    
    
    **Input:** root = [4,8,5,0,1,null,6]
    **Output:** 5
    **Explanation:** 
    For the node with value 4: The average of its subtree is (4 + 8 + 5 + 0 + 1 + 6) / 6 = 24 / 6 = 4.
    For the node with value 5: The average of its subtree is (5 + 6) / 2 = 11 / 2 = 5.
    For the node with value 0: The average of its subtree is 0 / 1 = 0.
    For the node with value 1: The average of its subtree is 1 / 1 = 1.
    For the node with value 6: The average of its subtree is 6 / 1 = 6.
    

**Example 2:**

![](../java/images/lc_2265_count_nodes_equal_to_average_of_subtree_img2.png)
    
    
    **Input:** root = [1]
    **Output:** 1
    **Explanation:** For the node with value 1: The average of its subtree is 1 / 1 = 1.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `0 <= Node.val <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2265_CountNodesEqualToAverageOfSubtree_Approach1_test.py`](../../../../../../test/python/trees/lc_2265_count_nodes_equal_to_average_of_subtree/Solution2265_CountNodesEqualToAverageOfSubtree_Approach1_test.py) · [`Solution2265_CountNodesEqualToAverageOfSubtree_Approach2_test.py`](../../../../../../test/python/trees/lc_2265_count_nodes_equal_to_average_of_subtree/Solution2265_CountNodesEqualToAverageOfSubtree_Approach2_test.py)

### 🐍 Python 1: Post-Order Traversal (DFS) || Efficient Solution — [`Solution2265_CountNodesEqualToAverageOfSubtree_Approach1.py`](./Solution2265_CountNodesEqualToAverageOfSubtree_Approach1.py)

#### 📝 Explanation

**Approach: Post-Order Traversal (DFS)**

**Intuition:** To compute the average of a subtree, we need the **sum** and **count** of all nodes in it. A bottom-up (post-order) traversal naturally gives us this — we solve left and right subtrees first, then combine results at the current node.

**Algorithm:**
1. Recursively traverse left and right children.
2. Each recursive call returns `[sum, count]` of that subtree.
3. At the current node, compute `totalSum` and `totalCount`.
4. If `Math.floor(totalSum / totalCount) === node.val`, increment the answer.
5. Return `[totalSum, totalCount]` to the parent.

---

**Sample Run — Example 1: `[4, 8, 5, 0, 1, null, 6]`**

**Tree structure:**

**Post-Order Traversal Table**

We visit nodes in post-order: **Left → Right → Node**

| Step | Node Visited | Left `[sum, cnt]` | Right `[sum, cnt]` | `totalSum` | `totalCnt` | `floor(sum/cnt)` | `node.val` | Match? | `ans` |
|------|-------------|--------------------|---------------------|------------|------------|-------------------|------------|--------|-------|
| 1 | **0** (leaf) | `[0, 0]` | `[0, 0]` | 0 | 1 | 0 | 0 | ✅ | 1 |
| 2 | **1** (leaf) | `[0, 0]` | `[0, 0]` | 1 | 1 | 1 | 1 | ✅ | 2 |
| 3 | **8** | `[0, 1]` (from 0) | `[1, 1]` (from 1) | 0+1+8 = **9** | 1+1+1 = **3** | 3 | 8 | ❌ | 2 |
| 4 | **6** (leaf) | `[0, 0]` | `[0, 0]` | 6 | 1 | 6 | 6 | ✅ | 3 |
| 5 | **5** | `[0, 0]` (null) | `[6, 1]` (from 6) | 0+6+5 = **11** | 0+1+1 = **2** | 5 | 5 | ✅ | 4 |
| 6 | **4** (root) | `[9, 3]` (from 8) | `[11, 2]` (from 5) | 9+11+4 = **24** | 3+2+1 = **6** | 4 | 4 | ✅ | 5 |

**Final Answer: **5** ✅**

---

**Recursion Call Stack Visualization**

---

**Sample Run — Example 2: `[1]`**

| Step | Node | Left | Right | `totalSum` | `totalCnt` | `floor(sum/cnt)` | `node.val` | Match? | `ans` |
|------|------|------|-------|------------|------------|-------------------|------------|--------|-------|
| 1 | **1** | `[0,0]` | `[0,0]` | 1 | 1 | 1 | 1 | ✅ | 1 |

**Final Answer: 1** ✅

---

**💻 Code**

---

**Summary**

- **Post-order** (bottom-up) ensures children are fully resolved before the parent.
- Each node returns a `[sum, count]` pair — carrying two values up avoids redundant traversals.
- **Time:** `O(n)` | **Space:** `O(h)` — optimal since every node is visited exactly once.

_Explanation source: [original post](https://leetcode.com/problems/count-nodes-equal-to-average-of-subtree/solutions/8512786/)_

```python
class Solution2265_CountNodesEqualToAverageOfSubtree_Approach1:
    def averageOfSubtree(self, root: Optional[TreeNode]) -> int:
        self.ans = 0
        def dfs(node):
            if not node:
                return 0, 0
            left_sum, left_cnt = dfs(node.left)
            right_sum, right_cnt = dfs(node.right)
            total_sum = left_sum + right_sum + node.val
            total_cnt = left_cnt + right_cnt + 1
            if total_sum // total_cnt == node.val:
                self.ans += 1
            return total_sum, total_cnt
        dfs(root)
        return self.ans
```

### 🐍 Python 2: ᯓ★ Pookie POTD! • Animated  ⚡︎ dry run of Postorder DFS • Tracking subtree sum, count! ✈︎ — [`Solution2265_CountNodesEqualToAverageOfSubtree_Approach2.py`](./Solution2265_CountNodesEqualToAverageOfSubtree_Approach2.py)

#### 📝 Explanation

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

For every node, we need two things from its subtree:

- Sum of all values
- Number of nodes

Once we know these two values, the average is simply:

The easiest way to compute this is **postorder traversal** first calculate the left and right subtrees, then calculate the current node.

**⧉ Approach**

**Step 1 : Traverse the Tree Using Postorder DFS**

We need the children's results **before** we can process the current node, so we recurse into the left and right subtrees first.

**Step 2 : Combine What the Children Return**

For every node:

**Step 3 : Check the Average at This Node**

If yes, increment the answer.

**Step 4 : Pass the Result Up**

Return `{curSum, curCount}` to the parent, so it can be combined the same way one level up.

---
**ᯓ★ Complexity**

**Time complexity:**

**Space complexity:**

---

***If you found this article helpful!***

***follow for more articles!***

_Explanation source: [original post](https://leetcode.com/problems/count-nodes-equal-to-average-of-subtree/solutions/8512870/)_

```python
class Solution2265_CountNodesEqualToAverageOfSubtree_Approach2:
    def averageOfSubtree(self, root):
        self.count = 0

        def trav(node):
            if node is None:
                return (0, 0)

            leftSum, leftCount = trav(node.left)
            rightSum, rightCount = trav(node.right)

            subtreeSum = leftSum + rightSum + node.val
            subtreeCount = leftCount + rightCount + 1

            if subtreeSum // subtreeCount == node.val:
                self.count += 1

            return (subtreeSum, subtreeCount)

        trav(root)
        return self.count
```
