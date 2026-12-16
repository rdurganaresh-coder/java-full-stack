# Problem: Minimum Space Wasted From Packaging
# Approach: Python (Simple Binary Search)
# Source: https://leetcode.com/problems/minimum-space-wasted-from-packaging/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1889_MinimumSpaceWastedFromPackaging_Approach2:
    def minWastedSpace(self, packages, boxes):
        n, mod = len(packages), 10**9+7 

        tot_p = sum(packages)

        packages.sort()

        boxes = [sorted(b) for b in boxes]

        def function(b):
            total = 0 

            if packages[-1] > b[-1]:
                return -1

            j = 0

            for i in range(len(b)):
                idx = bisect.bisect_right(packages,b[i])

                total += (idx-j)*b[i]

                j = idx 

            return total


        min_val = float("inf")

        for b in boxes:
            val = function(b)
            if val != -1:
                min_val = min(min_val,val-tot_p)

        return min_val%mod if min_val != float("inf") else -1
