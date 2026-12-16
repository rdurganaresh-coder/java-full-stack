# Problem: Minimum Number of Moves to Seat Everyone
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-number-of-moves-to-seat-everyone/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1:
    def minMovesToSeat(self, seats: List[int], students: List[int]) -> int:
        students.sort()
        seats.sort()
        moves = 0
        for i in range(0, len(seats)):
            # Add the absolute value of the difference
            # between the position of the seat and the student
            moves += abs(seats[i] - students[i])
        return moves
