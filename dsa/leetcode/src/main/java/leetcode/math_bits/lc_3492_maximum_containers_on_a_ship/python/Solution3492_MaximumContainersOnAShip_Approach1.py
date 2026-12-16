# Problem: Maximum Containers on a Ship
# Approach: ⌚ONE-LINER⌚| O(1)🚀 || [C++/Java/Py3/JS]⚡EASY SOLUTION w EXPLANATION🍨
# Source: https://leetcode.com/problems/maximum-containers-on-a-ship/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3492_MaximumContainersOnAShip_Approach1:
    def maxContainers(self, n: int, w: int, maxWeight: int) -> int:
        return (n * n if n * n <= maxWeight // w else maxWeight // w)
