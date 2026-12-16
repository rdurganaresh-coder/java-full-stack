# Problem: Airplane Seat Assignment Probability
# Approach: O(1) Solution with Logic-Based Explanation
# Source: https://leetcode.com/problems/airplane-seat-assignment-probability/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1227_AirplaneSeatAssignmentProbability_Approach2:
    def nthPersonGetsNthSeat(self, n: int) -> float:
        if n == 1:
            return 1
        else:
            return 0.5
