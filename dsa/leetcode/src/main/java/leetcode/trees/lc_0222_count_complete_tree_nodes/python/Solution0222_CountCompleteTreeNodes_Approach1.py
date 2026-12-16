# Problem: Count Complete Tree Nodes
# Approach: ✅ Three Simple Lines of Code
# Source: https://leetcode.com/problems/count-complete-tree-nodes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0222_CountCompleteTreeNodes_Approach1:
    def countNodes(self, n: Optional[TreeNode]) -> int:
        l,r,h = n,n,0
        while l and r: l,r,h = l.left,r.right,h+1
        return 2**h-1 if l==r else sum(map(self.countNodes,(n.left,n.right)))+1
