# Problem: Kth Smallest Element in a BST
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/kth-smallest-element-in-a-bst/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution0230_KthSmallestElementInABst_Approach3:
    def __init__(self):
        self.count = 0 # Counter for visited nodes

    def kthSmallest(self, root: TreeNode, k: int) -> int:
        result = self.helper(root, k)
        return result.val if result else 0 # Return value or 0 if not found

    def helper(self, node: TreeNode, k: int) -> TreeNode:
        if not node:
            return None

        # Traverse left subtree
        left = self.helper(node.left, k)
        if left:
            return left # If found in left subtree

        self.count += 1 # Increment count for current node
        if self.count == k:
            return node # Found k-th smallest

        # Traverse right subtree
        return self.helper(node.right, k)
