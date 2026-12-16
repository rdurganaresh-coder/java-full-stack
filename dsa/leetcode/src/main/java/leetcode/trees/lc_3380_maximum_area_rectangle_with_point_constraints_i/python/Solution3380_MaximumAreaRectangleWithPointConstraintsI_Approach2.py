# Problem: Maximum Area Rectangle With Point Constraints I
# Approach: [Python] Intuitive approach based on basic geometry
# Source: https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach2:

    def is_valid_rectangle(self, points: list[list[int]], x1: int, y1: int, x2: int, y2: int) -> bool:

        corners: set[tuple[int, int]] = {(x1,y1),(x1,y2),(x2,y1),(x2,y2)}

        # check condition for every point
        for point in points:
            x = point[0]
            y = point[1]

            if (x,y) in corners:
                # we should skip points that are corners of rectangle. Validation shouldn't happen on corner points because we know they are part of rectangle. We want to make sure other points don't lie inside the rectangle or on the border of rectangle
                continue

            if x >= x1 and x <= x2 and y >= y1 and y <= y2:
                # validation condition for points that fall on the border or inside the rectangle
                return False

        return True

    def maxRectangleArea(self, points: List[List[int]]) -> int:
        if not points:
            return 0

        max_rectangle_area: int = -1 # keeping -1 and not 0 since if we cannot find a valid rectangle, we have to return -1 and not 0

        current_rectangle_area: int = 0

        n = len(points)

        # Sort by x-coordinate, then y-coordinate
        points.sort()

        # create a set of point tuples
        points_set: set[tuple[int, int]] = set()
        for point in points:
            points_set.add((point[0],point[1]))

        # consider ith point as bottom left point, and find rest of the 3 points to form a valid rectangle
        for i in range(n):
            # consider ith point as bottom left point
            x1 = points[i][0]
            y1 = points[i][1]

            # consider jth point to be top right point of rectangle
            for j in range(i+1, n):
                x2 = points[j][0]
                y2 = points[j][1]

                # top right point must be diagonal (not same row/col)
                if x1 == x2 or y1 == y2:
                    continue

                '''
                    Concept:
                        If we know bottom-left and top-right points of rectangle, we know all the 4 corner points

                        If bottom-left = (x1, y1)
                        and top-right = (x2, y2)

                        Then, bottom-right = (x2, y1) and top-left = (x1, y2)
                '''
                if (x2,y1) in points_set and (x1,y2) in points_set:
                    # We can make a rectangle whose edges are parallel to axes, but ensure no other points lie inside or on its order
                    if self.is_valid_rectangle(points, x1, y1, x2, y2):
                        current_rectangle_area = (x2-x1) * (y2-y1)
                        max_rectangle_area = max(max_rectangle_area, current_rectangle_area)

        return max_rectangle_area
