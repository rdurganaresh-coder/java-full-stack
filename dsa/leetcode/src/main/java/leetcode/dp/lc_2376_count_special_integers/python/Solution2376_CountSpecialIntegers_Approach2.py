# Problem: Count Special Integers
# Approach: Digit DP with Bit Mask | Classic Structure for all the Digit DP problems
# Source: https://leetcode.com/problems/count-special-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2376_CountSpecialIntegers_Approach2:

    def digitDP(self,indx,tight,mask,s,dp):

        if indx>=len(s):
            return 1

        if dp[indx][tight][mask]!=-1:
            return dp[indx][tight][mask]

        limit= int(s[indx]) if tight==1 else 9

        ans=0
        for i in range(0,limit+1):

            if mask==0 and i==0:  # leading zeroes case
                ans+=self.digitDP(indx+1,tight and (i==limit),mask,s,dp)
            else:
                if mask & (1<<i): # when already bit is set
                    continue
                else:
                    ans+=self.digitDP(indx+1,tight and (i==limit),mask | (1<<i),s,dp)

        dp[indx][tight][mask]=ans
        return ans


    def countSpecialNumbers(self, n: int) -> int:


        dp=[[[-1 for _ in range(0,1024)] for _ in range(0,2)] for _ in range(0,10)]
        return self.digitDP(0,1,0,str(n),dp)-1
