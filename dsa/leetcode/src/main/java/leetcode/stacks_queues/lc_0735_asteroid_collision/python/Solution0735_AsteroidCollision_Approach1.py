# Problem: Asteroid Collision
# Approach: 【Video】Using stack to keep asteroids
# Source: https://leetcode.com/problems/asteroid-collision/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0735_AsteroidCollision_Approach1:
    def asteroidCollision(self, asteroids: List[int]) -> List[int]:

        res = []

        for a in asteroids:

            while res and a < 0 < res[-1]:
                if -a > res[-1]:
                    res.pop()
                    continue
                elif -a == res[-1]:
                    res.pop()
                break
            else:
                res.append(a)

        return res
