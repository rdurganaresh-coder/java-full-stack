# Problem: Average of Levels in Binary Tree
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/average-of-levels-in-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0637_AverageOfLevelsInBinaryTree_Approach3:
    def averageOfLevels(self, r: Optional[TreeNode]) -> List[float]:
        return [sum(n.val for n in q)/len(q) for q in takewhile(bool,accumulate(count(),
            lambda q,_:[c for n in q for c in (n.left,n.right) if c],initial=[r]))]
