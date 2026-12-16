# Problem: Minimum Space Wasted From Packaging
# Approach: Binary Search | Easy Solution | Python 3
# Source: https://leetcode.com/problems/minimum-space-wasted-from-packaging/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1889_MinimumSpaceWastedFromPackaging_Approach3:
    def minWastedSpace(self, packages: List[int], boxes: List[List[int]]) -> int:
        packages.sort()
        dic = defaultdict(int)
        sumdic = defaultdict(int)
        ablecover = False 
        for box in boxes:
            for b in box:
                if b in dic:
                    continue 
                idx = bisect_right(packages, b)
                if idx == len(packages):
                    ablecover = True 
                dic[b] = idx 
        if not ablecover:
            return -1

        minval = float('inf')
        for box in boxes:
            box.sort()
            prev, val = 0, 0
            # only consider box arr able to cover all packages
            if box[-1] < packages[-1]:
                continue 

            for b in box:
                cur = dic[b]
                val += (cur-prev)*b
                prev = cur

            minval = min(minval, val)
        return (minval-sum(packages))%(10**9+7) if minval != float('inf') else -1
