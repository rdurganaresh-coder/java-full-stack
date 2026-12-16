# Problem: Find the Winner of an Array Game
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-the-winner-of-an-array-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1535_FindTheWinnerOfAnArrayGame_Approach1:
    def getWinner(self, arr: List[int], k: int) -> int:
        max_element = max(arr)
        queue = deque(arr[1:])
        curr = arr[0]
        winstreak = 0

        while queue:
            opponent = queue.popleft()
            if curr > opponent:
                queue.append(opponent)
                winstreak += 1
            else:
                queue.append(curr)
                curr = opponent
                winstreak = 1

            if winstreak == k or curr == max_element:
                return curr
