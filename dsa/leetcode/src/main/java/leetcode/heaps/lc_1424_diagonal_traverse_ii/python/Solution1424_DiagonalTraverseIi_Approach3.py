# Problem: Diagonal Traverse II
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/diagonal-traverse-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1424_DiagonalTraverseIi_Approach3:
    def findDiagonalOrder(self, a: List[List[int]]) -> List[int]:
        return [v for _,_,v in sorted((i+j,j,v) for i,r in enumerate(a) for j,v in enumerate(r))]
