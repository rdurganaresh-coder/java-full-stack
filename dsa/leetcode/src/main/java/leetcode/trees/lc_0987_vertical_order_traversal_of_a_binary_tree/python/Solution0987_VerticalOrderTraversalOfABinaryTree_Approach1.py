# Problem: Vertical Order Traversal of a Binary Tree
# Approach: [Beats 99.53% 🔥] | Easy Explanation and Code using DFS | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict

class Solution0987_VerticalOrderTraversalOfABinaryTree_Approach1:
    def verticalTraversal(self, root):
        nodes = []

        def dfs(node, row, col):
            if not node:
                return
            nodes.append((col, row, node.val))
            dfs(node.left, row + 1, col - 1)
            dfs(node.right, row + 1, col + 1)

        dfs(root, 0, 0)
        nodes.sort()

        res = []
        prev_col = float('-inf')

        for col, row, val in nodes:
            if col != prev_col:
                res.append([])
                prev_col = col
            res[-1].append(val)

        return res
