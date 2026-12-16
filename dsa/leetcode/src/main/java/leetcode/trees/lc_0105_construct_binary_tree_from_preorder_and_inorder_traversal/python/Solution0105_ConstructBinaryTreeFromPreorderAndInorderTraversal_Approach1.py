# Problem: Construct Binary Tree from Preorder and Inorder Traversal
# Approach: 【Video】2 solutions with O(n^2) and O(n) time
# Source: https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach1:
    def buildTree(self, preorder: List[int], inorder: List[int]) -> Optional[TreeNode]:

        preorder = deque(preorder)

        def build(preorder, inorder):
            if inorder:
                idx = inorder.index(preorder.popleft())
                root = TreeNode(inorder[idx])

                root.left = build(preorder, inorder[:idx])
                root.right = build(preorder, inorder[idx+1:])

                return root

        return build(preorder, inorder)
