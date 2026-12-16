# Problem: Count K-Reducible Numbers Less Than N
# Approach: No combinatorics | take no take DP | detailed explanation + commented code | Python
# Source: https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


steps = [0 for _ in range(805)]  #steps for i to be reduced to 1
def countBits(a):
    res=0
    while a>0:
        if a&1:
            res+=1
        a>>=1
    return res

for i in range(1,805):  #O(4*805), terminates <5 steps for each number
    cur = i
    res=0
    while cur>1:
        cur = countBits(cur)
        res+=1
    steps[i]=res

class Solution3352_CountKReducibleNumbersLessThanN_Approach2:
    def sub1(self,arr): #for s-=1 only
        for i in range(len(arr)-1,-1,-1):
            if arr[i]==1:
                arr[i]=0
                break
            else:
                arr[i]=1
        return arr

    def countKReducibleNumbers(self, s: str, k: int) -> int:
        k-=1
        MOD = 10**9 + 7
        s = [1 if a=="1" else 0 for a in s]
        s = self.sub1(s) #transform <=s into <s
        N = len(s)

        """
        i:              current index of s[i] and s*[i]
        placed:         #1s placed in s*[:i]
        mustSmaller:    True if s[:i]>s*[:i]
        """
        @cache
        def dfs(i,placed,mustSmaller):  
            if i==N:
                return 1 if steps[placed]<=k else 0

            res=0
            if mustSmaller: #s[:i]>s*[:i], can choose whatever
                res+=dfs(i+1, placed,True)
                res%=MOD
                res+=dfs(i+1, placed+1,True)
                res%=MOD
                return res

            #currently draw, s[:i]==s*[:i]
            if s[i]==1:
                res+= dfs(i+1, placed,True)  #s*[i]=0, mustSmaller afterwards
                res%=MOD
                res+= dfs(i+1, placed+1,False)  #s*[i]=1, extend draw
                res%=MOD
            else:
                res+= dfs(i+1, placed,False)  #s*[i]==0, extend draw
                res%=MOD
            return res


        ans = dfs(0,0,False)            
        return ans
