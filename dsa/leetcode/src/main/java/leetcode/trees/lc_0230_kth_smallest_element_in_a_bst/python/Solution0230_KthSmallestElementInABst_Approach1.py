# Problem: Kth Smallest Element in a BST
# Approach: [Beats 100%🔥] | Easiest Explanation and Code🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/kth-smallest-element-in-a-bst/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0230_KthSmallestElementInABst_Approach1:
    def kthSmallest(self, root, k):
        self.count = 0
        self.res = None

        def inorder(node):
            if not node or self.res:
                return
            inorder(node.left)
            self.count += 1
            if self.count == k:
                self.res = node
                return
            inorder(node.right)

        inorder(root)
        return self.res.val
