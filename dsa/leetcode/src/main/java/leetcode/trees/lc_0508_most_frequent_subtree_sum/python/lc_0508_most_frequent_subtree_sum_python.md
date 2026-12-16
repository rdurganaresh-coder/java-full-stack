[← Back to Trees & Tries](../../README.md)

# 🧩 #508 — Most Frequent Subtree Sum (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return the most frequent **subtree sum**. If there is a tie, return all the values with the highest frequency in any order.

The **subtree sum** of a node is defined as the sum of all the node values formed by the subtree rooted at that node (including the node itself).

**Example 1:**

![](../java/images/lc_0508_most_frequent_subtree_sum_img1.jpg)
    
    
    **Input:** root = [5,2,-3]
    **Output:** [2,-3,4]
    

**Example 2:**

![](../java/images/lc_0508_most_frequent_subtree_sum_img2.jpg)
    
    
    **Input:** root = [5,2,-5]
    **Output:** [2]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-10^5 <= Node.val <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0508_MostFrequentSubtreeSum_Approach1_test.py`](../../../../../../test/python/trees/lc_0508_most_frequent_subtree_sum/Solution0508_MostFrequentSubtreeSum_Approach1_test.py) · [`Solution0508_MostFrequentSubtreeSum_Approach2_test.py`](../../../../../../test/python/trees/lc_0508_most_frequent_subtree_sum/Solution0508_MostFrequentSubtreeSum_Approach2_test.py) · [`Solution0508_MostFrequentSubtreeSum_Approach3_test.py`](../../../../../../test/python/trees/lc_0508_most_frequent_subtree_sum/Solution0508_MostFrequentSubtreeSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0508_MostFrequentSubtreeSum_Approach1.py`](./Solution0508_MostFrequentSubtreeSum_Approach1.py)

```python
class Solution0508_MostFrequentSubtreeSum_Approach1:    
    def findFrequentTreeSum(self, root: Optional[TreeNode]) -> List[int]:
        self.sum_freq = {}
        self.max_freq = 0

        def find_tree_sum(root):
            if not root:
                return 0
            # Current root's tree's sum.
            return root.val + find_tree_sum(root.left) + find_tree_sum(root.right)

        def pre_order_traversal(root):
            if not root:
                return

            # Find current node's tree's sum.
            curr_sum = find_tree_sum(root)
            self.sum_freq[curr_sum] = self.sum_freq.get(curr_sum, 0) + 1
            self.max_freq = max(self.max_freq, self.sum_freq[curr_sum])

            # Iterate on left and right subtrees and find their sums.
            pre_order_traversal(root.left)
            pre_order_traversal(root.right)

        # Traverse on all nodes one by one, and find it's tree's sum.
        pre_order_traversal(root)
        max_freq_sums = []
        for sum in self.sum_freq:
            if self.sum_freq[sum] == self.max_freq:
                max_freq_sums.append(sum)

        return max_freq_sums
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0508_MostFrequentSubtreeSum_Approach2.py`](./Solution0508_MostFrequentSubtreeSum_Approach2.py)

```python
class Solution0508_MostFrequentSubtreeSum_Approach2:    
    def findFrequentTreeSum(self, root: Optional[TreeNode]) -> List[int]:
        self.sum_freq = {}
        self.max_freq = 0

        def sub_tree_sum(root) -> int:
            if not root:
                return 0

            # Get left and right subtree's sum.
            left_subtree_sum = sub_tree_sum(root.left)
            right_subtree_sum = sub_tree_sum(root.right)

            # Use child's tree's sums to get current root's tree's sum
            curr_sum = root.val + left_subtree_sum + right_subtree_sum

            self.sum_freq[curr_sum] = self.sum_freq.get(curr_sum, 0) + 1
            self.max_freq = max(self.max_freq, self.sum_freq[curr_sum])
            return curr_sum

        # Traverse on all nodes one by one, and find it's tree's sum.
        sub_tree_sum(root)
        max_freq_sums = []
        for sum in self.sum_freq:
            if self.sum_freq[sum] == self.max_freq:
                max_freq_sums.append(sum)

        return max_freq_sums
```

### 🐍 Python 3: Post-Order Sums in a Hash Map | C++ Java Python JS — [`Solution0508_MostFrequentSubtreeSum_Approach3.py`](./Solution0508_MostFrequentSubtreeSum_Approach3.py)

#### 📝 Explanation

**Intuition**

**A subtree sum is just the left subtree's sum plus the right subtree's sum plus the node itself.** So a post-order DFS that returns the sum of the subtree it just finished gives every subtree sum in one pass, each built from two numbers the children already returned.

Count each sum in a hash map, then report every sum whose count is the largest.

**Approach**

`abc(x, r)` returns 0 for a null node. Otherwise it gets `a` from the left child and `b` from the right child, increments `x[a + b + r->val]`, and returns that sum. After `abc(x, root)`, find the largest count `mx` (starting at 1, since every sum appears at least once) and collect every sum with that count into `ans`.

For `root = [5,2,-5]`, the leaves give sums 2 and -5, and the root gives `2 + (-5) + 5 = 2`. Sum 2 appears twice, so the answer is **[2]**.

*Can a sum overflow `int`?* No. There are at most `10^4` nodes with values in `[-10^5, 10^5]`, so every sum stays within `10^9` in absolute value.

*How deep does the recursion go?* Up to `10^4` calls on a tree shaped like a chain, which is fine in C++ and Java, and in Python with a raised recursion limit. Node's default stack overflows at that depth, so the JavaScript tab runs the same post-order with an explicit stack.

**Complexity**

- Time complexity: $O(n)$ -- one visit per node, with $O(1)$ average hash map work
- Space complexity: $O(n)$ -- the map of sums, plus the recursion

_Explanation source: [original post](https://leetcode.com/problems/most-frequent-subtree-sum/solutions/8575762/)_

```python
import sys

sys.setrecursionlimit(20000)


class Solution0508_MostFrequentSubtreeSum_Approach3:
    def abc(self, x: Dict[int, int], r: Optional[TreeNode]) -> int:
        if r is None:
            return 0
        a = self.abc(x, r.left)
        b = self.abc(x, r.right)
        x[a + b + r.val] = x.get(a + b + r.val, 0) + 1
        return a + b + r.val

    def findFrequentTreeSum(self, root: Optional[TreeNode]) -> List[int]:
        x = {}
        self.abc(x, root)
        mx = 1
        for c in x.values():
            mx = max(mx, c)
        ans = []
        for s, c in x.items():
            if c == mx:
                ans.append(s)
        return ans
```
