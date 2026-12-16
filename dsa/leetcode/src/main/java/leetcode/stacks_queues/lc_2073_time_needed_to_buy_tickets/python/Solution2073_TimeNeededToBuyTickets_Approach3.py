# Problem: Time Needed to Buy Tickets
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/time-needed-to-buy-tickets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2073_TimeNeededToBuyTickets_Approach3:
    def timeRequiredToBuy(self, tickets: List[int], k: int) -> int:
        time = 0

        for i in range(len(tickets)):
            # If the current person is before or at the desired person 'k'
            if i <= k:
                # Buy the minimum of tickets available at person 'k' and the current person
                time += min(tickets[k], tickets[i])
            else:
                # If the current person is after 'k', buy the minimum of 
                # (tickets available at person 'k' - 1) and the current person
                time += min(tickets[k] - 1, tickets[i])

        return time
