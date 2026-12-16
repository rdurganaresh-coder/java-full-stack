# Problem: Reverse Degree of a String
# Approach: Single loop vs 1-liner|0ms
# Source: https://leetcode.com/problems/reverse-degree-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3498_ReverseDegreeOfAString_Approach2:
    def reverseDegree(self, s: str) -> int:
        return sum((i+1)*(ord('z')-ord(c)+1) for i, c in enumerate(s))
