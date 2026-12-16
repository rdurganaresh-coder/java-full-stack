# Problem: Binary Tree Level Order Traversal II
# Approach: [Beats 92%🔥] | Using BFS🌳⬇️ | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/binary-tree-level-order-traversal-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class Solution0107_BinaryTreeLevelOrderTraversalIi:
    def levelOrderBottom(self, root: Optional[TreeNode]) -> List[List[int]]:
        if not root: return []
        res = deque()
        queue = deque([root])

        while queue:
            level = []
            for _ in range(len(queue)):
                node = queue.popleft()
                level.append(node.val)
                if node.left: queue.append(node.left)
                if node.right: queue.append(node.right)
            res.appendleft(level)

        return list(res)
