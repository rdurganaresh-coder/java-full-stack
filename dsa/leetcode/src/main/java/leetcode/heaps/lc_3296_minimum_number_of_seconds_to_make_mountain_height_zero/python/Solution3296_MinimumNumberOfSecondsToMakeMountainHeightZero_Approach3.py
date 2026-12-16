# Problem: Minimum Number of Seconds to Make Mountain Height Zero
# Approach: Python3 || some maths and a bisect_left  || T/S: 81% / 90%
# Source: https://leetcode.com/problems/minimum-number-of-seconds-to-make-mountain-height-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3:
    def minNumberOfSeconds(self, mountainHeight: int,
                workerTimes: List[int], mx = 50_000_500_000) -> int:

        def work_done(days: int)-> int:                             # <- 1)
            work = lambda wt: int(sqrt(8 * days / wt + 1) - 1)//2   # <- 2)
            return sum(map(work,workerTimes))

        poss_days = range( mx * mountainHeight // len(workerTimes))

        return bisect_left(poss_days, 
                               mountainHeight, key = work_done)     # <- 3)
