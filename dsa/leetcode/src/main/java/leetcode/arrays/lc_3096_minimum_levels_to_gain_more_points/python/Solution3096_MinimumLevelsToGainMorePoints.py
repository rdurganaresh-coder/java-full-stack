# Problem: Minimum Levels to Gain More Points
# Approach: Beats 85.71%🔥🔥
# Source: https://leetcode.com/problems/minimum-levels-to-gain-more-points/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3096_MinimumLevelsToGainMorePoints:
    def minimumLevels(self, possible: List[int]) -> int:
        alice = 0
        bob = sum(possible) - possible.count(0)
        step = 0
        while (bob >= alice and step<len(possible)-1) or step == 0:
            if possible[step] == 1:
                alice += 1
                bob -= 1
            else:
                alice -= 1
                bob += 1
            step += 1
        print(alice, bob)
        return step if alice > bob else -1
