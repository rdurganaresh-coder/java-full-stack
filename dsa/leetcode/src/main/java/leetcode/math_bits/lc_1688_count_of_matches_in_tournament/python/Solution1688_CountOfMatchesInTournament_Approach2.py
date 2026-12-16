# Problem: Count of Matches in Tournament
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/count-of-matches-in-tournament/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1688_CountOfMatchesInTournament_Approach2:
    def numberOfMatches(self, n: int) -> int:
        return n - 1
