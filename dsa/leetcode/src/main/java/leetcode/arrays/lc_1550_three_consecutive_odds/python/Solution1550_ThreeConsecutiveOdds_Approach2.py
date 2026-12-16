# Problem: Three Consecutive Odds
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/three-consecutive-odds/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1550_ThreeConsecutiveOdds_Approach2:
    def threeConsecutiveOdds(self, arr: List[int]) -> bool:
        consecutive_odds = 0

        # Loop through each element in the array
        for num in arr:
            # Increment the counter if the number is odd,
            # else reset the counter
            if num % 2 == 1:
                consecutive_odds += 1
            else:
                consecutive_odds = 0

            # Check if there are three consecutive odd numbers
            if consecutive_odds == 3:
                return True

        return False
