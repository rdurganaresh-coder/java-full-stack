# Problem: Count the Number of Powerful Integers
# Approach: 🔥NARUTO VIDEO 🌀: STEP BY STEP SIMPLE EXPLANATION🧠
# Source: https://leetcode.com/problems/count-the-number-of-powerful-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2999_CountTheNumberOfPowerfulIntegers_Approach3:
    def numberOfPowerfulInt(self, start: int, finish: int, limit: int, s: str) -> int:
        def count(val: int) -> int:
            chakra = str(val)  # Chakra flow string
            n = len(chakra) - len(s)  # How much room left for chakra prefix

            if n < 0:
                return 0  # Not enough space to include suffix

            # dp[i][tight] = number of valid chakra flows from index i
            dp = [[0] * 2 for _ in range(n + 1)]

            # Base case: formed entire prefix, check suffix compatibility
            dp[n][0] = 1
            dp[n][1] = int(chakra[n:] >= s)

            # Fill DP table from back to front
            for i in range(n - 1, -1, -1):
                digit = int(chakra[i])

                # Not tight → any digit from 0 to limit
                dp[i][0] = (limit + 1) * dp[i + 1][0]

                # Tight case → we must respect current digit
                if digit <= limit:
                    dp[i][1] = digit * dp[i + 1][0] + dp[i + 1][1]
                else:
                    dp[i][1] = (limit + 1) * dp[i + 1][0]

            return dp[0][1]

        return count(finish) - count(start - 1)
