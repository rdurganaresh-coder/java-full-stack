# Problem: Root Equals Sum of Children
# Approach: Simple one liner solution with explanation(Python3).
# Source: https://leetcode.com/problems/root-equals-sum-of-children/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for a binary tree node.

class Solution2236_RootEqualsSumOfChildren_Approach3:
    def checkTree(self, root: Optional[TreeNode]) -> bool:
        return root.left.val + root.right.val == root.val
