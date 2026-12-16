# Problem: Maximum Number of Balloons
# Approach: Count freq->Py 1-liner|beats 100%
# Source: https://leetcode.com/problems/maximum-number-of-balloons/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1189_MaximumNumberOfBalloons_Approach3:
    def maxNumberOfBalloons(self, text: str) -> int:
        return min((f:=Counter(text))['a'], f['b'], f['l']//2, f['o']//2, f['n'] )
