# Problem: Maximum Containers on a Ship
# Approach: 🌟 Beats 100.00% || Python3 One Line 💯🔥🗿
# Source: https://leetcode.com/problems/maximum-containers-on-a-ship/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3492_MaximumContainersOnAShip_Approach3:
    def maxContainers(self, n: int, w: int, maxWeight: int) -> int:
        return int(min(n * n, maxWeight / w))
