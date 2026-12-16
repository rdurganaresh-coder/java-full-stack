# Problem: Best Position for a Service Centre
# Approach: 4-Direction Greedy Approach + Simulation
# Source: https://leetcode.com/problems/best-position-for-a-service-centre/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import math

class Solution1515_BestPositionForAServiceCentre:

    def distance(self, x, y, x1, y1):
        xdif = abs(x - x1)
        ydif = abs(y - y1)

        return math.sqrt(xdif * xdif + ydif * ydif)

    def getMinDistSum(self, positions):
        x = 0.0
        y = 0.0

        ans = 100000.0
        diff = 1.0

        n = len(positions)

        for _ in range(1000):

            up = 0.0
            down = 0.0
            left = 0.0
            right = 0.0
            cur = 0.0

            for x1, y1 in positions:

                cur += self.distance(x, y, x1, y1)

                # Up
                up += self.distance(x, y + diff, x1, y1)

                # Down
                down += self.distance(x, y - diff, x1, y1)

                # Left
                left += self.distance(x - diff, y, x1, y1)

                # Right
                right += self.distance(x + diff, y, x1, y1)

            ans = min(ans, up, down, left, right)

            if cur <= ans:
                diff /= 10

            elif up <= down and up <= left and up <= right:
                y += diff

            elif down <= up and down <= left and down <= right:
                y -= diff

            elif left <= right and left <= up and left <= down:
                x -= diff

            elif right <= left and right <= down and right <= up:
                x += diff

        return ans
