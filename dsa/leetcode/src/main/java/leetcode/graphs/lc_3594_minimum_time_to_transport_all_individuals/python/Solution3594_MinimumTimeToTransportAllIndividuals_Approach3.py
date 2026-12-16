# Problem: Minimum Time to Transport All Individuals
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/minimum-time-to-transport-all-individuals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq
from itertools import combinations

class Solution3594_MinimumTimeToTransportAllIndividuals_Approach3:
    def minTime(self, n: int, k: int, m: int, time: list[int], mul: list[float]) -> float:
        q = [(0.0, 0, 0, 0)]
        seen = {}

        fullMask = (1 << n) - 1

        while q:
            currTime, phase, mask, stage = heapq.heappop(q)
            state = (phase, mask, stage)
            if state in seen and seen[state] <= currTime:
                continue
            seen[state] = currTime

            if mask == fullMask and phase == 1:
                return round(currTime, 5)

            if phase == 0:
                camp = [i for i in range(n) if not (mask >> i) & 1]
                for r in range(1, min(k, len(camp)) + 1):
                    for group in combinations(camp, r):
                        crossTime = max(time[i] for i in group) * mul[stage]
                        nextStage = (stage + math.floor(crossTime)) % m
                        newMask = mask
                        for i in group:
                            newMask |= 1 << i
                        heapq.heappush(q, (currTime + crossTime, 1, newMask, nextStage))
            else:
                dst = [i for i in range(n) if (mask >> i) & 1]
                for i in dst:
                    returnTime = time[i] * mul[stage]
                    nextStage = (stage + math.floor(returnTime)) % m
                    newMask = mask & ~(1 << i)
                    heapq.heappush(q, (currTime + returnTime, 0, newMask, nextStage))
        return -1.0
