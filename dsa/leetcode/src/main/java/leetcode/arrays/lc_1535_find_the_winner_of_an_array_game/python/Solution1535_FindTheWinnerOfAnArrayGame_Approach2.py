# Problem: Find the Winner of an Array Game
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/find-the-winner-of-an-array-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1535_FindTheWinnerOfAnArrayGame_Approach2:
    def getWinner(self, arr: List[int], k: int) -> int:
        max_element = max(arr)
        curr = arr[0]
        winstreak = 0

        for i in range(1, len(arr)):
            opponent = arr[i]
            if curr > opponent:
                winstreak += 1
            else:
                curr = opponent
                winstreak = 1

            if winstreak == k or curr == max_element:
                return curr
