# Problem: Restore the Array From Adjacent Pairs
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/restore-the-array-from-adjacent-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2:
    def restoreArray(self, adjacentPairs: List[List[int]]) -> List[int]:
        graph = defaultdict(list)

        for x, y in adjacentPairs:
            graph[x].append(y)
            graph[y].append(x)

        root = None
        for num in graph:
            if len(graph[num]) == 1:
                root = num
                break

        curr = root
        ans = [root]
        prev = None

        while len(ans) < len(graph):
            for neighbor in graph[curr]:
                if neighbor != prev:
                    ans.append(neighbor)
                    prev = curr
                    curr = neighbor
                    break

        return ans
