# Problem: Average of Levels in Binary Tree
# Approach: [Using BFS🔥] | Easiest Solution and Code🌲📊 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/average-of-levels-in-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class Solution0637_AverageOfLevelsInBinaryTree_Approach1:
    def averageOfLevels(self, root: Optional[TreeNode]) -> List[float]:
        if not root: return []
        res, queue = [], deque([root])

        while queue:
            level_sum = 0
            count = len(queue)

            for _ in range(count):
                node = queue.popleft()
                level_sum += node.val
                if node.left: queue.append(node.left)
                if node.right: queue.append(node.right)

            res.append(level_sum / count)

        return res
