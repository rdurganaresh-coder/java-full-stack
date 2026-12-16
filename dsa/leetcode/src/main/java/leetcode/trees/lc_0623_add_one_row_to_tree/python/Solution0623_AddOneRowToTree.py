# Problem: Add One Row to Tree
# Approach: 🌴Add One Row to Tree | DFS Recursion, Step-by-Step Tree Visualization
# Source: https://leetcode.com/problems/add-one-row-to-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0623_AddOneRowToTree:
    def addOneRow(self, root, val, depth):
        if depth == 1:
            new_root = TreeNode(val)
            new_root.left = root
            return new_root

        def helper(node, level):
            if node is None:
                return None

            if level == depth - 1:
                left = node.left
                right = node.right

                node.left = TreeNode(val)
                node.right = TreeNode(val)

                node.left.left = left
                node.right.right = right
                return node

            node.left = helper(node.left, level + 1)
            node.right = helper(node.right, level + 1)

            return node

        return helper(root, 1)
