# Problem: Maximum Points Tourist Can Earn
# Approach: Easy Python Explanation + Video 🔥🔥🔥🔥🔥🔥🔥
# Source: https://leetcode.com/problems/maximum-points-tourist-can-earn/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3332_MaximumPointsTouristCanEarn_Approach2:
    def maxScore(self, n: int, k: int, stayScore: List[List[int]], travelScore: List[List[int]]) -> int:
        # dp[i][j] => maximum score you can get if you are in city i, and it's the jth day
        # We will start with the last day.
        dp: list[list[int]] = [[0 for _ in range(k)] for _ in range(n)]

        # Initialization
        for i in range(n):
            # Staying
            dp[i][k-1] = max(
                dp[i][k-1],
                stayScore[k-1][i]
            )
            for other_city in range(n):
                # Travelling
                if i != other_city:
                    dp[i][k-1] = max(
                        dp[i][k-1],
                        travelScore[i][other_city]
                    )

        # Transitions
        for j in range(k-2, -1, -1):
            for i in range(n):
                # Staying
                dp[i][j] = max(
                    dp[i][j],
                    stayScore[j][i] + dp[i][j+1]
                )
                for other_city in range(n):
                    # Travelling
                    if i != other_city:
                        dp[i][j] = max(
                            dp[i][j],
                            travelScore[i][other_city] + dp[other_city][j+1]
                        )

        return max(dp[i][0] for i in range(n))
