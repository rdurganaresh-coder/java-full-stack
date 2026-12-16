# Problem: Number of Recent Calls
# Approach: FIFO Queue Approach | Complete Guide | Multiple Languages | Beat 100% ✔️
# Source: https://leetcode.com/problems/number-of-recent-calls/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# RecentCounter - Python
from collections import deque

class RecentCounter:
    def __init__(self):
        self.q = deque()
    def ping(self, t: int) -> int:
        self.q.append(t)
        while self.q[0] < t - 3000:
            self.q.popleft()  # drop old
        return len(self.q)
