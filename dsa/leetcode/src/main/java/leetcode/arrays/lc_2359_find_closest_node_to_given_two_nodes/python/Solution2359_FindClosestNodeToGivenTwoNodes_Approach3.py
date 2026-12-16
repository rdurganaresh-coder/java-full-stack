# Problem: Find Closest Node to Given Two Nodes
# Approach: python 3  ||  11 lines, dfs  ||  T/S:  86% / 95%
# Source: https://leetcode.com/problems/find-closest-node-to-given-two-nodes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2359_FindClosestNodeToGivenTwoNodes_Approach3:
    def closestMeetingNode(self, edges: List[int], n1: int, n2: int) -> int:

        def dfs(node):
            dist, res = 0, [-1]*len(edges)
            while node != -1 and res[node] == -1:
                res[node], node = dist, edges[node]
                dist += 1
            return res


        ans = (inf,-1)
        for i, (d1,d2) in enumerate(zip(dfs(n1),dfs(n2))):
            if d1 == -1 or d2 == -1: continue
            ans = min(ans,(max(d1, d2),i))

        return ans[1]
