# Problem: Binary Tree Right Side View
# Approach: 【Video】BFS & DFS Solution
# Source: https://leetcode.com/problems/binary-tree-right-side-view/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0199_BinaryTreeRightSideView_Approach2:
    def rightSideView(self, root: Optional[TreeNode]) -> List[int]:
        res = []

        q = deque()
        q.append(root)

        while q:
            right_side = None

            for _ in range(len(q)):
                node = q.popleft()
                if node:
                    right_side = node
                    q.append(node.left)
                    q.append(node.right)

            if right_side:
                res.append(right_side.val)

        return res
