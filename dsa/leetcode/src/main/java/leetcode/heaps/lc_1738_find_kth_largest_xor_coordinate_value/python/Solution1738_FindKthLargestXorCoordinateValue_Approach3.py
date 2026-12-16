# Problem: Find Kth Largest XOR Coordinate Value
# Approach: Python3 | Dynamic Programming + Min Heap🔥🔥
# Source: https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1738_FindKthLargestXorCoordinateValue_Approach3:
    def kthLargestValue(self, matrix: List[List[int]], k: int) -> int:
        m, n = len(matrix), len(matrix[0])
        dp = [[0] * (n+1) for _ in range(m+1)]
        heap = []
        for i in range(1, m+1):
            for j in range(1, n+1):
                dp[i][j] = matrix[i-1][j-1] ^ dp[i-1][j] ^ dp[i][j-1] ^ dp[i-1][j-1]
                heapq.heappush(heap, dp[i][j])
                if len(heap) > k:
                    heapq.heappop(heap)
        return heap[0] if heap else 0
