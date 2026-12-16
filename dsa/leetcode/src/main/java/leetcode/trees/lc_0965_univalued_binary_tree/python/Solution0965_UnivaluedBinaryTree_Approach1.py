# Problem: Univalued Binary Tree
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/univalued-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0965_UnivaluedBinaryTree_Approach1(object):
    def isUnivalTree(self, root):
        vals = []

        def dfs(node):
            if node:
                vals.append(node.val)
                dfs(node.left)
                dfs(node.right)

        dfs(root)
        return len(set(vals)) == 1
