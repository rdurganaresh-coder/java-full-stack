# Problem: Minimum Sideway Jumps
# Approach: Simple Greedy Solution | TC= O(n) | SC = O(1)
# Source: https://leetcode.com/problems/minimum-sideway-jumps/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1824_MinimumSidewayJumps_Approach1:
    def minSideJumps(self, obstacles: List[int]) -> int:
        frog = 2  # Start in the middle lane
        res = 0  # Initialize the side jump counter
        r = 0  # Start at the first position

        while r < len(obstacles):
            l1, l2 = r, r  # Initialize pointers for two possible lanes

            # Check if the next position has an obstacle in the current lane
            if r + 1 < len(obstacles) and obstacles[r + 1] == frog:
                res += 1  # Increment side jump counter

                # Determine the two possible lanes to jump to
                if frog == 1:
                    f1, f2 = 2, 3
                elif frog == 2:
                    f1, f2 = 1, 3
                else:
                    f1, f2 = 1, 2

                o1 = o2 = False  # Flags for obstacles in the two lanes

                # Move pointers until an obstacle is found in both possible lanes
                while l1 < len(obstacles) and l2 < len(obstacles) and not (o1 and o2):
                    if obstacles[l1] == f1:
                        o1 = True  # Obstacle found in the first possible lane
                    if obstacles[l2] == f2:
                        o2 = True  # Obstacle found in the second possible lane

                    l1 += 1 if not o1 else 0  # Move pointer if no obstacle
                    l2 += 1 if not o2 else 0  # Move pointer if no obstacle

                # Choose the lane that allows moving the farthest
                frog = f1 if l1 > l2 else f2
                r = max(l1 - 1, l2 - 1)  # Update current position to just before obstacle
            else:
                r += 1  # Move to the next position if no obstacle

        return res
