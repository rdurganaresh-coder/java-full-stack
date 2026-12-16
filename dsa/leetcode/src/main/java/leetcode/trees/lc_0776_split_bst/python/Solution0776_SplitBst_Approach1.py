# Problem: Split BST
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/split-bst/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0776_SplitBst_Approach1:
    def splitBST(
        self, root: Optional[TreeNode], target: int
    ) -> List[Optional[TreeNode]]:
        # Base case: if root is None, return two None values

        if not root:
            return [None, None]

        # If root's value is greater than target,
        # recursively split left subtree
        if root.val > target:
            left = self.splitBST(root.left, target)

            # Attach the right part of the split to root's left subtree
            root.left = left[1]
            return [left[0], root]

        # Otherwise, recursively split right subtree
        else:
            right = self.splitBST(root.right, target)
            # Attach the left part of the split to root's right subtree
            root.right = right[0]
            return [root, right[1]]
