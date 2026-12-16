# Problem: Maximum Binary Tree II
# Approach: Python 3 Solution | Beats 100% | Easy to Understand and Intuitive 
# Source: https://leetcode.com/problems/maximum-binary-tree-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0998_MaximumBinaryTreeIi_Approach2:
    def insertIntoMaxTree(self, root: Optional[TreeNode], val: int) -> Optional[TreeNode]:
        newNode = TreeNode(val)

        if val>root.val:
            newNode.left = root
            return newNode

        curr = root

        while curr.right and curr.right.val>val:
            curr=curr.right
        newNode.left = curr.right
        curr.right = newNode

        return root
