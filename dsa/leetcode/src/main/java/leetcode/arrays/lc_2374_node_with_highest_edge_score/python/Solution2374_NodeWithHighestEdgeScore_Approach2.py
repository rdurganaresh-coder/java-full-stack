# Problem: Node With Highest Edge Score
# Approach: Simple Approch with Beats 96.06%
# Source: https://leetcode.com/problems/node-with-highest-edge-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2374_NodeWithHighestEdgeScore_Approach2:
    def edgeScore(self, edges: List[int]) -> int:
        ans=[0]*(len(edges))
        for i in range(len(edges)):
            ans[edges[i]]+=i
        maxi=max(ans)
        return ans.index(maxi)
