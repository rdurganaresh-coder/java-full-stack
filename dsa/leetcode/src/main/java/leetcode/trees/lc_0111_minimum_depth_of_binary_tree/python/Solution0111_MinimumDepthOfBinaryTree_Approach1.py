# Problem: Minimum Depth of Binary Tree
# Approach: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ ||
# Source: https://leetcode.com/problems/minimum-depth-of-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque
class Solution0111_MinimumDepthOfBinaryTree_Approach1:
    def minDepth(self, root: TreeNode) -> int:
        if not root:
            return 0  # If the tree is empty, return depth 0

        queue = deque([(root, 1)])  # Initialize the queue with the root node and depth 1

        while queue:
            node, depth = queue.popleft()

            # If it's a leaf node, return the current depth
            if not node.left and not node.right:
                return depth

            # Add left and right children to the queue, if they exist
            if node.left:
                queue.append((node.left, depth + 1))
            if node.right:
                queue.append((node.right, depth + 1))
