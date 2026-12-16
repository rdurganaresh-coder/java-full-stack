# Problem: Minimum Steps to Convert String with Operations
# Approach: DP || Python3 || O(n^3)
# Source: https://leetcode.com/problems/minimum-steps-to-convert-string-with-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3579_MinimumStepsToConvertStringWithOperations_Approach3:
    def minOperations(self, word1: str, word2: str) -> int:
        n=len(word1)
        pre_compute=[[sys.maxsize]*n for _ in range(n)]
        def solve(s1,s2):
            want,sub,res=defaultdict(int),0,0
            for i in range(len(s1)):
                if s1[i]!=s2[i]: want[(s2[i],s1[i])]+=1
            for u,v in list(want.keys()):
                sub+=min(want[(u,v)],want[(v,u)])
                res+=want[(u,v)]
            return res-sub//2
        for i in range(n):
            for j in range(i,n):
                x=solve(word1[i:j+1],word2[i:j+1])
                y=solve(word1[i:j+1][::-1],word2[i:j+1])
                pre_compute[i][j]=min(x,y+1)
        dp=[sys.maxsize]*(n+1)
        dp[-1]=0
        for j in range(n):
            for i in range(j+1):
                dp[j]=min(dp[j],dp[i-1]+pre_compute[i][j])
        return dp[n-1]
