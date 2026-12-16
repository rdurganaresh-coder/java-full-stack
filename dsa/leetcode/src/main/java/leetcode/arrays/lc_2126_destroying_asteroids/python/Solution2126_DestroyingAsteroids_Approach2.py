# Problem: Destroying Asteroids
# Approach: Greedy Counting sort|0ms Beats 100%
# Source: https://leetcode.com/problems/destroying-asteroids/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2126_DestroyingAsteroids_Approach2:
    def asteroidsDestroyed(self, mass: int, asteroids: List[int]) -> bool:
        xmax=max(asteroids)
        freq=[0]*(1+xmax)
        for x in asteroids:
            freq[x]+=1
        planet=mass
        for x, f in enumerate(freq):
            if f==0:
                continue
            if x>planet:
                return False
            planet+=x*f
        return True
