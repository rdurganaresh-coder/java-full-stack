# Problem: Destination City
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/destination-city/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1436_DestinationCity_Approach1:
    def destCity(self, paths: List[List[str]]) -> str:
        for i in range(len(paths)):
            candidate = paths[i][1]
            good = True

            for j in range(len(paths)):
                if paths[j][0] == candidate:
                    good = False
                    break

            if good:
                return candidate

        return ""
