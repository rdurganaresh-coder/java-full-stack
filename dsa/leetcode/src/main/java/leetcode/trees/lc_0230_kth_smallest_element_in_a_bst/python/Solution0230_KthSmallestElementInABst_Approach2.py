# Problem: Kth Smallest Element in a BST
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/kth-smallest-element-in-a-bst/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0230_KthSmallestElementInABst_Approach2:
    def kthSmallest(self, r: Optional[TreeNode], k: int) -> int:
        return (f:=lambda n:n and f(n.left)+[n.val]+f(n.right) or [])(r)[k-1]
