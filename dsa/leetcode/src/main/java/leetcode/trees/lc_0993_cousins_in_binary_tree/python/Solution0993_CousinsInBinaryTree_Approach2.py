# Problem: Cousins in Binary Tree
# Approach: [Beats 100% 🔥] | Easiest Explanation and Code🌳 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/cousins-in-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0993_CousinsInBinaryTree_Approach2:
    def isCousins(self, root: TreeNode, x: int, y: int) -> bool:
        def findLevelAndParent(node, parent, val, level):
            if not node:
                return None
            if node.val == val:
                return (level, parent)
            return findLevelAndParent(node.left, node, val, level + 1) or \
                   findLevelAndParent(node.right, node, val, level + 1)

        x_level, x_parent = findLevelAndParent(root, None, x, 0)
        y_level, y_parent = findLevelAndParent(root, None, y, 0)
        return x_level == y_level and x_parent != y_parent
