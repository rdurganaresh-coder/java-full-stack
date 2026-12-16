# Problem: Binary Tree Coloring Game
# Approach: O(n) | DFS | Simple
# Source: https://leetcode.com/problems/binary-tree-coloring-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution1145_BinaryTreeColoringGame:
    def btreeGameWinningMove(self, root: TreeNode | None, n: int, x: int) -> bool:
        g = [[] for _ in range(n+1)]

        def buildGraph(node):
            if node.left:
                g[node.val].append(node.left.val)
                g[node.left.val].append(node.val)
                buildGraph(node.left)
            if node.right:
                g[node.val].append(node.right.val)
                g[node.right.val].append(node.val)
                buildGraph(node.right)

        buildGraph(root)

        def nodeCount(node, visited):
            count = 1
            visited.add(node)
            for n in g[node]:
                if n not in visited:
                    count += nodeCount(n, visited)
            return count

        for i in g[x]:
            visited = {x}
            p2 = nodeCount(i, visited)
            p1 = n - p2
            if p2 > p1:
                return True

        return False
