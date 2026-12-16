# Problem: Binary Tree Pruning
# Approach: 🌴Binary Tree Pruning | Postorder DFS Explained with Visualization
# Source: https://leetcode.com/problems/binary-tree-pruning/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0814_BinaryTreePruning_Approach1:
    def pruneTree(self, root):
        if root is None:
            return None

        root.left = self.pruneTree(root.left)
        root.right = self.pruneTree(root.right)

        if (root.val == 0 and
            root.left is None and
            root.right is None):
            return None

        return root
