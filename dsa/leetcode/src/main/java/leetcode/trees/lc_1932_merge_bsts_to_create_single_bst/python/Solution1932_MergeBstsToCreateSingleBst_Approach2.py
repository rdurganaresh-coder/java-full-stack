# Problem: Merge BSTs to Create Single BST
# Approach: Python3 | O(n) | Root Identification, DFS Merge & BST Validation
# Source: https://leetcode.com/problems/merge-bsts-to-create-single-bst/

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
class Solution1932_MergeBstsToCreateSingleBst_Approach2:
    def canMerge(self, trees: List[TreeNode]) -> Optional[TreeNode]:
        leaves = set()
        for tree in trees:
            if tree.left:
                leaves.add(tree.left.val)
            if tree.right:
                leaves.add(tree.right.val)

        start_root = None
        for tree in trees:
            if tree.val not in leaves:
                if start_root is not None:
                    return None
                start_root = tree

        if start_root is None:
            return None

        tree_map = { tree.val : tree for tree in trees if tree.val != start_root.val}

        def merge_tree(root):
            if not root:
                return 

            if not root.left and not root.right and root.val in tree_map:
                matched_tree = tree_map.pop(root.val)
                root.left = matched_tree.left
                root.right = matched_tree.right

            merge_tree(root.left)
            merge_tree(root.right)

        merge_tree(start_root)

        if tree_map:
            return None

        def validate(root , low , high):
            if not root:
                return True

            if not (low < root.val < high):
                return False

            return validate(root.right , root.val , high) and validate(root.left , low , root.val)

        if validate(start_root , float("-inf") , float("inf")):
            return start_root

        return None
