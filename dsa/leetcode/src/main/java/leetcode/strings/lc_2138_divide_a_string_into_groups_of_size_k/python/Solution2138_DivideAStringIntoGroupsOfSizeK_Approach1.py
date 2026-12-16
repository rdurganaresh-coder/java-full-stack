# Problem: Divide a String Into Groups of Size k
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/divide-a-string-into-groups-of-size-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1:
    def divideString(self, s: str, k: int, fill: str) -> List[str]:
        res = []  # grouped string
        n = len(s)
        curr = 0  # starting index of each group
        # split string
        while curr < n:
            res.append(s[curr : curr + k])
            curr += k
        # try to fill in the last group
        res[-1] += fill * (k - len(res[-1]))
        return res
