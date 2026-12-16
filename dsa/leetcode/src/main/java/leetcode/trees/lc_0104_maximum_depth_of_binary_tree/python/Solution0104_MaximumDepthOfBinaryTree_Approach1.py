# Problem: Maximum Depth of Binary Tree
# Approach: 【Video】DFS and BFS Solution
# Source: https://leetcode.com/problems/maximum-depth-of-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0104_MaximumDepthOfBinaryTree_Approach1:
    def maxDepth(self, root: Optional[TreeNode]) -> int:
        if not root:
            return 0

        return 1 + max(self.maxDepth(root.left), self.maxDepth(root.right))
