# Problem: Airplane Seat Assignment Probability
# Approach: Probability || Easy Explanation|| Handwritten note|| Beasts 100% 
# Source: https://leetcode.com/problems/airplane-seat-assignment-probability/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1227_AirplaneSeatAssignmentProbability_Approach1:
    def nthPersonGetsNthSeat(self, n: int) -> float:
        return 1 if n==1 else 0.5
