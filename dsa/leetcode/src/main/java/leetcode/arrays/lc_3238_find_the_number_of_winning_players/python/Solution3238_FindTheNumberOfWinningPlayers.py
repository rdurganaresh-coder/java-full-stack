# Problem: Find the Number of Winning Players
# Approach: winningPlayerCount: easy O(m+n) solution. BEAT 100%. ✅
# Source: https://leetcode.com/problems/find-the-number-of-winning-players/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3238_FindTheNumberOfWinningPlayers:
    def winningPlayerCount(self, n: int, pick: List[List[int]]) -> int:
        winning=0
        hashmap={Id:[0]*11 for Id in range(n)}
        for Id,color in pick:
            hashmap[Id][color]+=1
        for Id in range(n):
            if(max(hashmap[Id])>Id): winning+=1
        return winning
