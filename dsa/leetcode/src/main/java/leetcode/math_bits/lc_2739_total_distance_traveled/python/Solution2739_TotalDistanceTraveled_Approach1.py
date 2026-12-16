# Problem: Total Distance Traveled
# Approach: C++|| Java || Python || Easy solution ✅ || O(min(mainTank,additionalTank)) || O(1) ||
# Source: https://leetcode.com/problems/total-distance-traveled/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2739_TotalDistanceTraveled_Approach1:
    def distanceTraveled(self, mainTank: int, additionalTank: int) -> int:
        distance = 0
        #There must be atleast 5l in mainTank and 1l in additionalTank
        while mainTank >= 5 and additionalTank >= 1:
            #Increment the distance
            distance += 10*5
            #After travelling 50km, 5l of fuel in mainTank empties, so we add one from additionalTank
            mainTank-=4
            #Decrementing additionalTank by 1 since we added 1l to main tank
            additionalTank-=1
        # Add remaining distance traveled using the remaining fuel in the main tank.
        # Every 1 liter in the main tank allows us to travel 10km.
        return distance + (mainTank*10)
