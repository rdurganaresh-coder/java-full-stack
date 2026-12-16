# Problem: Binary Tree Level Order Traversal
# Approach: 【Video】BFS solution
# Source: https://leetcode.com/problems/binary-tree-level-order-traversal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0102_BinaryTreeLevelOrderTraversal_Approach1:
    def levelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        res = []

        if not root:
            return res

        q = collections.deque()
        q.append(root)

        while q:
            same_level = []

            for _ in range(len(q)):
                node = q.popleft()
                same_level.append(node.val)

                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)

            res.append(same_level)

        return res
