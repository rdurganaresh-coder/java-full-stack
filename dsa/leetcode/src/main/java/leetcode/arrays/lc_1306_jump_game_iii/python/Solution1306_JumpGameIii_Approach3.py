# Problem: Jump Game III
# Approach: BFS over queue vs DFS|beats 100%
# Source: https://leetcode.com/problems/jump-game-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1306_JumpGameIii_Approach3:
    def canReach(self, arr: List[int], start: int) -> bool:
        n=len(arr)
        q=deque()
        q.append(start)
        while q:
            i=q.popleft()
            x=arr[i]
            if x==-1: continue #visited
            if x==0: return True
            arr[i]=-1
            if (l:=i-x)>=0 and arr[l]>=0: 
                q.append(l)
            if (r:=i+x)<n and arr[r]>=0: 
                q.append(r)
        return False
