# Problem: Circle and Rectangle Overlapping
# Approach: ᯓ★ 100% Beats ⚡︎ O(1) • Hate Geometry? Just Find the Closest Point with Diagram! ✈︎
# Source: https://leetcode.com/problems/circle-and-rectangle-overlapping/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1401_CircleAndRectangleOverlapping_Approach3:
    def checkOverlap(self, radius, xCenter, yCenter, x1, y1, x2, y2):

        # Find the closest point of rectangle to circle center
        closestX = max(x1, min(xCenter, x2))
        closestY = max(y1, min(yCenter, y2))

        # Calculate squared distance
        dx = xCenter - closestX
        dy = yCenter - closestY

        # Check if closest point is inside/on circle
        return dx * dx + dy * dy <= radius * radius
