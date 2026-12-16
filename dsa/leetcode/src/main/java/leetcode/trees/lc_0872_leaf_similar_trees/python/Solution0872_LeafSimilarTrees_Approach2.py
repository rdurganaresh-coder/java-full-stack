# Problem: Leaf-Similar Trees
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/leaf-similar-trees/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0872_LeafSimilarTrees_Approach2:
    def leafSimilar(self, r1: Optional[TreeNode], r2: Optional[TreeNode]) -> bool:
        return (f:=lambda n:f(n.left)+f(n.right) or [n.val] if n else [])(r1)==f(r2)
