# Problem: Count K-Reducible Numbers Less Than N
# Approach: Simple digit DP solution
# Source: https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3352_CountKReducibleNumbersLessThanN_Approach3:
    def countKReducibleNumbers(self, s: str, k: int) -> int:
        mod = int(1e9+7)
        N = len(s)
        print(N)
        dp = {}
        dp[1] = 0
        for i in range(2,801):
            dp[i] = dp[i.bit_count()]+1
        prefix = 0
        ans = 0
        for i in range(N):
            if s[i]=='1':
                # we make this one zero
                for suffix in range(N-i): # we browse through the suffix length as thats the max 1s we can accomodate
                    if prefix+suffix>0 and dp[prefix+suffix]+1<=k:
                        ans+= comb(N-i-1,suffix)%mod
                prefix+=1
        return ans%mod
