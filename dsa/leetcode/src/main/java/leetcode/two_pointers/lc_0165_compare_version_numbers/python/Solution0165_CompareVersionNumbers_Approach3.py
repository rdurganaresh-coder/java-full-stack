# Problem: Compare Version Numbers
# Approach: Simple Solution BEat 100%
# Source: https://leetcode.com/problems/compare-version-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0165_CompareVersionNumbers_Approach3:
    def compareVersion(self, version1: str, version2: str) -> int:
        vs1, vs2 = version1.split("."), version2.split(".")
        m, n = len(vs1), len(vs2)

        for i in range(max(m, n)):
            v1 = int(vs1[i]) if i < m else 0
            v2 = int(vs2[i]) if i < n else 0

            if v1 < v2:
                return -1

            if v1 > v2:
                return 1

        return 0
