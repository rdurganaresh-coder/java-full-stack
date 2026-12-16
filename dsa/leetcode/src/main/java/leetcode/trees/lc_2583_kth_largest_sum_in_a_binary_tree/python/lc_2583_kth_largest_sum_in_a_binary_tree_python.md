[← Back to Trees & Tries](../../README.md)

# 🧩 #2583 — Kth Largest Sum in a Binary Tree (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree and a positive integer `k`.

The **level sum** in the tree is the sum of the values of the nodes that are on the **same** level.

Return _the_`k^th` _**largest** level sum in the tree (not necessarily distinct)_. If there are fewer than `k` levels in the tree, return `-1`.

**Note** that two nodes are on the same level if they have the same distance from the root.

**Example 1:**

![](../java/images/lc_2583_kth_largest_sum_in_a_binary_tree_img1.png)
    
    
    **Input:** root = [5,8,9,2,1,3,7,4,6], k = 2
    **Output:** 13
    **Explanation:** The level sums are the following:
    - Level 1: 5.
    - Level 2: 8 + 9 = 17.
    - Level 3: 2 + 1 + 3 + 7 = 13.
    - Level 4: 4 + 6 = 10.
    The 2^nd largest level sum is 13.
    

**Example 2:**

![](../java/images/lc_2583_kth_largest_sum_in_a_binary_tree_img2.png)
    
    
    **Input:** root = [1,2,null,3], k = 1
    **Output:** 3
    **Explanation:** The largest level sum is 3.
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `2 <= n <= 10^5`
  * `1 <= Node.val <= 10^6`
  * `1 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2583_KthLargestSumInABinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_2583_kth_largest_sum_in_a_binary_tree/Solution2583_KthLargestSumInABinaryTree_Approach1_test.py) · [`Solution2583_KthLargestSumInABinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_2583_kth_largest_sum_in_a_binary_tree/Solution2583_KthLargestSumInABinaryTree_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2583_KthLargestSumInABinaryTree_Approach1.py`](./Solution2583_KthLargestSumInABinaryTree_Approach1.py)

```python
class Solution2583_KthLargestSumInABinaryTree_Approach1:
    def kthLargestLevelSum(self, root: TreeNode, k: int) -> int:
        # max heap
        pq = []
        bfs_queue = deque()
        bfs_queue.append(root)

        while bfs_queue:
            # level order traversal
            size = len(bfs_queue)
            level_sum = 0
            for _ in range(size):
                node = bfs_queue.popleft()
                level_sum += node.val
                if node.left:
                    # add left child
                    bfs_queue.append(node.left)
                if node.right:
                    # add right child
                    bfs_queue.append(node.right)

            # Make sum negative to maintain a max heap
            heapq.heappush(pq, -level_sum)

        if len(pq) < k:
            return -1

        for _ in range(k - 1):
            heapq.heappop(pq)

        # Convert sum back to positive
        return -heapq.heappop(pq)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2583_KthLargestSumInABinaryTree_Approach2.py`](./Solution2583_KthLargestSumInABinaryTree_Approach2.py)

```python
class Solution2583_KthLargestSumInABinaryTree_Approach2:
    def kthLargestLevelSum(self, root, k):
        # min heap of size k
        # at the end, top element is kth largest
        pq = []
        bfs_queue = deque()
        bfs_queue.append(root)

        while bfs_queue:
            # level order traversal
            size = len(bfs_queue)
            sum_val = 0
            for _ in range(size):
                popped_node = bfs_queue.popleft()
                sum_val += popped_node.val
                if popped_node.left is not None:
                    # add left child
                    bfs_queue.append(popped_node.left)
                if popped_node.right is not None:
                    # add right child
                    bfs_queue.append(popped_node.right)

            heapq.heappush(pq, sum_val)
            if len(pq) > k:
                # evict top element
                heapq.heappop(pq)
        if len(pq) < k:
            return -1
        return pq[0]
```
