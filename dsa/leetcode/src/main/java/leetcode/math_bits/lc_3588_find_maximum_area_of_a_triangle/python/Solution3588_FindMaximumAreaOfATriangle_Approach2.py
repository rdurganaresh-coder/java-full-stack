# Problem: Find Maximum Area of a Triangle
# Approach: Python O(n) solution, simple concept of dictionaries
# Source: https://leetcode.com/problems/find-maximum-area-of-a-triangle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3588_FindMaximumAreaOfATriangle_Approach2:
    def maxArea(self, coords: List[List[int]]) -> int:
        count_x,count_y = {},{}
        max_x_same_y, min_x_same_y = {}, {}
        max_y_same_x, min_y_same_x = {}, {}
        min_x, min_y = float('inf'), float('inf')
        max_x, max_y = -float('inf'), -float('inf')
        area = 0

        for i in coords:
            min_x = min(min_x, i[0])
            max_x = max(max_x, i[0])
            min_y = min(min_y, i[1])
            max_y = max(max_y, i[1])

            if i[0] in count_x:
                max_y_same_x[i[0]] = max(i[1],max_y_same_x[i[0]])
                min_y_same_x[i[0]] = min(i[1],min_y_same_x[i[0]])
                count_x[i[0]] += 1
            else:
                max_y_same_x[i[0]] = i[1]
                min_y_same_x[i[0]] = i[1]
                count_x[i[0]] = 1

            if i[1] in count_y:
                max_x_same_y[i[1]] = max(i[0],max_x_same_y[i[1]])
                min_x_same_y[i[1]] = min(i[0],min_x_same_y[i[1]])
                count_y[i[1]] += 1
            else:
                max_x_same_y[i[1]] = i[0]
                min_x_same_y[i[1]] = i[0]
                count_y[i[1]] = 1

        for i in count_x:
            if count_x[i] >= 2:
                area = max(area, (max_y_same_x[i]-min_y_same_x[i])*max(i-min_x,max_x-i))

        for i in count_y:
            if count_y[i] >= 2:
                area = max(area, (max_x_same_y[i]-min_x_same_y[i])*max(i-min_y,max_y-i))

        return area if area>0 else -1
