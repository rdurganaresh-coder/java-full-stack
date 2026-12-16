# Problem: Binary Tree Right Side View
# Approach: Detailed BFS Guide | O(n) | C++ and others ✅
# Source: https://leetcode.com/problems/binary-tree-right-side-view/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class Solution0199_BinaryTreeRightSideView_Approach1:
    def rightSideView(self, root):
        if not root:
            return []
        res, q = [], deque([root])

        while q:
            size = len(q)
            for i in range(size):
                node = q.popleft()
                # if last node of this level → visible
                if i == size - 1:
                    res.append(node.val)
                # push children
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
        return res
