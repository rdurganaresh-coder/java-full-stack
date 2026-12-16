# Problem: Convert BST to Greater Tree
# Approach: Best Solution for Trees 🚀 in C++, Python and Java || 100% working
# Source: https://leetcode.com/problems/convert-bst-to-greater-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0538_ConvertBstToGreaterTree_Approach1:
    def __init__(self):
        self.curr = 0
    def convertBST(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        if not root:
            return None
        root.right = self.convertBST(root.right)
        self.curr += root.val
        root.val = self.curr
        root.left = self.convertBST(root.left)
        return root
