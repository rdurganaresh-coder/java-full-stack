# Problem: Online Election
# Approach: simple code Python
# Source: https://leetcode.com/problems/online-election/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class TopVotedCandidate:

    def __init__(self, persons: List[int], times: List[int]):
        self.res = []
        self.times = times

        d = defaultdict(int)
        ma = 0
        ma_v = 0

        for x in persons:
            d[x] += 1
            if d[x] >= ma_v:
                ma_v = d[x]
                ma = x
            self.res.append(ma)

    def q(self, t: int) -> int:
        idx = bisect.bisect(self.times, t)
        return self.res[idx - 1]


# Your TopVotedCandidate object will be instantiated and called as such:
# obj = TopVotedCandidate(persons, times)
# param_1 = obj.q(t)
