# Problem: Binary Tree Paths
# Approach: 🛣️Beat 100%🧠Simplest!!🔓Binary Tree Secrets Revealed! 💥🔓
# Source: https://leetcode.com/problems/binary-tree-paths/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0257_BinaryTreePaths_Approach2:
    def binaryTreePaths(self, root: Optional[TreeNode]) -> List[str]:
        path = []
        ans = []

        def func(root):
            if not root:
                return
            path.append(str(root.val))
            if not root.left and not root.right:
                ans.append("->".join(path))
            else:
                func(root.left)
                func(root.right)
            path.pop()

        func(root)
        return ans
