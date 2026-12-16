# Problem: Number of Ways to Reach a Position After Exactly k Steps
# Approach: [Python] From DP O(k^2) to math O(k) 0ms - beat 100%
# Source: https://leetcode.com/problems/number-of-ways-to-reach-a-position-after-exactly-k-steps/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


MOD = 10**9 + 7
class Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach2:
    def numberOfWays(self, startPos: int, endPos: int, k: int) -> int:
        diff = abs(startPos - endPos)
        if k<diff:
            return 0
        if k==diff:
            return 1

        # i1*2 + diff = k  
        # 2*i2 - diff = k
        n = k+1 
        dp_pre = [0]*n 
        dp_pre[(k-diff)//2] = 1
        for _ in range(k):
            dp = [0]*n
            for i in range(n):
                if i>0:
                    dp[i] = (dp[i] + dp_pre[i-1])%MOD
                if i<n-1:
                    dp[i] = (dp[i] + dp_pre[i+1])%MOD
            dp_pre = dp
        return dp[(k+diff)//2]
