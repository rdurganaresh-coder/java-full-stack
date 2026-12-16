# Problem: Integer Replacement
# Approach: ✅🔥🔥 Explained! No BFS, No DP, Optimal Greedy Proved By Bit Manipulation!🔥🔥✅
# Source: https://leetcode.com/problems/integer-replacement/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0397_IntegerReplacement_Approach1:
    # please upvote :)
    def integerReplacement(self, n: int) -> int:
        cnt = 0
        while n != 1:
            if n % 2 == 0:
                n //= 2
            else:
                if n == 3 or n % 4 == 1:
                    n -= 1
                else:
                    n += 1
            cnt += 1
        return cnt
