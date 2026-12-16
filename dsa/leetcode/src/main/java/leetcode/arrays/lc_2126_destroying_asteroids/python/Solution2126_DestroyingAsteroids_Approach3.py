# Problem: Destroying Asteroids
# Approach: 🔥 Counting Sort | O(nlogn) -> O(n + m)
# Source: https://leetcode.com/problems/destroying-asteroids/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2126_DestroyingAsteroids_Approach3:
    def asteroidsDestroyed(self, mass: int, asteroids: list[int]) -> bool:
        asteroids.sort()
        currentmass = mass
        for asteroidmass in asteroids:
            if asteroidmass > currentmass:
                return False
            currentmass += asteroidmass
        return True
