# Problem: Count of Matches in Tournament
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-of-matches-in-tournament/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1688_CountOfMatchesInTournament_Approach1:
    def numberOfMatches(self, n: int) -> int:
        ans = 0
        while n > 1:
            if n % 2 == 0:
                ans += n // 2
                n = n // 2
            else:
                ans += (n - 1) // 2
                n = ((n - 1) // 2) + 1

        return ans
