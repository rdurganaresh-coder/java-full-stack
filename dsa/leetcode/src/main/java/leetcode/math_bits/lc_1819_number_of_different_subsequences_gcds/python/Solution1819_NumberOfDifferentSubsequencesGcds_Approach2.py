# Problem: Number of Different Subsequences GCDs
# Approach: Counting Different Subsequence GCDs
# Source: https://leetcode.com/problems/number-of-different-subsequences-gcds/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from math import gcd
from typing import List
       #approachh


       #finding gcd of ever element of list as well as sunsequences  of the list 

        #store gcd in varoibale  -->list 

        #find the unique elemens and return count of that


class Solution1819_NumberOfDifferentSubsequencesGcds_Approach2:
    def countDifferentSubsequenceGCDs(self, nums: List[int]) -> int:
        max_num = max(nums)
        #Creae a freq o work wih presen no in nums
        pres = [False]*(max_num +1)
        for num in nums:
            pres[num] = True
        count =0

        #check each candidate d from 1 to max_num

        for d in range(1, max_num + 1):
            g =0 
            #iterate over muliples of d
            for j in range(d, max_num+1, d):
                if pres[j]:
                    g= gcd(g,j)
                    #if alread here
                    if g==d:
                        count += 1
                        break
        return count
