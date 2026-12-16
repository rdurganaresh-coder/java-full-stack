# Problem: Check if All A's Appears Before All B's
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2:
    def checkString(self, s: str) -> bool:
        return s.find("ba") == -1
