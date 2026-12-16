# Problem: Closest Subsequence Sum
# Approach: 🔴🔴MeetInTheMiddle on 🚀subsetSum-- 🇺🇸bitMasking🚀and lower⭐️,upperbound ..sorted binary search 
# Source: https://leetcode.com/problems/closest-subsequence-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# codestorytiwhtmik has a good video on this concept and good playlist too

class Solution1755_ClosestSubsequenceSum_Approach3:
    def minAbsDifference(self, nums: List[int], goal: int) -> int:
        n = len(nums)
        # subsequence involves pick not pick so 2^n time complexity thing


        # this is a meet in the middle problem becase it requires kind of 2^n thing and n is 40 here
        # if we break it into 20,20 time complexity will be 2^20 +2^20
        # 2^20 is kindo fo 10^6 so works well i guewss
        #------------------------------------------------------

        n1 = n//2
        n2 = n-n1

        #------------------------------------------------------
        subsetSumsA = []
        for mask in range(1<<n1): #[0,1,2,,,,,(2^n1)-1]
            tot = 0 
            for i in range(n1):
                if (mask)&(1<<i):
                    tot+=nums[i]
            subsetSumsA.append(tot)
        #------------------------------------------------------
        subsetSumsB = []
        for mask in range(1<<n2): #[0,1,2,,,,,(2^n1)-1]
            tot = 0 
            for i in range(n2):
                if (mask)&(1<<i):
                    # tot+=nums[i]
                    tot+=nums[i+n1] # ⭐ second half
            subsetSumsB.append(tot)
        #------------------------------------------------------



        subsetSumsB.sort()

        mindiff = 10**14

        for sumA in subsetSumsA:
            need = (goal- sumA) # we nee
            #we need lower bound of need in arrayB ie arrrSubsetSumsB
            #becase lower bound or upperbound of need will be as close ot making need thus 

        # lower_bound 
            idx = bisect_left(subsetSumsB, need)  # finds the lower bound. 

            # Candidate: lower_bound
            if idx < len(subsetSumsB):
                sumB = subsetSumsB[idx] #right elemnt
                total = sumA + sumB

                mindiff = min(mindiff, abs(total - goal))

            # Candidate: previous element
            if idx > 0:
                total = sumA + subsetSumsB[idx - 1]  #left elemnt
                mindiff = min(mindiff, abs(total - goal))

        return mindiff

        #------------------------------------------------------
