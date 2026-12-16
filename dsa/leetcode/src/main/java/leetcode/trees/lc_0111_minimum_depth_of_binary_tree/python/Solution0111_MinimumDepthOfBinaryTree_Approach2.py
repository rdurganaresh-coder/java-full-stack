# Problem: Minimum Depth of Binary Tree
# Approach: Elegant Python3 Solution 🚀 | Beats 100% 🔥 | Clear Intuition & Explanation
# Source: https://leetcode.com/problems/minimum-depth-of-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0111_MinimumDepthOfBinaryTree_Approach2:
    def minDepth(self, root: Optional[TreeNode]) -> int:
        if not root:
            return 0

        # Initialize the queue with the root node and its depth
        queue = [(root, 1)]

        while queue:
            # Dequeue the first node and its depth
            node, depth = queue.pop(0)

            # If the node is a leaf, return its depth
            if not node.left and not node.right:
                return depth

            # Enqueue the left and right children if they exist
            if node.left:
                queue.append((node.left, depth + 1))
            if node.right:
                queue.append((node.right, depth + 1))
