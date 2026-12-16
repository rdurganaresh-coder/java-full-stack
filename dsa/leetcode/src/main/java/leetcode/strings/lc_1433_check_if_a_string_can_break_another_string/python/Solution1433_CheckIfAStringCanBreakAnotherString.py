# Problem: Check If a String Can Break Another String
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/check-if-a-string-can-break-another-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1433_CheckIfAStringCanBreakAnotherString:
    def checkIfCanBreak(self, s: str, t: str) -> bool:
        return all(map(le,*sorted(map(sorted,(s,t)))))
