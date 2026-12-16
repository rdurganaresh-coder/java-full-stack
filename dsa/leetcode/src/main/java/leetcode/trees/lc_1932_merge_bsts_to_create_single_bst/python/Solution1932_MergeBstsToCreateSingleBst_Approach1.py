# Problem: Merge BSTs to Create Single BST
# Approach: Merge BSTs to Create Single BST — Tree Merging & BST Validation Optimization.
# Source: https://leetcode.com/problems/merge-bsts-to-create-single-bst/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict

class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution1932_MergeBstsToCreateSingleBst_Approach1:
    def canMerge(self, trees: list[TreeNode]) -> TreeNode:
        root_map = {tree.val: tree for tree in trees}  # Map each tree root by its value
        leaf_map = defaultdict(int)  # Track leaf nodes and their values
        used_roots = set()  # Track which roots have been merged

        # Fill the leaf_map with the values of the leaf nodes
        for tree in trees:
            if tree.left:
                leaf_map[tree.left.val] += 1
            if tree.right:
                leaf_map[tree.right.val] += 1

        def merge_into_tree(node):
            """ Helper to merge a tree into the current one based on matching leaves and roots. """
            if not node:
                return node
            if node.left and node.left.val in root_map and node.left.val not in used_roots:
                used_roots.add(node.left.val)
                node.left = root_map[node.left.val]
                merge_into_tree(node.left)
            if node.right and node.right.val in root_map and node.right.val not in used_roots:
                used_roots.add(node.right.val)
                node.right = root_map[node.right.val]
                merge_into_tree(node.right)
            return node

        def is_valid_bst(node, min_val, max_val):
            """ Validate the tree to ensure it's still a valid BST. """
            if not node:
                return True
            if not (min_val < node.val < max_val):
                return False
            return (is_valid_bst(node.left, min_val, node.val) and
                    is_valid_bst(node.right, node.val, max_val))

        # Find the root that has no corresponding leaf in any other tree
        root = None
        for tree in trees:
            if leaf_map[tree.val] == 0:  # If this root is not a leaf in any other tree
                if root:
                    return None  # If more than one tree has this condition, return None
                root = tree

        if not root:
            return None  # No valid starting root

        # Perform merging
        merge_into_tree(root)

        # Check if all roots were merged
        if len(used_roots) != len(trees) - 1:
            return None

        # Validate if the final tree is a valid BST
        return root if is_valid_bst(root, float('-inf'), float('inf')) else None
