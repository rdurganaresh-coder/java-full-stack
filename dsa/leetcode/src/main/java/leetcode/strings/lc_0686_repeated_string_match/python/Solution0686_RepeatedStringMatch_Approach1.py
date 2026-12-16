# Problem: Repeated String Match
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/repeated-string-match/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0686_RepeatedStringMatch_Approach1(object):
    def repeatedStringMatch(self, A, B):
        q = (len(B) - 1) // len(A) + 1
        for i in range(2):
            if B in A * (q+i): return q+i
        return -1
