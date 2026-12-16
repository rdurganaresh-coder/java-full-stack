# Problem: N-ary Tree Level Order Traversal
# Approach: Breadth First Search | Easy Solution | Beats 93% | Python | Java | O(n)
# Source: https://leetcode.com/problems/n-ary-tree-level-order-traversal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0429_NAryTreeLevelOrderTraversal:
    def levelOrder(self, root: 'Node') -> List[List[int]]:
        lvls = []


        if not root:
            return lvls


        q = deque([root])


        while q:
            l = len(q)
            curr_lvl = []


            for _ in range(l):
                n = q.popleft()
                curr_lvl.append(n.val)


                for child in n.children:
                    q.append(child)


            lvls.append(curr_lvl)


        return lvls
