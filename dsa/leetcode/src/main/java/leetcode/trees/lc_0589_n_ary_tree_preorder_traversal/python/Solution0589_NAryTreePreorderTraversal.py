# Problem: N-ary Tree Preorder Traversal
# Approach: Depth First Search | Easy Solution | Beats 100% | Python | Java | O(n)
# Source: https://leetcode.com/problems/n-ary-tree-preorder-traversal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0589_NAryTreePreorderTraversal:    
    def get_preorder(self, n, arr):
        if not n:
            return


        arr.append(n.val)


        for child in n.children:
            self.get_preorder(child, arr)


    def preorder(self, root: 'Node') -> List[int]:
        arr = []
        self.get_preorder(root, arr)
        return arr
