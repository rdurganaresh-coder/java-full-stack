# Problem: Minimum Number of Chairs in a Waiting Room
# Approach: SIMPLE IF-ELSE SOLUTION ||PYTHON||JAVA||C++||BEATS 100%
# Source: https://leetcode.com/problems/minimum-number-of-chairs-in-a-waiting-room/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3168_MinimumNumberOfChairsInAWaitingRoom:
    def minimumChairs(self, s: str) -> int:
        chair=0
        people=0
        for i in range(len(s)):
            if s[i]=="E":
                people+=1
                if chair<people:
                    chair +=1
            else:
                people-=1
        return chair
