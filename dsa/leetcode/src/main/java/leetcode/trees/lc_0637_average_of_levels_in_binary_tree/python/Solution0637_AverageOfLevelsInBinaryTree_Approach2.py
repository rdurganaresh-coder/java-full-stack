# Problem: Average of Levels in Binary Tree
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏
# Source: https://leetcode.com/problems/average-of-levels-in-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque
from typing import List, Optional

class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution0637_AverageOfLevelsInBinaryTree_Approach2:
    def averageOfLevels(self, root: Optional[TreeNode]) -> List[float]:
        if not root:
            return []

        result = []
        queue = deque([root])
        while queue:
            level_sum, count = 0, len(queue)
            for _ in range(count):
                node = queue.popleft()
                level_sum += node.val
                if node.left:
                    queue.append(node.left)
                if node.right:
                    queue.append(node.right)
            result.append(level_sum / count)

        return result
