# Problem: Car Fleet II
# Approach: 🚗 Fleet Collision Time Calculator: Stack-based Relative Motion 🎯 [O(N) Solution]
# Source: https://leetcode.com/problems/car-fleet-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1776_CarFleetIi_Approach3:
    def getCollisionTimes(self, cars: List[List[int]]) -> List[float]:
        n = len(cars)
        stack = []  # [(index, position, speed)]
        res = [-1] * n

        for i in range(n-1, -1, -1):
            pos_i, speed_i = cars[i]
            while stack:
                j, pos_j, speed_j = stack[-1]
                if speed_i > speed_j: # Collision
                    time = (pos_j - pos_i) / (speed_i - speed_j)
                    # res[j] == -1 -> j car never collides and hence i will collide with j based on their relative position and speed
                    # time <= res[j] -> j car will collide later in time but before that i car will collide with j and hence their collision
                    #                   also just depends on their relative position and speed
                    if res[j] == -1 or time <= res[j]:
                        res[i] = time
                        break
                # Only pop off the stack if this car doesn't contribute to collision
                stack.pop()

            stack.append((i, pos_i, speed_i))

        return res
