# Problem: Car Fleet II
# Approach: Python Stack Based Solution
# Source: https://leetcode.com/problems/car-fleet-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1776_CarFleetIi_Approach2:
    def getCollisionTimes(self, cars: List[List[int]]) -> List[float]:
        n = len(cars)
        res = [-1.0] * n
        stack = []

        for i in range(n - 1, -1, -1):
            pos, speed = cars[i]

            while stack:
                j = stack[-1]
                pos_j, speed_j = cars[j]

                # if current car is slower or equal → never catches
                if speed <= speed_j:
                    stack.pop()
                    continue

                # time to collide with j
                time = (pos_j - pos) / (speed - speed_j)

                # if j collides earlier than this time → j won't be same anymore
                if res[j] > 0 and time > res[j]:
                    stack.pop()
                else:
                    break

            # if stack not empty → collision possible
            if stack:
                j = stack[-1]
                pos_j, speed_j = cars[j]
                res[i] = (pos_j - pos) / (speed - speed_j)

            stack.append(i)

        return res
