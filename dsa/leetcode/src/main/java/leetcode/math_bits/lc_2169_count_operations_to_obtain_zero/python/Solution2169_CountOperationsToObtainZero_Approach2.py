# Problem: Count Operations to Obtain Zero
# Approach: ☠️Beats 100%☠️ Super Easy Explanation using maths (GCD)🔥🔥
# Source: https://leetcode.com/problems/count-operations-to-obtain-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2169_CountOperationsToObtainZero_Approach2:
    def countOperations(self, n1: int, n2: int) -> int:
        c = 0
        while n1 and n2:
            c += n1 // n2
            n1 %= n2
            n1, n2 = n2, n1
        return c
