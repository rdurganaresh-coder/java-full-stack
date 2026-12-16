# Problem: Count of Integers
# Approach: Easy Digit Dp Python  Solution .
# Source: https://leetcode.com/problems/count-of-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2719_CountOfIntegers_Approach1:
    def count(self, num1: str, num2: str, min_sum: int, max_sum: int) -> int:

        self.mod=10**9+7

        def solve(no):

            num=str(no)
            n=len(num)
            memo={}

            def dfs(idx,curr_sum,tight):

                if (idx,curr_sum,tight) in memo:
                    return memo[(idx,curr_sum,tight)]

                if curr_sum>max_sum:
                    return 0

                if idx==n:
                    return 1 if min_sum<=curr_sum<=max_sum else 0

                upper_bound=int(num[idx]) if tight else 9

                res=0

                for i in range(upper_bound+1):
                    new_tight=tight and (i==upper_bound)
                    res=(res+dfs(idx+1,i+curr_sum,new_tight))%self.mod

                memo[(idx,curr_sum,tight)]=res
                return res%self.mod

            return dfs(0,0,True)

        return (solve(int(num2))-solve(int(num1)-1))%self.mod
