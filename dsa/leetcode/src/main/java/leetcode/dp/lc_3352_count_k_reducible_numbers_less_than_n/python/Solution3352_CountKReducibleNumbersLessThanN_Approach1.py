# Problem: Count K-Reducible Numbers Less Than N
# Approach: Simple using digit dp and normal dp  (Beats 60%) very intutive solution 
# Source: https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


#67  6-$
class Solution3352_CountKReducibleNumbersLessThanN_Approach1:
    #valid[i][j] says if we can reduce i to 1 in j moves 
    #here i is the count of 1 bits (NOTE)
    valid=[[False]*(6) for _ in range(801)]
    for i in range(6):
        valid[1][i]=True 
    for i in range(801):
        for j in range(1,6):
            valid[i][j]=valid[(bin(i).count('1'))][j-1]
    def countKReducibleNumbers(self, s: str, k: int) -> int:

        # for row in self.valid:
        #     print(*row)
        @cache
        def dp(s,idx,tight,cnt):
            if idx==len(s):
                if tight:
                    #stricly less than s 
                    return 0
                if self.valid[cnt][k-1]:
                    #we use k-1 as we already reduced for #actual binary representation to cnt
                    #example 10111 to -> 100 already used #1 
                    # print(num)
                    return 1 
                return 0
            max_val=1
            if tight :
                max_val=int(s[idx])
            ans=0
            # print(1)
            for i in range(max_val+1):
                if i==max_val and tight:
                    # Num=num[:]
                    # Num.append(i)
                    if i==1:    
                        ans=(ans+dp(s,idx+1,True,cnt+1))%(10**9+7)
                    else:
                        ans=(ans+dp(s,idx+1,True,cnt))%(10**9+7)
                else:
                    if i==1:
                        # Num=num[:]
                        # Num.append(i)
                        ans=(ans+dp(s,idx+1,False,cnt+1))%(10**9+7)
                    else:
                        # Num=num[:]
                        # Num.append(i)
                        ans=(ans+dp(s,idx+1,False,cnt))%(10**9+7)
            return ans
        a=[]
        ans=dp(s,0,True,0)
        dp.cache_clear()
        return ans
