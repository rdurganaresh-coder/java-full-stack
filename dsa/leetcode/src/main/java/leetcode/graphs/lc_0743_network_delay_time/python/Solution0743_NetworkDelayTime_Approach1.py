# Problem: Network Delay Time
# Approach: [Super Easy🔥] | Bellman-Ford Optimization Summary🚀 | Java, C++, Python, JavaScript
# Source: https://leetcode.com/problems/network-delay-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0743_NetworkDelayTime_Approach1:
    def networkDelayTime(self, times: List[List[int]], n: int, k: int) -> int:
        dist = [float('inf')] * (n + 1)
        dist[k] = 0

        for _ in range(n - 1):
            for u, v, w in times:
                if dist[u] + w < dist[v]:
                    dist[v] = dist[u] + w

        res = max(dist[1:])
        return res if res < float('inf') else -1
