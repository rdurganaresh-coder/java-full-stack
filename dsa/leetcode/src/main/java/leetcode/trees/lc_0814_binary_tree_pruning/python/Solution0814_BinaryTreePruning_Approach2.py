# Problem: Binary Tree Pruning
# Approach: Python | Recursive Postorder
# Source: https://leetcode.com/problems/binary-tree-pruning/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0814_BinaryTreePruning_Approach2:

    def pruneTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:

        if root is None:

            return None


        if self.pruneTree(root.left) is None:

            root.left = None

        if self.pruneTree(root.right) is None:

            root.right = None


        if root.val != 1 and root.left is None and root.right is None:

            root = None


        return root
