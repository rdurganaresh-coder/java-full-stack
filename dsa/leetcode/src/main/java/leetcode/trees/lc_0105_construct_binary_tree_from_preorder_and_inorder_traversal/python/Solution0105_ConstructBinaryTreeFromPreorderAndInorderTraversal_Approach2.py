# Problem: Construct Binary Tree from Preorder and Inorder Traversal
# Approach: [Beats 95.89%🔥] | Beginner Friendly Solution🚀| Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Python implementation
class Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2:
    def buildTree(self, preorder, inorder):
        idx_map = {val: i for i, val in enumerate(inorder)}
        self.index = 0

        def helper(start, end):
            if start > end:
                return None
            root_val = preorder[self.index]
            self.index += 1
            root = TreeNode(root_val)

            mid = idx_map[root_val]
            root.left = helper(start, mid - 1)
            root.right = helper(mid + 1, end)
            return root

        return helper(0, len(inorder) - 1)
