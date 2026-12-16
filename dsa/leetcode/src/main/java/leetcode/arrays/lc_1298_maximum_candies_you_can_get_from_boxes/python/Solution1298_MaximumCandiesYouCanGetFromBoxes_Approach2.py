# Problem: Maximum Candies You Can Get from Boxes
# Approach: DFS/BFS for a Tree|beats 100%
# Source: https://leetcode.com/problems/maximum-candies-you-can-get-from-boxes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


"""
 To simplify code, reuse status 0 for closed, 1 for open & 2 for having
 let 3 denote both open & having
"""
class Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2:
    def maxCandies(self, status: List[int], candies: List[int], keys: List[List[int]], containedBoxes: List[List[int]], initialBoxes: List[int]) -> int:
        def dfs(i):
            ans=candies[i]
            status[i]=0
            for k in keys[i]:
                status[k]|=1
                if status[k]==3: ans+=dfs(k)
            for j in containedBoxes[i]:
                status[j]|=2
                if status[j]==3: ans+=dfs(j)
            return ans
        cnt=0
        for i in initialBoxes:
            status[i]|=2
            if status[i]==3:
                cnt+=dfs(i)
        return cnt
