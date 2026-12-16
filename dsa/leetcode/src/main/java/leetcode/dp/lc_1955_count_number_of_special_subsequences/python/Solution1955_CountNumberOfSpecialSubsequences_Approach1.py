# Problem: Count Number of Special Subsequences
# Approach: Python3. Easy. DP. 
# Source: https://leetcode.com/problems/count-number-of-special-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1955_CountNumberOfSpecialSubsequences_Approach1:
    def countSpecialSubsequences(self, x: List[int]) -> int:

        dp = [0,0,0]

        n = len(x)

        mo = (10**9) + 7

        for i in range(n-1, -1, -1):

            if x[i] == 0:
                dp[0] += dp[0] + dp[1] 
                dp[0] = dp[0] % mo
            elif x[i] == 1:
                dp[1] += dp[1] + (pow(2, dp[2], mo) - 1)%mo
                dp[1] = dp[1] % mo
            else:
                dp[2]+=1 

        return dp[0]
