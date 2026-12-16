# Problem: Leaf-Similar Trees
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/leaf-similar-trees/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0872_LeafSimilarTrees_Approach1:
    def leafSimilar(self, root1, root2):
        def dfs(node):
            if node:
                if not node.left and not node.right:
                    yield node.val
                yield from dfs(node.left)
                yield from dfs(node.right)

        return list(dfs(root1)) == list(dfs(root2))
