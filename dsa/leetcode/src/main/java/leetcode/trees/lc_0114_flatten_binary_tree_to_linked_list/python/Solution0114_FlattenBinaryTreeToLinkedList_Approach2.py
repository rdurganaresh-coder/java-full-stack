# Problem: Flatten Binary Tree to Linked List
# Approach: [Beats 100% 🔥] | Beginner Friendly Explanation🚀| Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/flatten-binary-tree-to-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0114_FlattenBinaryTreeToLinkedList_Approach2:
    def flatten(self, root: Optional[TreeNode]) -> None:
        self.q = []

        def preorder(node):
            if not node:
                return
            self.q.append(node)
            preorder(node.left)
            preorder(node.right)

        preorder(root)
        if self.q:
            self.q.pop(0)  # root will be reused
        while self.q:
            root.right = self.q.pop(0)
            root.left = None
            root = root.right
