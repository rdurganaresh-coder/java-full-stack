# Problem: Find Subtree Sizes After Changes
# Approach: God is Great 531
# Source: https://leetcode.com/problems/find-subtree-sizes-after-changes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3331_FindSubtreeSizesAfterChanges_Approach2:
    def findSubtreeSizes(self, parent: List[int], s: str) -> List[int]:

        def dfs(i: int)-> None:

            ch = s[i]

            if ch in ancestor: prev = ancestor[ch]
            else: prev = None

            ancestor[ch] = i

            for node in graph[i]:
                dfs(node)
                ans[parent[node]]+= ans[node]

            ancestor[ch] = prev
            if prev is None: return
            parent[i] = prev

            return 


        ans = [1] * len(s)
        graph, ancestor = defaultdict(list), defaultdict(int)

        for node, par in enumerate(parent):
            graph[par].append(node)

        dfs(0)

        return ans
