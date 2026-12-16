# Problem: Divide a String Into Groups of Size k
# Approach: simple and easy Python solution 
# Source: https://leetcode.com/problems/divide-a-string-into-groups-of-size-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3:
    def divideString(self, s: str, k: int, fill: str) -> List[str]:
        while len(s) % k:
            s += fill

        ans = []
        for i in range(0, len(s), k):
            ans.append(s[i:i+k])
        return ans
