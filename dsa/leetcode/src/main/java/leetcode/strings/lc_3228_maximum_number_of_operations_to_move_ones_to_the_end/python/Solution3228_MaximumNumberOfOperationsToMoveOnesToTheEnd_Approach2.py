# Problem: Maximum Number of Operations to Move Ones to the End
# Approach: Passing Cars | Prefix Sum | Counting | Greedy || Beats 100%
# Source: https://leetcode.com/problems/maximum-number-of-operations-to-move-ones-to-the-end/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2:

    def maxOperations(self, s: str) -> int:

        pref = list(accumulate(int(c) for c in s))

        return sum({pref[i] for i, c in enumerate(s) if c == '0'})
